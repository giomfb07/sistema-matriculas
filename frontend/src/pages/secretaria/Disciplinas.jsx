import CadastroPage from '../../components/CadastroPage.jsx'

export default function Disciplinas() {
  return (
    <CadastroPage
      trilha="Secretaria / Disciplinas"
      titulo="Disciplinas"
      subtitulo="Cadastre e edite as disciplinas usadas nos currículos semestrais."
      novoRotulo="Nova disciplina"
      tituloLista="Lista de disciplinas"
      colunaRotulo="Disciplina"
      endpoint="/secretaria/disciplinas"
      campos={[{ nome: 'nome', rotulo: 'Disciplina', placeholder: 'Nome da disciplina' }]}
      texto={(item) => item.nome}
    />
  )
}
