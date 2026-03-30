import { useEffect, useState } from 'react'
import NavBar from '../components/NavBar'
import api from '../api/client'

export default function HomePage() {
  const [home, setHome] = useState(null)

  useEffect(() => {
    api.get('/chamados/home').then((res) => setHome(res.data))
  }, [])

  if (!home) return <p>Carregando...</p>

  return (
    <main>
      <NavBar />
      <section className="grid">
        <article className="card"><h3>Colaborador</h3><p>{home.nome}</p></article>
        <article className="card"><h3>Setor</h3><p>{home.setor}</p></article>
        <article className="card"><h3>Abertos</h3><p>{home.chamadosAbertos}</p></article>
        <article className="card">
          <h3>Status</h3>
          {Object.entries(home.statusChamados).map(([k, v]) => <p key={k}>{k}: {v}</p>)}
        </article>
      </section>
    </main>
  )
}
