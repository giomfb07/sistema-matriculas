import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import Layout from '../../components/Layout.jsx'
import { Alerta, Carregando, formatarPeriodo, ROTULO_TIPO, SeloPeriodo, SeloSituacao } from '../../components/ui.jsx'
import { api } from '../../api.js'

export default function Curriculo() {
  const navegar = useNavigate()
  const [lista, setLista] = useState(null)
  const [selecionado, setSelecionado] = useState('')
  const [curriculo, setCurriculo] = useState(null)
  const [erro, setErro] = useState('')
  const [editandoPeriodo, setEditandoPeriodo] = useState(false)
  const [datas, setDatas] = useState({ dataInicio: '', dataFim: '' })

  useEffect(() => {
    api('/secretaria/curriculos')
      .then((resumos) => {
        setLista(resumos)
        if (resumos.length > 0) setSelecionado(resumos[0].id)
      })
      .catch((e) => {
        setErro(e.message)
        setLista([])
      })
  }, [])

  useEffect(() => {
    if (!selecionado) return
    setCurriculo(null)
    api(`/secretaria/curriculos/${selecionado}`).then(setCurriculo).catch((e) => setErro(e.message))
  }, [selecionado])

  function abrirEdicaoPeriodo() {
    setDatas({ dataInicio: curriculo.periodo.dataInicio, dataFim: curriculo.periodo.dataFim })
    setErro('')
    setEditandoPeriodo(true)
  }

  async function salvarPeriodo(evento) {
    evento.preventDefault()
    setErro('')
    try {
      setCurriculo(await api(`/secretaria/curriculos/${curriculo.id}/periodo`, { method: 'PUT', corpo: datas }))
      setEditandoPeriodo(false)
    } catch (e) {
      setErro(e.message)
    }
  }

  return (
    <Layout trilha="Secretaria / Currículo">
      <div className="cabecalho-pagina">
        <div>
          <p className="sobretitulo">Secretaria</p>
          <h1>Currículo do semestre</h1>
          <p className="subtitulo">Consulte as disciplinas do curso e a situação após o período de matrícula.</p>
        </div>
        <button type="button" className="botao" onClick={() => navegar('/secretaria/curriculo/novo')}>Gerar currículo</button>
      </div>

      {lista === null && <Carregando />}
      {lista?.length === 0 && (
        <section className="cartao">
          <p className="vazio">Nenhum currículo foi gerado ainda. Use “Gerar currículo” para montar o primeiro semestre.</p>
        </section>
      )}

      {lista?.length > 1 && (
        <label className="campo campo-semestre">
          <span>Semestre</span>
          <select value={selecionado} onChange={(e) => setSelecionado(e.target.value)}>
            {lista.map((r) => <option key={r.id} value={r.id}>{r.semestre} · {r.curso}</option>)}
          </select>
        </label>
      )}

      <Alerta>{erro}</Alerta>

      {curriculo && (
        <>
          <section className="cartao">
            <div className="resumo">
              <div>
                <p className="rotulo-pequeno">Curso</p>
                <p className="resumo-valor">{curriculo.curso}</p>
              </div>
              <div className="resumo-numeros">
                <div>
                  <p className="rotulo-pequeno">Créditos do curso</p>
                  <p className="resumo-valor">{curriculo.creditos}</p>
                </div>
                <div>
                  <p className="rotulo-pequeno">Semestre</p>
                  <p className="resumo-valor">{curriculo.semestre}</p>
                </div>
              </div>
            </div>

            <div className="linha-periodo">
              {editandoPeriodo ? (
                <form className="periodo-form" onSubmit={salvarPeriodo}>
                  <label className="campo">
                    <span>Início do período</span>
                    <input type="date" required value={datas.dataInicio}
                           onChange={(e) => setDatas({ ...datas, dataInicio: e.target.value })} />
                  </label>
                  <label className="campo">
                    <span>Fim do período</span>
                    <input type="date" required value={datas.dataFim}
                           onChange={(e) => setDatas({ ...datas, dataFim: e.target.value })} />
                  </label>
                  <button type="button" className="botao-secundario" onClick={() => setEditandoPeriodo(false)}>Cancelar</button>
                  <button type="submit" className="botao">Salvar período</button>
                </form>
              ) : (
                <>
                  <span>Período de matrícula · {formatarPeriodo(curriculo.periodo.dataInicio, curriculo.periodo.dataFim)}</span>
                  <span className="grupo">
                    {curriculo.periodo.status !== 'ENCERRADO' && (
                      <button type="button" className="link" onClick={abrirEdicaoPeriodo}>Alterar período</button>
                    )}
                    <SeloPeriodo periodo={curriculo.periodo} />
                  </span>
                </>
              )}
            </div>
          </section>

          <section className="cartao">
            <h2 className="cartao-titulo">Disciplinas do currículo</h2>
            <p className="nota">Ao encerrar o período, disciplinas com pelo menos 3 inscritos ficam ativas.</p>
            <div className="rolagem">
              <table className="tabela">
                <thead>
                  <tr><th>Disciplina</th><th>Tipo</th><th>Professor</th><th>Inscritos</th><th>Situação</th></tr>
                </thead>
                <tbody>
                  {curriculo.ofertas.map((o) => (
                    <tr key={o.id}>
                      <td><strong>{o.disciplina}</strong></td>
                      <td>{ROTULO_TIPO[o.tipo]}</td>
                      <td>{o.professor}</td>
                      <td>{o.inscritos} / {o.vagas}</td>
                      <td><SeloSituacao situacao={o.situacao} /></td>
                    </tr>
                  ))}
                </tbody>
              </table>
            </div>
          </section>
        </>
      )}
    </Layout>
  )
}
