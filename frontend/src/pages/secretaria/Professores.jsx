import CadastroPage from '../../components/CadastroPage.jsx'

export default function Professores() {
  return (
    <CadastroPage
      trilha="Secretaria / Professores"
      titulo="Professores"
      subtitulo="Cadastre e edite os dados de acesso dos professores."
      novoRotulo="Novo professor"
      tituloLista="Lista de professores"
      colunaRotulo="Usuário"
      endpoint="/secretaria/professores"
      campos={[
        { nome: 'usuario', rotulo: 'Usuário', placeholder: 'Digite o usuário' },
        { nome: 'senha', rotulo: 'Nova senha', tipo: 'password', placeholder: 'Digite uma nova senha' },
      ]}
      texto={(item) => item.usuario}
    />
  )
}
