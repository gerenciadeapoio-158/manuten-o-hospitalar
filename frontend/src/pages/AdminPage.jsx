import { useEffect, useState } from 'react'
import NavBar from '../components/NavBar'
import api from '../api/client'

export default function AdminPage() {
  const [dashboard, setDashboard] = useState(null)
  const [chamados, setChamados] = useState([])

  useEffect(() => {
    api.get('/chamados/dashboard').then((r) => setDashboard(r.data))
    api.get('/chamados').then((r) => setChamados(r.data))
  }, [])

  const atualizar = async (id, status) => {
    await api.put(`/chamados/${id}/status`, { status, observacao: 'Atualização administrativa' })
    const { data } = await api.get('/chamados')
    setChamados(data)
  }

  return (
    <main>
      <NavBar />
      <section className="container">
        <h2>Painel administrativo</h2>
        {dashboard && (
          <div className="card">
            <p>Chamados no período: {dashboard.chamadosPeriodo}</p>
            <p>Tempo médio de resolução (h): {dashboard.tempoMedioResolucaoHoras?.toFixed(2)}</p>
            <p>Por urgência: {JSON.stringify(dashboard.chamadosPorUrgencia)}</p>
          </div>
        )}
        {chamados.map((c) => (
          <article className="card" key={c.id}>
            <h3>#{c.id} - {c.local}</h3>
            <p>{c.descricao}</p>
            <p>Status atual: {c.status}</p>
            <div className="row">
              <button onClick={() => atualizar(c.id, 'ABERTO')}>Aberto</button>
              <button onClick={() => atualizar(c.id, 'EM_ANDAMENTO')}>Em andamento</button>
              <button onClick={() => atualizar(c.id, 'CONCLUIDO')}>Concluído</button>
            </div>
          </article>
        ))}
      </section>
    </main>
  )
}
