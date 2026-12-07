// Cliente HTTP da API. O token JWT fica no localStorage.
const BASE = import.meta.env.VITE_API_URL || ''
const CHAVE = 'matriculas.sessao'

export function lerSessao() {
  try {
    return JSON.parse(localStorage.getItem(CHAVE)) || null
  } catch {
    return null
  }
}

export function salvarSessao(sessao) {
  if (sessao) localStorage.setItem(CHAVE, JSON.stringify(sessao))
  else localStorage.removeItem(CHAVE)
}

export async function api(caminho, { method = 'GET', corpo } = {}) {
  const sessao = lerSessao()
  const resposta = await fetch(`${BASE}/api${caminho}`, {
    method,
    headers: {
      ...(corpo !== undefined ? { 'Content-Type': 'application/json' } : {}),
      ...(sessao?.token ? { Authorization: `Bearer ${sessao.token}` } : {}),
    },
    body: corpo !== undefined ? JSON.stringify(corpo) : undefined,
  })

  if (resposta.status === 401 && caminho !== '/auth/login') {
    // token expirado ou inválido: volta para o login
    salvarSessao(null)
    window.location.assign('/login')
    throw new Error('Sua sessão expirou. Entre novamente.')
  }

  const texto = await resposta.text()
  const dados = texto ? JSON.parse(texto) : null
  if (!resposta.ok) {
    throw new Error(dados?.mensagem || 'Não foi possível concluir a operação.')
  }
  return dados
}
