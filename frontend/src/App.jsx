import { Navigate, Route, Routes } from 'react-router-dom'
import { ROTA_INICIAL, useAuth } from './auth.jsx'
import Login from './pages/Login.jsx'
import Curriculo from './pages/secretaria/Curriculo.jsx'
import GerarCurriculo from './pages/secretaria/GerarCurriculo.jsx'
import Disciplinas from './pages/secretaria/Disciplinas.jsx'
import Professores from './pages/secretaria/Professores.jsx'
import Alunos from './pages/secretaria/Alunos.jsx'
import Matricula from './pages/aluno/Matricula.jsx'
import AlunosMatriculados from './pages/professor/AlunosMatriculados.jsx'

// Só deixa passar quem está logado com o perfil exigido.
function Protegida({ perfil, children }) {
  const { sessao } = useAuth()
  if (!sessao) return <Navigate to="/login" replace />
  if (sessao.perfil !== perfil) return <Navigate to={ROTA_INICIAL[sessao.perfil]} replace />
  return children
}

function Inicio() {
  const { sessao } = useAuth()
  return <Navigate to={sessao ? ROTA_INICIAL[sessao.perfil] : '/login'} replace />
}

export default function App() {
  return (
    <Routes>
      <Route path="/login" element={<Login />} />

      <Route path="/secretaria/curriculo" element={<Protegida perfil="SECRETARIA"><Curriculo /></Protegida>} />
      <Route path="/secretaria/curriculo/novo" element={<Protegida perfil="SECRETARIA"><GerarCurriculo /></Protegida>} />
      <Route path="/secretaria/disciplinas" element={<Protegida perfil="SECRETARIA"><Disciplinas /></Protegida>} />
      <Route path="/secretaria/professores" element={<Protegida perfil="SECRETARIA"><Professores /></Protegida>} />
      <Route path="/secretaria/alunos" element={<Protegida perfil="SECRETARIA"><Alunos /></Protegida>} />

      <Route path="/aluno/matricula" element={<Protegida perfil="ALUNO"><Matricula /></Protegida>} />
      <Route path="/professor/disciplinas" element={<Protegida perfil="PROFESSOR"><AlunosMatriculados /></Protegida>} />

      <Route path="*" element={<Inicio />} />
    </Routes>
  )
}
