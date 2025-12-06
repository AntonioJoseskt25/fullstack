import React from 'react'
import { createRoot } from 'react-dom/client'
import { BrowserRouter, Routes, Route, Link } from 'react-router-dom'
import { Container, AppBar, Toolbar, Button } from '@mui/material'
import Posts from './pages/Posts'
import Login from './pages/Login'
import Register from './pages/Register'
import NewPost from './pages/NewPost'

function App(){
  return (
    <BrowserRouter>
      <AppBar position="static">
        <Toolbar>
          <Button color="inherit" href="/">Home</Button>
          <Button color="inherit" href="/login">Login</Button>
          <Button color="inherit" href="/register">Register</Button>
        </Toolbar>
      </AppBar>
      <Container>
        <Routes>
          <Route path="/" element={<Posts/>} />
          <Route path="/login" element={<Login/>} />
          <Route path="/register" element={<Register/>} />
          <Route path="/new" element={<NewPost/>} />
        </Routes>
      </Container>
    </BrowserRouter>
  )
}

createRoot(document.getElementById('root')).render(<App />)
