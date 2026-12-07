import { NavLink, useNavigate } from 'react-router-dom'
import { useAuth } from '../auth.jsx'

const MENUS = {
  SECRETARIA: [
    { para: '/secretaria/curriculo', rotulo: 'Currículo' },
    { para: '/secretaria/disciplinas', rotulo: 'Disciplinas' },
    { para: '/secretaria/professores', rotulo: 'Professores' },
    { para: '/secretaria/alunos', rotulo: 'Alunos' },
  ],
  ALUNO: [{ para: '/aluno/matricula', rotulo: 'Matrícula' }],
  PROFESSOR: [{ para: '/professor/disciplinas', rotulo: 'Minhas disciplinas' }],
}

const NOME_PERFIL = { SECRETARIA: 'Secretaria', ALUNO: 'Aluno', PROFESSOR: 'Professor' }

export default function Layout({ trilha, children }) {
  const { sessao, sair } = useAuth()
  const navegar = useNavigate()
  const perfil = NOME_PERFIL[sessao.perfil]

  function aoSair() {
    sair()
    navegar('/login', { replace: true })
  }

  return (
    <div className="app">
      <aside className="lateral">
        <div className="marca">
          <span className="logo">M.</span>
          <div>
            <strong>Sistema de Matrículas</strong>
            <small>Portal acadêmico</small>
          </div>
        </div>

        <nav className="menu" aria-label={`Menu de ${perfil}`}>
          <p className="menu-grupo">{perfil}</p>
          {MENUS[sessao.perfil].map((item, i) => (
            <NavLink key={item.para} to={item.para} end className={({ isActive }) => `menu-item${isActive ? ' ativo' : ''}`}>
              <span className="menu-num">{String(i + 1).padStart(2, '0')}</span>
              {item.rotulo}
            </NavLink>
          ))}
        </nav>

        <div className="lateral-rodape">
          <small className="usuario-logado">{sessao.usuario}</small>
          <button type="button" className="sair" onClick={aoSair}>Sair</button>
        </div>
      </aside>

      <div className="conteudo">
        <header className="topo">
          <span className="trilha">{trilha}</span>
          <span className="chip">{perfil}</span>
        </header>
        <main className="principal">{children}</main>
      </div>
    </div>
  )
}
