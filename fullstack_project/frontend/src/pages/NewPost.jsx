import React, {useState} from 'react';
import api from '../services/api';
import { TextField, Button } from '@mui/material';
import { useNavigate } from 'react-router-dom';

export default function NewPost(){
  const [title,setTitle]=useState(''); const [content,setContent]=useState('');
  const navigate = useNavigate();
  const submit = async ()=> {
    try{
      await api.post('/api/posts',{title,content});
      alert('Created');
      navigate('/');
    }catch(e){ alert('Create failed'); }
  }
  return (
    <div>
      <h2>New Post</h2>
      <TextField label="Title" value={title} onChange={e=>setTitle(e.target.value)} fullWidth/>
      <TextField label="Content" value={content} onChange={e=>setContent(e.target.value)} fullWidth multiline rows={6}/>
      <Button variant="contained" onClick={submit}>Create</Button>
    </div>
  )
}
