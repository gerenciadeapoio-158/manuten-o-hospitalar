import { useEffect, useState } from 'react'
import NavBar from '../components/NavBar'
import api from '../api/client'

export default function ChamadosPage() {
  const [chamados, setChamados] = useState([])

  useEffect(() => {
    api.get('/chamados/meus').then((res) => setChamados(res.data))
  }, [])

  return (
    <main>
      <NavBar />
      <section className="container">
        <h2>Meus chamados</h2>
        {chamados.map((c) => (
          <article className="card" key={c.id}>
            <h3>#{c.id} - {c.tipoManutencao}</h3>
            <p>{c.descricao}</p>
            <p>Status: {c.status}</p>
            <p>Urgência: {c.urgencia}</p>
            <p>Local: {c.local}</p>
          </article>
        ))}
      </section>
    </main>
  )
}
