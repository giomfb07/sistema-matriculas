package br.pucminas.matriculas.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.crypto.password.PasswordEncoder;

/** Todo usuário do sistema tem usuário e senha, usados na validação do login. */
@Document(collection = "usuarios")
public abstract class Usuario {

    @Id
    private String id;

    @Indexed(unique = true)
    private String usuario;

    private String senhaHash;

    private Perfil perfil;

    protected Usuario(Perfil perfil) {
        this.perfil = perfil;
    }

    public boolean autenticar(String senhaInformada, PasswordEncoder encoder) {
        return senhaInformada != null && senhaHash != null && encoder.matches(senhaInformada, senhaHash);
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getUsuario() { return usuario; }
    public void setUsuario(String usuario) { this.usuario = usuario; }
    public String getSenhaHash() { return senhaHash; }
    public void setSenhaHash(String senhaHash) { this.senhaHash = senhaHash; }
    public Perfil getPerfil() { return perfil; }
}
