import CadastroPage from '../../components/CadastroPage.jsx'

export default function Alunos() {
  return (
    <CadastroPage
      trilha="Secretaria / Alunos"
      titulo="Alunos"
      subtitulo="Cadastre e edite os dados de acesso dos alunos."
      novoRotulo="Novo aluno"
      tituloLista="Lista de alunos"
      colunaRotulo="Usuário"
      endpoint="/secretaria/alunos"
      campos={[
        { nome: 'usuario', rotulo: 'Usuário', placeholder: 'Digite o usuário' },
        { nome: 'senha', rotulo: 'Nova senha', tipo: 'password', placeholder: 'Digite uma nova senha' },
      ]}
      texto={(item) => item.usuario}
    />
  )
}
