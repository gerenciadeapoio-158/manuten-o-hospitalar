import { useRef, useState } from 'react'
import { BrowserMultiFormatReader } from '@zxing/browser'
import NavBar from '../components/NavBar'
import api from '../api/client'

export default function ScannerPage() {
  const videoRef = useRef(null)
  const [codigo, setCodigo] = useState('')
  const [qr, setQr] = useState(null)
  const [tipos, setTipos] = useState([])
  const [form, setForm] = useState({ tipoManutencaoId: '', descricao: '', urgencia: 'MEDIA', codigoBarras: '' })

  const startScan = async () => {
    const reader = new BrowserMultiFormatReader()
    const devices = await BrowserMultiFormatReader.listVideoInputDevices()
    if (!devices.length) return
    reader.decodeFromVideoDevice(devices[0].deviceId, videoRef.current, (result) => {
      if (result) setCodigo(result.getText())
    })
  }

  const buscarQr = async () => {
    const token = codigo.split('/').pop()
    const { data } = await api.get(`/qrcodes/lookup/${token}`)
    const tiposResp = await api.get('/admin/tipos')
    setTipos(tiposResp.data)
    setQr(data)
  }

  const abrirChamado = async () => {
    await api.post('/chamados', {
      qrCodeId: qr.qrCodeId,
      tipoManutencaoId: Number(form.tipoManutencaoId),
      descricao: form.descricao,
      urgencia: form.urgencia,
      codigoBarras: form.codigoBarras || null
    })
    alert('Chamado aberto com sucesso!')
  }

  return (
    <main>
      <NavBar />
      <section className="container">
        <div className="card">
          <h2>Scanner QR/Patrimônio</h2>
          <video ref={videoRef} className="video" />
          <button onClick={startScan}>Iniciar câmera</button>
          <input value={codigo} onChange={(e) => setCodigo(e.target.value)} placeholder="Token/URL do QR Code" />
          <button onClick={buscarQr}>Validar QR Code</button>
        </div>

        {qr && (
          <div className="card">
            <h3>Abrir chamado para: {qr.local}</h3>
            <select onChange={(e) => setForm({ ...form, tipoManutencaoId: e.target.value })}>
              <option value="">Selecione o tipo</option>
              {tipos.map((t) => <option key={t.id} value={t.id}>{t.nome}</option>)}
            </select>
            <textarea placeholder="Descrição" onChange={(e) => setForm({ ...form, descricao: e.target.value })} />
            <select onChange={(e) => setForm({ ...form, urgencia: e.target.value })}>
              <option>BAIXA</option><option selected>MEDIA</option><option>ALTA</option>
            </select>
            <input placeholder="Código de barras do patrimônio (opcional)" onChange={(e) => setForm({ ...form, codigoBarras: e.target.value })} />
            <button onClick={abrirChamado}>Enviar chamado</button>
          </div>
        )}
      </section>
    </main>
  )
}
