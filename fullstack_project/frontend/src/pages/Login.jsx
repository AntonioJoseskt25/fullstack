import React, {useState} from 'react';
import api from '../services/api';
import { TextField, Button } from '@mui/material';
import { useNavigate } from 'react-router-dom';

export default function Login(){
  const [username,setUsername]=useState(''); const [password,setPassword]=useState('');
  const navigate = useNavigate();
  const submit = async ()=> {
    try{
      const r = await api.post('/auth/login',{username,password});
      localStorage.setItem('token', r.data.token);
      alert('Logged in (mock token)');
      navigate('/');
    }catch(e){ alert('Login failed'); }
  }
  return (
    <div>
      <h2>Login</h2>
      <TextField label="Username" value={username} onChange={e=>setUsername(e.target.value)} fullWidth/>
      <TextField label="Password" type="password" value={password} onChange={e=>setPassword(e.target.value)} fullWidth/>
      <Button variant="contained" onClick={submit}>Login</Button>
    </div>
  )
}
