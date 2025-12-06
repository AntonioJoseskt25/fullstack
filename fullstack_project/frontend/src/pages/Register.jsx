import React, {useState} from 'react';
import api from '../services/api';
import { TextField, Button } from '@mui/material';
import { useNavigate } from 'react-router-dom';

export default function Register(){
  const [username,setUsername]=useState(''); const [password,setPassword]=useState('');
  const navigate = useNavigate();
  const submit = async ()=> {
    try{
      await api.post('/auth/register',{username,password});
      alert('Registered');
      navigate('/login');
    }catch(e){ alert('Registration failed'); }
  }
  return (
    <div>
      <h2>Register</h2>
      <TextField label="Username" value={username} onChange={e=>setUsername(e.target.value)} fullWidth/>
      <TextField label="Password" type="password" value={password} onChange={e=>setPassword(e.target.value)} fullWidth/>
      <Button variant="contained" onClick={submit}>Register</Button>
    </div>
  )
}
