import { useEffect, useState } from 'react'
import Layout from '../../components/Layout.jsx'
import { Alerta, Carregando, formatarPeriodo, ROTULO_TIPO, SeloPeriodo, SeloSituacao } from '../../components/ui.jsx'
import { api } from '../../api.js'

const MAX = { OBRIGATORIA: 4, OPTATIVA: 2 }

export default function Matricula() {
  const [dados, setDados] = useState(null)
  const [modo, setModo] = useState('selecao') // 'selecao' | 'resumo'
  const [selecionadas, setSelecionadas] = useState([])
  const [mensagem, setMensagem] = useState('')
  const [erro, setErro] = useState('')
  const [enviando, setEnviando] = useState(false)

  useEffect(() => {
    api('/aluno/matricula')
      .then((visao) => {
        setDados(visao)
        setModo(visao.ofertas.some((o) => o.matriculado) ? 'resumo' : 'selecao')
      })
      .catch((e) => {
        setErro(e.message)
        setDados(false)
      })
  }, [])

  if (dados === null) return <Layout trilha="Aluno / Matrícula"><Carregando /></Layout>
  if (dados === false) {
    return (
      <Layout trilha="Aluno / Matrícula">
        <h1>Matrícula</h1>
        <Alerta>{erro}</Alerta>
      </Layout>
    )
  }

  const { ofertas, periodo } = dados
  const aberto = periodo.aberto
  const matriculadas = ofertas.filter((o) => o.matriculado)
  const contar = (tipo) =>
    matriculadas.filter((o) => o.tipo === tipo).length + ofertas.filter((o) => selecionadas.includes(o.id) && o.tipo === tipo).length

  function alternar(oferta) {
    setErro('')
    setSelecionadas((atual) => (atual.includes(oferta.id) ? atual.filter((id) => id !== oferta.id) : [...atual, oferta.id]))
  }

  async function confirmar() {
    setErro('')
    setEnviando(true)
    try {
      const resultado = await api('/aluno/matriculas', { method: 'POST', corpo: { ofertaIds: selecionadas } })
      setDados(resultado.curriculo)
      setMensagem(resultado.mensagem)
      setSelecionadas([])
      setModo('resumo')
    } catch (e) {
      setErro(e.message)
    } finally {
      setEnviando(false)
    }
  }

  async function cancelar(oferta) {
    if (!window.confirm(`Cancelar a matrícula em ${oferta.disciplina}?`)) return
    setErro('')
    try {
      const visao = await api(`/aluno/matriculas/${oferta.id}`, { method: 'DELETE' })
      setDados(visao)
      setMensagem('')
      if (!visao.ofertas.some((o) => o.matriculado)) setModo('selecao')
    } catch (e) {
      setErro(e.message)
    }
  }

  const cabecalho = (
    <>
      <p className="sobretitulo">Aluno / Semestre {dados.semestre}</p>
      <section className="cartao linha-cartao">
        <div>
          <h2>Período de matrícula</h2>
          <p className="nota">{formatarPeriodo(periodo.dataInicio, periodo.dataFim)}</p>
        </div>
        <SeloPeriodo periodo={periodo} />
      </section>
    </>
  )

  // ---------------------------------------------------------------- minhas matrículas
  if (modo === 'resumo') {
    const obrigatorias = contar('OBRIGATORIA')
    const optativas = contar('OPTATIVA')
    const podeAdicionar = aberto && (obrigatorias < MAX.OBRIGATORIA || optativas < MAX.OPTATIVA)

    return (
      <Layout trilha="Aluno / Matrícula">
        {cabecalho}
        <div className="cabecalho-pagina">
          <div>
            <h1>Minhas matrículas</h1>
            <p className="subtitulo">Consulte suas inscrições e cancele disciplinas enquanto o período estiver aberto.</p>
          </div>
          {podeAdicionar && <button type="button" className="botao" onClick={() => setModo('selecao')}>Adicionar disciplinas</button>}
        </div>

        {mensagem && <Alerta tom="ok" titulo="Matrícula confirmada">{mensagem.replace('Matrícula confirmada. ', '')}</Alerta>}
        <Alerta>{erro}</Alerta>

        <section className="cartao">
          <div className="linha-cartao">
            <h2 className="cartao-titulo">Disciplinas matriculadas</h2>
            <span className="selo selo-ok">{obrigatorias} obrigatórias · {optativas} optativas</span>
          </div>
          <table className="tabela">
            <thead>
              <tr><th>Disciplina</th><th>Tipo</th><th>Situação</th><th className="direita">Ação</th></tr>
            </thead>
            <tbody>
              {matriculadas.map((o) => (
                <tr key={o.id}>
                  <td>{o.disciplina}</td>
                  <td>{ROTULO_TIPO[o.tipo]}</td>
                  <td><SeloSituacao situacao={o.situacao} /></td>
                  <td className="direita">
                    <button type="button" className="botao-perigo" disabled={!aberto} onClick={() => cancelar(o)}>Cancelar matrícula</button>
                  </td>
                </tr>
              ))}
            </tbody>
          </table>
        </section>
      </Layout>
    )
  }

  // ---------------------------------------------------------------- selecionar disciplinas
  function Grupo({ tipo, titulo }) {
    const lista = ofertas.filter((o) => o.tipo === tipo)
    const total = contar(tipo)
    const limiteAtingido = total >= MAX[tipo]
    return (
      <section className="cartao">
        <div className="linha-cartao">
          <h2 className="cartao-titulo">{titulo}</h2>
          <span className={`selo ${limiteAtingido ? 'selo-ok' : 'selo-neutro'}`}>{total} de {MAX[tipo]}</span>
        </div>
        <table className="tabela">
          <thead>
            <tr><th>Disciplina</th><th className="direita">Inscritos</th></tr>
          </thead>
          <tbody>
            {lista.map((o) => {
              const marcada = o.matriculado || selecionadas.includes(o.id)
              const bloqueada = o.matriculado || !aberto || (o.lotada && !marcada) || (limiteAtingido && !marcada)
              return (
                <tr key={o.id} className={bloqueada && !marcada ? 'esmaecida' : ''}>
                  <td>
                    <label className="opcao">
                      <input type="checkbox" checked={marcada} disabled={bloqueada} onChange={() => alternar(o)} />
                      <span>
                        {o.disciplina}
                        {o.matriculado && <small className="nota-linha">Já matriculado</small>}
                        {o.lotada && !o.matriculado && <small className="nota-linha erro">Lotada · inscrições encerradas</small>}
                      </span>
                    </label>
                  </td>
                  <td className="direita">{o.inscritos} / {o.vagas}</td>
                </tr>
              )
            })}
          </tbody>
        </table>
      </section>
    )
  }

  const novas = selecionadas.length
  return (
    <Layout trilha="Aluno / Matrícula">
      {cabecalho}
      <div className="cabecalho-pagina">
        <div>
          <h1>Selecionar disciplinas</h1>
          <p className="subtitulo">Escolha 4 disciplinas obrigatórias e 2 optativas para se matricular no semestre.</p>
        </div>
        {matriculadas.length > 0 && <button type="button" className="botao-secundario" onClick={() => setModo('resumo')}>Voltar às minhas matrículas</button>}
      </div>

      {!aberto && <Alerta tom="aviso">O período de matrícula não está aberto. Não é possível se matricular agora.</Alerta>}

      <div className="duas-colunas iguais">
        <Grupo tipo="OBRIGATORIA" titulo="Obrigatórias" />
        <Grupo tipo="OPTATIVA" titulo="Optativas" />
      </div>

      <Alerta>{erro}</Alerta>
      <section className="cartao linha-cartao">
        <div>
          <h2>{novas} {novas === 1 ? 'disciplina selecionada' : 'disciplinas selecionadas'}</h2>
          <p className="nota">{ofertas.filter((o) => selecionadas.includes(o.id) && o.tipo === 'OBRIGATORIA').length} obrigatórias e {ofertas.filter((o) => selecionadas.includes(o.id) && o.tipo === 'OPTATIVA').length} optativas</p>
        </div>
        <button type="button" className="botao" disabled={!aberto || novas === 0 || enviando} onClick={confirmar}>
          {enviando ? 'Confirmando…' : 'Confirmar matrícula'}
        </button>
      </section>
    </Layout>
  )
}
