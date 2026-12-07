import { useCallback, useEffect, useState } from 'react'
import Layout from './Layout.jsx'
import { Alerta, Carregando } from './ui.jsx'
import { api } from '../api.js'

/**
 * Tela de manutenção (lista + painel de edição) usada pela secretaria para
 * disciplinas, professores e alunos.
 */
export default function CadastroPage({ trilha, titulo, subtitulo, novoRotulo, tituloLista, colunaRotulo, endpoint, campos, texto }) {
  const [itens, setItens] = useState(null)
  const [edicao, setEdicao] = useState(null) // { id } para editar, { id: null } para novo
  const [valores, setValores] = useState({})
  const [erro, setErro] = useState('')
  const [salvando, setSalvando] = useState(false)

  const carregar = useCallback(async () => {
    try {
      setItens(await api(endpoint))
    } catch (e) {
      setErro(e.message)
      setItens([])
    }
  }, [endpoint])

  useEffect(() => {
    carregar()
  }, [carregar])

  function abrirNovo() {
    setErro('')
    setEdicao({ id: null })
    setValores({})
  }

  function abrirEdicao(item) {
    setErro('')
    setEdicao({ id: item.id })
    setValores(Object.fromEntries(campos.map((c) => [c.nome, c.tipo === 'password' ? '' : item[c.nome] ?? ''])))
  }

  function fechar() {
    setEdicao(null)
    setErro('')
  }

  async function salvar(evento) {
    evento.preventDefault()
    setSalvando(true)
    setErro('')
    try {
      if (edicao.id) await api(`${endpoint}/${edicao.id}`, { method: 'PUT', corpo: valores })
      else await api(endpoint, { method: 'POST', corpo: valores })
      await carregar()
      setEdicao(null)
    } catch (e) {
      setErro(e.message)
    } finally {
      setSalvando(false)
    }
  }

  async function excluir() {
    if (!window.confirm('Excluir este cadastro? Esta ação não pode ser desfeita.')) return
    setSalvando(true)
    setErro('')
    try {
      await api(`${endpoint}/${edicao.id}`, { method: 'DELETE' })
      await carregar()
      setEdicao(null)
    } catch (e) {
      setErro(e.message)
    } finally {
      setSalvando(false)
    }
  }

  const novo = edicao && !edicao.id

  return (
    <Layout trilha={trilha}>
      <div className="cabecalho-pagina">
        <div>
          <p className="sobretitulo">Secretaria</p>
          <h1>{titulo}</h1>
          <p className="subtitulo">{subtitulo}</p>
        </div>
        <button type="button" className="botao" onClick={abrirNovo}>{novoRotulo}</button>
      </div>

      <div className="duas-colunas">
        <section className="cartao">
          <h2 className="cartao-titulo">{tituloLista}</h2>
          {itens === null ? (
            <Carregando />
          ) : itens.length === 0 ? (
            <p className="vazio">Nada cadastrado ainda. Use “{novoRotulo}” para começar.</p>
          ) : (
            <table className="tabela">
              <thead>
                <tr><th>{colunaRotulo}</th><th className="direita">Ação</th></tr>
              </thead>
              <tbody>
                {itens.map((item) => (
                  <tr key={item.id} className={edicao?.id === item.id ? 'selecionada' : ''}>
                    <td>{texto(item)}</td>
                    <td className="direita">
                      <button type="button" className="link" onClick={() => abrirEdicao(item)}>Editar</button>
                    </td>
                  </tr>
                ))}
              </tbody>
            </table>
          )}
        </section>

        {edicao && (
          <form className="cartao painel-edicao" onSubmit={salvar}>
            <p className="sobretitulo">{novo ? 'Cadastro' : 'Edição'}</p>
            <h2>{novo ? novoRotulo : `Editar ${titulo.toLowerCase().replace(/e?s$/, '')}`}</h2>

            {campos.map((campo) => (
              <label key={campo.nome} className="campo">
                <span>{campo.tipo === 'password' && novo ? 'Senha' : campo.rotulo}</span>
                <input
                  type={campo.tipo || 'text'}
                  value={valores[campo.nome] ?? ''}
                  placeholder={campo.placeholder}
                  required={campo.tipo === 'password' ? novo : true}
                  autoComplete="off"
                  onChange={(e) => setValores({ ...valores, [campo.nome]: e.target.value })}
                />
              </label>
            ))}

            <Alerta>{erro}</Alerta>
            <div className="acoes">
              {!novo && (
                <button type="button" className="botao-perigo empurrar" disabled={salvando} onClick={excluir}>Excluir</button>
              )}
              <button type="button" className="botao-secundario" onClick={fechar}>Cancelar</button>
              <button type="submit" className="botao" disabled={salvando}>{salvando ? 'Salvando…' : 'Salvar'}</button>
            </div>
          </form>
        )}
      </div>
    </Layout>
  )
}
