package com.example.demo.controller;

import com.example.demo.dto.PostDTO;
import com.example.demo.model.Post;
import com.example.demo.model.User;
import com.example.demo.repository.PostRepository;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.*;
import java.util.stream.*;

@RestController
@RequestMapping("/api/posts")
public class PostController {
    @Autowired private PostRepository postRepository;
    @Autowired private UserRepository userRepository;

    @GetMapping
    public List<PostDTO> all(){
        return postRepository.findAll().stream().map(p -> new PostDTO(p.getId(), p.getTitle(), p.getContent(),
            p.getAuthor() == null ? null : p.getAuthor().getId(),
            p.getAuthor() == null ? null : p.getAuthor().getUsername())).collect(Collectors.toList());
    }

    @PostMapping
    public ResponseEntity<?> create(@RequestBody PostDTO dto){
        Post p = new Post();
        p.setTitle(dto.title());
        p.setContent(dto.content());
        if(dto.authorId() != null){
            Optional<User> u = userRepository.findById(dto.authorId());
            u.ifPresent(p::setAuthor);
        }
        postRepository.save(p);
        return ResponseEntity.ok().build();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PostDTO> get(@PathVariable Long id){
        return postRepository.findById(id).map(p -> ResponseEntity.ok(new PostDTO(p.getId(), p.getTitle(), p.getContent(),
            p.getAuthor()==null?null:p.getAuthor().getId(),
            p.getAuthor()==null?null:p.getAuthor().getUsername()))).orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @RequestBody PostDTO dto){
        return postRepository.findById(id).map(p -> {
            p.setTitle(dto.title()); p.setContent(dto.content());
            postRepository.save(p);
            return ResponseEntity.ok().build();
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id){
        postRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }
}
