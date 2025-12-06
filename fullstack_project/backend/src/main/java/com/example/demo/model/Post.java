package com.example.demo.model;

import jakarta.persistence.*;

@Entity
@Table(name="posts")
public class Post {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    @Column(length=2000)
    private String content;
    @ManyToOne
    private User author;
    public Post(){}
    public Long getId(){return id;}
    public void setId(Long id){this.id=id;}
    public String getTitle(){return title;}
    public void setTitle(String t){this.title=t;}
    public String getContent(){return content;}
    public void setContent(String c){this.content=c;}
    public User getAuthor(){return author;}
    public void setAuthor(User a){this.author=a;}
}
