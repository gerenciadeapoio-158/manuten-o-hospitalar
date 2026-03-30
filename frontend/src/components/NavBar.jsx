import { Link } from 'react-router-dom'
import { useAuth } from '../context/AuthContext'

export default function NavBar() {
  const { logout } = useAuth()

  return (
    <header className="nav">
      <h1>Manutenção Hospitalar</h1>
      <nav>
        <Link to="/">Início</Link>
        <Link to="/scanner">Scanner</Link>
        <Link to="/chamados">Chamados</Link>
        <Link to="/admin">Admin</Link>
        <button onClick={logout}>Sair</button>
      </nav>
    </header>
  )
}
