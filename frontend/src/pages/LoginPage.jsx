import { useState } from 'react'
import { useNavigate } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'
import api from '../api/client'

export default function LoginPage() {
  const { login } = useAuth()
  const navigate = useNavigate()
  const [email, setEmail] = useState('admin@hospital.com')
  const [senha, setSenha] = useState('123456')

  const handleLogin = async (e) => {
    e.preventDefault()
    const { data } = await api.post('/auth/login', { email, senha })
    login(data.token)
    navigate('/')
  }

  return (
    <main className="container">
      <form className="card" onSubmit={handleLogin}>
        <h2>Login seguro</h2>
        <input value={email} onChange={(e) => setEmail(e.target.value)} placeholder="E-mail" />
        <input value={senha} onChange={(e) => setSenha(e.target.value)} type="password" placeholder="Senha" />
        <button type="submit">Entrar</button>
      </form>
    </main>
  )
}
