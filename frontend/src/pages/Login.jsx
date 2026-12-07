import { useState } from 'react'
import { Navigate, useNavigate } from 'react-router-dom'
import { ROTA_INICIAL, useAuth } from '../auth.jsx'
import { Alerta } from '../components/ui.jsx'

export default function Login() {
  const { sessao, entrar } = useAuth()
  const navegar = useNavigate()
  const [usuario, setUsuario] = useState('')
  const [senha, setSenha] = useState('')
  const [erro, setErro] = useState('')
  const [enviando, setEnviando] = useState(false)

  if (sessao) return <Navigate to={ROTA_INICIAL[sessao.perfil]} replace />

  async function enviar(evento) {
    evento.preventDefault()
    setErro('')
    setEnviando(true)
    try {
      const resposta = await entrar(usuario.trim(), senha)
      navegar(ROTA_INICIAL[resposta.perfil], { replace: true })
    } catch (e) {
      setErro(e.message)
    } finally {
      setEnviando(false)
    }
  }

  return (
    <div className="login">
      <section className="login-marca">
        <div className="marca">
          <span className="logo">M.</span>
          <small className="marca-texto">Sistema acadêmico</small>
        </div>
        <div>
          <span className="traco" />
          <h1>Sistema de Matrículas</h1>
          <p>Acesso acadêmico para alunos, professores e secretaria.</p>
        </div>
        <ul className="login-perfis">
          <li>01 Aluno</li>
          <li>02 Professor</li>
          <li>03 Secretaria</li>
        </ul>
      </section>

      <section className="login-form">
        <form onSubmit={enviar}>
          <p className="sobretitulo">Acesso ao sistema</p>
          <h2>Entrar</h2>
          <p className="subtitulo">Informe seu usuário e sua senha para acessar o sistema.</p>

          <label className="campo">
            <span>Usuário</span>
            <input value={usuario} onChange={(e) => setUsuario(e.target.value)} placeholder="Digite seu usuário"
                   autoComplete="username" required autoFocus />
          </label>
          <label className="campo">
            <span>Senha</span>
            <input type="password" value={senha} onChange={(e) => setSenha(e.target.value)} placeholder="Digite sua senha"
                   autoComplete="current-password" required />
          </label>

          <Alerta>{erro}</Alerta>
          <button type="submit" className="botao largo" disabled={enviando}>{enviando ? 'Entrando…' : 'Entrar'}</button>
        </form>
      </section>
    </div>
  )
}
