import { createContext, useContext, useState } from 'react'
import { api, lerSessao, salvarSessao } from './api.js'

const AuthContext = createContext(null)

export const ROTA_INICIAL = {
  SECRETARIA: '/secretaria/curriculo',
  ALUNO: '/aluno/matricula',
  PROFESSOR: '/professor/disciplinas',
}

export function AuthProvider({ children }) {
  const [sessao, setSessao] = useState(lerSessao())

  async function entrar(usuario, senha) {
    const resposta = await api('/auth/login', { method: 'POST', corpo: { usuario, senha } })
    salvarSessao(resposta)
    setSessao(resposta)
    return resposta
  }

  function sair() {
    salvarSessao(null)
    setSessao(null)
  }

  return <AuthContext.Provider value={{ sessao, entrar, sair }}>{children}</AuthContext.Provider>
}

export function useAuth() {
  return useContext(AuthContext)
}
