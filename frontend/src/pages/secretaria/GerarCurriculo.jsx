import { useEffect, useState } from 'react'
import { useNavigate } from 'react-router-dom'
import Layout from '../../components/Layout.jsx'
import { Alerta, Carregando } from '../../components/ui.jsx'
import { api } from '../../api.js'

function hojeISO(somarDias = 0) {
  const d = new Date()
  d.setDate(d.getDate() + somarDias)
  return `${d.getFullYear()}-${String(d.getMonth() + 1).padStart(2, '0')}-${String(d.getDate()).padStart(2, '0')}`
}

export default function GerarCurriculo() {
  const navegar = useNavigate()
  const [cursos, setCursos] = useState(null)
  const [disciplinas, setDisciplinas] = useState([])
  const [professores, setProfessores] = useState([])
  const [cursoId, setCursoId] = useState('')
  const [semestre, setSemestre] = useState('')
  const [periodo, setPeriodo] = useState({ dataInicio: hojeISO(), dataFim: hojeISO(14) })
  const [linhas, setLinhas] = useState({}) // disciplinaId -> { incluir, tipo, professorId }
  const [erro, setErro] = useState('')
  const [salvando, setSalvando] = useState(false)

  useEffect(() => {
    Promise.all([api('/secretaria/cursos'), api('/secretaria/disciplinas'), api('/secretaria/professores')])
      .then(([cs, ds, ps]) => {
        setCursos(cs)
        setDisciplinas(ds)
        setProfessores(ps)
        if (cs.length > 0) setCursoId(cs[0].id)
        setLinhas(Object.fromEntries(ds.map((d) => [d.id, { incluir: true, tipo: 'OBRIGATORIA', professorId: ps[0]?.id ?? '' }])))
      })
      .catch((e) => {
        setErro(e.message)
        setCursos([])
      })
  }, [])

  const curso = cursos?.find((c) => c.id === cursoId)
  const doCurso = disciplinas.filter((d) => d.cursoId === cursoId)

  function alterar(id, campo, valor) {
    setLinhas({ ...linhas, [id]: { ...linhas[id], [campo]: valor } })
  }

  async function gerar(evento) {
    evento.preventDefault()
    setErro('')
    const itens = doCurso
      .filter((d) => linhas[d.id]?.incluir)
      .map((d) => ({ disciplinaId: d.id, tipo: linhas[d.id].tipo, professorId: linhas[d.id].professorId }))
    if (itens.length === 0) {
      setErro('Selecione ao menos uma disciplina para o currículo.')
      return
    }
    setSalvando(true)
    try {
      await api('/secretaria/curriculos', { method: 'POST', corpo: { cursoId, semestre: semestre.trim(), periodo, itens } })
      navegar('/secretaria/curriculo')
    } catch (e) {
      setErro(e.message)
    } finally {
      setSalvando(false)
    }
  }

  return (
    <Layout trilha="Secretaria / Currículo">
      <div className="cabecalho-pagina">
        <div>
          <p className="sobretitulo">Secretaria</p>
          <h1>Gerar currículo</h1>
          <p className="subtitulo">Selecione as disciplinas do curso, indique o tipo de cada uma e atribua o professor.</p>
        </div>
      </div>

      {cursos === null ? <Carregando /> : (
        <form onSubmit={gerar}>
          <section className="cartao">
            <div className="grade-campos">
              <label className="campo">
                <span>Curso</span>
                <select value={cursoId} onChange={(e) => setCursoId(e.target.value)} required>
                  {cursos.map((c) => <option key={c.id} value={c.id}>{c.nome}</option>)}
                </select>
              </label>
              <label className="campo">
                <span>Semestre</span>
                <input value={semestre} onChange={(e) => setSemestre(e.target.value)} placeholder="Ex.: 2026.2" required />
              </label>
              <label className="campo">
                <span>Início do período de matrícula</span>
                <input type="date" value={periodo.dataInicio} required
                       onChange={(e) => setPeriodo({ ...periodo, dataInicio: e.target.value })} />
              </label>
              <label className="campo">
                <span>Fim do período de matrícula</span>
                <input type="date" value={periodo.dataFim} required
                       onChange={(e) => setPeriodo({ ...periodo, dataFim: e.target.value })} />
              </label>
            </div>
            {curso && <p className="nota">{curso.nome} · {curso.creditos} créditos</p>}
          </section>

          <section className="cartao">
            <h2 className="cartao-titulo">Disciplinas</h2>
            {doCurso.length === 0 ? (
              <p className="vazio">Este curso ainda não tem disciplinas cadastradas.</p>
            ) : (
              <div className="rolagem">
                <table className="tabela">
                  <thead>
                    <tr><th>Incluir</th><th>Disciplina</th><th>Tipo</th><th>Professor</th></tr>
                  </thead>
                  <tbody>
                    {doCurso.map((d) => {
                      const linha = linhas[d.id] || {}
                      return (
                        <tr key={d.id}>
                          <td>
                            <input type="checkbox" checked={!!linha.incluir} aria-label={`Incluir ${d.nome}`}
                                   onChange={(e) => alterar(d.id, 'incluir', e.target.checked)} />
                          </td>
                          <td><strong>{d.nome}</strong></td>
                          <td>
                            <select value={linha.tipo} disabled={!linha.incluir} onChange={(e) => alterar(d.id, 'tipo', e.target.value)}>
                              <option value="OBRIGATORIA">Obrigatória</option>
                              <option value="OPTATIVA">Optativa</option>
                            </select>
                          </td>
                          <td>
                            <select value={linha.professorId} disabled={!linha.incluir} onChange={(e) => alterar(d.id, 'professorId', e.target.value)}>
                              {professores.map((p) => <option key={p.id} value={p.id}>{p.usuario}</option>)}
                            </select>
                          </td>
                        </tr>
                      )
                    })}
                  </tbody>
                </table>
              </div>
            )}
          </section>

          <Alerta>{erro}</Alerta>
          <div className="acoes acoes-fim">
            <button type="button" className="botao-secundario" onClick={() => navegar('/secretaria/curriculo')}>Voltar</button>
            <button type="submit" className="botao" disabled={salvando}>{salvando ? 'Gerando…' : 'Gerar currículo'}</button>
          </div>
        </form>
      )}
    </Layout>
  )
}
