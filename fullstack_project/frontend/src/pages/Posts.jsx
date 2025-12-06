import React, {useEffect, useState} from 'react';
import api from '../services/api';
import { Button, List, ListItem, ListItemText } from '@mui/material';
import { Link } from 'react-router-dom';

export default function Posts(){
  const [posts, setPosts] = useState([]);
  useEffect(()=>{ api.get('/api/posts').then(r=>setPosts(r.data)).catch(()=>{}); },[]);
  return (
    <div>
      <h2>Posts</h2>
      <Button variant="contained" component={Link} to="/new">New Post</Button>
      <List>
        {posts.map(p=>(
          <ListItem key={p.id}>
            <ListItemText primary={p.title} secondary={p.content} />
          </ListItem>
        ))}
      </List>
    </div>
  )
}
