import { Navigate, Route, Routes } from 'react-router-dom'
import LoginPage from './pages/LoginPage'
import HomePage from './pages/HomePage'
import ScannerPage from './pages/ScannerPage'
import ChamadosPage from './pages/ChamadosPage'
import AdminPage from './pages/AdminPage'
import { useAuth } from './context/AuthContext'

function PrivateRoute({ children }) {
  const { token } = useAuth()
  return token ? children : <Navigate to="/login" />
}

export default function App() {
  return (
    <Routes>
      <Route path="/login" element={<LoginPage />} />
      <Route path="/" element={<PrivateRoute><HomePage /></PrivateRoute>} />
      <Route path="/scanner" element={<PrivateRoute><ScannerPage /></PrivateRoute>} />
      <Route path="/chamados" element={<PrivateRoute><ChamadosPage /></PrivateRoute>} />
      <Route path="/admin" element={<PrivateRoute><AdminPage /></PrivateRoute>} />
    </Routes>
  )
}
