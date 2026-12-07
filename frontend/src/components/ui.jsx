// Pequenos componentes e funções de apresentação compartilhados pelas telas.

const MESES = ['janeiro', 'fevereiro', 'março', 'abril', 'maio', 'junho', 'julho', 'agosto', 'setembro', 'outubro', 'novembro', 'dezembro']

function partes(iso) {
  const [ano, mes, dia] = iso.split('-').map(Number)
  return { ano, mes, dia }
}

export function formatarPeriodo(inicio, fim) {
  const a = partes(inicio)
  const b = partes(fim)
  if (a.ano === b.ano && a.mes === b.mes) {
    return `${a.dia} a ${b.dia} de ${MESES[b.mes - 1]} de ${b.ano}`
  }
  return `${a.dia} de ${MESES[a.mes - 1]} de ${a.ano} a ${b.dia} de ${MESES[b.mes - 1]} de ${b.ano}`
}

export const ROTULO_TIPO = { OBRIGATORIA: 'Obrigatória', OPTATIVA: 'Optativa' }

export function Selo({ tom = 'neutro', children }) {
  return <span className={`selo selo-${tom}`}>{children}</span>
}

export function SeloPeriodo({ periodo }) {
  if (periodo.aberto) return <Selo tom="ok">Aberto</Selo>
  if (periodo.status === 'ENCERRADO') return <Selo>Encerrado</Selo>
  return <Selo tom="aviso">Ainda não iniciado</Selo>
}

export function SeloSituacao({ situacao }) {
  if (situacao === 'ATIVA') return <Selo tom="ok">Ativa</Selo>
  if (situacao === 'CANCELADA') return <Selo tom="erro">Cancelada</Selo>
  return <Selo>Em matrícula</Selo>
}

export function Alerta({ tom = 'erro', titulo, children }) {
  if (!children && !titulo) return null
  return (
    <div className={`alerta alerta-${tom}`} role={tom === 'erro' ? 'alert' : 'status'}>
      {titulo && <strong>{titulo}</strong>}
      {children && <span>{children}</span>}
    </div>
  )
}

export function Carregando() {
  return <p className="vazio">Carregando…</p>
}
