import { useEffect, useState } from 'react'
import Layout from '../../components/Layout.jsx'
import { Alerta, Carregando, ROTULO_TIPO } from '../../components/ui.jsx'
import { api } from '../../api.js'

export default function AlunosMatriculados() {
  const [dados, setDados] = useState(null)
  const [ofertaId, setOfertaId] = useState('')
  const [alunos, setAlunos] = useState(null)
  const [erro, setErro] = useState('')

  useEffect(() => {
    api('/professor/disciplinas')
      .then((visao) => {
        setDados(visao)
        if (visao.ofertas.length > 0) setOfertaId(visao.ofertas[0].id)
      })
      .catch((e) => {
        setErro(e.message)
        setDados(false)
      })
  }, [])

  useEffect(() => {
    if (!ofertaId) return
    setAlunos(null)
    api(`/professor/disciplinas/${ofertaId}/alunos`).then(setAlunos).catch((e) => setErro(e.message))
  }, [ofertaId])

  const oferta = dados?.ofertas?.find((o) => o.id === ofertaId)

  return (
    <Layout trilha="Professor / Minhas disciplinas">
      <div className="cabecalho-pagina">
        <div>
          <p className="sobretitulo">Professor{dados ? ` / Semestre ${dados.semestre}` : ''}</p>
          <h1>Alunos matriculados</h1>
          <p className="subtitulo">Selecione uma disciplina para consultar os alunos inscritos.</p>
        </div>
      </div>

      <Alerta>{erro}</Alerta>
      {dados === null && <Carregando />}
      {dados && dados.ofertas.length === 0 && (
        <section className="cartao"><p className="vazio">Você não ministra disciplinas neste semestre.</p></section>
      )}

      {dados && dados.ofertas.length > 0 && (
        <div className="duas-colunas">
          <section className="cartao">
            <h2 className="cartao-titulo">Minhas disciplinas</h2>
            <p className="nota">Semestre {dados.semestre}</p>
            <ul className="lista-selecao">
              {dados.ofertas.map((o) => (
                <li key={o.id}>
                  <button type="button" className={o.id === ofertaId ? 'ativa' : ''} onClick={() => setOfertaId(o.id)}>
                    <strong>{o.disciplina}</strong>
                    <small>{o.inscritos} inscritos</small>
                  </button>
                </li>
              ))}
            </ul>
          </section>

          <section className="cartao">
            {oferta && (
              <div className="linha-cartao">
                <div>
                  <h2>{oferta.disciplina}</h2>
                  <p className="nota">{dados.curso} · {ROTULO_TIPO[oferta.tipo]}</p>
                </div>
                <span className="selo selo-ok">{oferta.inscritos} matriculados</span>
              </div>
            )}
            {alunos === null ? <Carregando /> : alunos.length === 0 ? (
              <p className="vazio">Nenhum aluno matriculado nesta disciplina até agora.</p>
            ) : (
              <table className="tabela">
                <thead><tr><th>Usuário do aluno</th></tr></thead>
                <tbody>{alunos.map((a) => <tr key={a.id}><td>{a.usuario}</td></tr>)}</tbody>
              </table>
            )}
          </section>
        </div>
      )}
    </Layout>
  )
}
