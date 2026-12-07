package br.pucminas.matriculas.repository;

import br.pucminas.matriculas.model.Perfil;
import br.pucminas.matriculas.model.Usuario;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends MongoRepository<Usuario, String> {

    Optional<Usuario> findByUsuario(String usuario);

    boolean existsByUsuario(String usuario);

    List<Usuario> findByPerfilOrderByUsuarioAsc(Perfil perfil);
}
