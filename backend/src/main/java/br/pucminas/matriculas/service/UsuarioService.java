package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.UsuarioRequest;
import br.pucminas.matriculas.dto.Dtos.UsuarioResponse;
import br.pucminas.matriculas.exception.ApiException;
import br.pucminas.matriculas.model.Aluno;
import br.pucminas.matriculas.model.Perfil;
import br.pucminas.matriculas.model.Professor;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.DisciplinaOfertadaRepository;
import br.pucminas.matriculas.repository.MatriculaRepository;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

/** A secretaria mantém as informações (dados de acesso) de professores e alunos. */
@Service
public class UsuarioService {

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final DisciplinaOfertadaRepository ofertas;
    private final MatriculaRepository matriculas;

    public UsuarioService(UsuarioRepository usuarios,
                          PasswordEncoder encoder,
                          DisciplinaOfertadaRepository ofertas,
                          MatriculaRepository matriculas) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.ofertas = ofertas;
        this.matriculas = matriculas;
    }

    public List<UsuarioResponse> listar(Perfil perfil) {
        return usuarios.findByPerfilOrderByUsuarioAsc(perfil).stream().map(this::paraResposta).toList();
    }

    public UsuarioResponse criar(Perfil perfil, UsuarioRequest req) {
        String login = req.usuario().trim();
        if (req.senha() == null || req.senha().isBlank()) {
            throw ApiException.requisicaoInvalida("Informe a senha.");
        }
        if (usuarios.existsByUsuario(login)) {
            throw ApiException.conflito("O usuário '" + login + "' já existe.");
        }
        Usuario novo = switch (perfil) {
            case ALUNO -> new Aluno();
            case PROFESSOR -> new Professor();
            default -> throw ApiException.requisicaoInvalida("Perfil não suportado neste cadastro.");
        };
        novo.setUsuario(login);
        novo.setSenhaHash(encoder.encode(req.senha()));
        return paraResposta(usuarios.save(novo));
    }

    public UsuarioResponse atualizar(Perfil perfil, String id, UsuarioRequest req) {
        Usuario existente = usuarios.findById(id)
                .filter(u -> u.getPerfil() == perfil)
                .orElseThrow(() -> ApiException.naoEncontrado("Cadastro não encontrado."));

        String login = req.usuario().trim();
        if (!login.equals(existente.getUsuario()) && usuarios.existsByUsuario(login)) {
            throw ApiException.conflito("O usuário '" + login + "' já existe.");
        }
        existente.setUsuario(login);
        if (req.senha() != null && !req.senha().isBlank()) {
            existente.setSenhaHash(encoder.encode(req.senha()));
        }
        return paraResposta(usuarios.save(existente));
    }

    /** Exclui um professor ou aluno, desde que ele não esteja em uso (preserva a consistência das matrículas). */
    public void excluir(Perfil perfil, String id) {
        Usuario existente = usuarios.findById(id)
                .filter(u -> u.getPerfil() == perfil)
                .orElseThrow(() -> ApiException.naoEncontrado("Cadastro não encontrado."));

        if (perfil == Perfil.PROFESSOR && ofertas.existsByProfessorId(id)) {
            throw ApiException.conflito("O professor ministra disciplinas em um currículo e não pode ser excluído.");
        }
        if (perfil == Perfil.ALUNO && matriculas.existsByAlunoId(id)) {
            throw ApiException.conflito("O aluno possui matrículas e não pode ser excluído. Cancele as matrículas antes.");
        }
        usuarios.delete(existente);
    }

    private UsuarioResponse paraResposta(Usuario u) {
        return new UsuarioResponse(u.getId(), u.getUsuario());
    }
}
