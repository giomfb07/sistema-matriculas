package br.pucminas.matriculas.service;

import br.pucminas.matriculas.dto.Dtos.LoginRequest;
import br.pucminas.matriculas.dto.Dtos.LoginResponse;
import br.pucminas.matriculas.exception.ApiException;
import br.pucminas.matriculas.model.Usuario;
import br.pucminas.matriculas.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.Instant;

/** Valida usuário e senha de qualquer perfil (aluno, professor, secretaria) e emite o token de acesso. */
@Service
public class AuthService {

    private final UsuarioRepository usuarios;
    private final PasswordEncoder encoder;
    private final JwtEncoder jwtEncoder;
    private final long expiracaoHoras;

    public AuthService(UsuarioRepository usuarios,
                       PasswordEncoder encoder,
                       JwtEncoder jwtEncoder,
                       @Value("${app.jwt.expiracao-horas}") long expiracaoHoras) {
        this.usuarios = usuarios;
        this.encoder = encoder;
        this.jwtEncoder = jwtEncoder;
        this.expiracaoHoras = expiracaoHoras;
    }

    public LoginResponse login(LoginRequest req) {
        Usuario usuario = usuarios.findByUsuario(req.usuario().trim()).orElse(null);
        if (usuario == null || !usuario.autenticar(req.senha(), encoder)) {
            throw ApiException.naoAutorizado("Usuário ou senha inválidos.");
        }

        Instant agora = Instant.now();
        JwtClaimsSet claims = JwtClaimsSet.builder()
                .subject(usuario.getId())
                .issuedAt(agora)
                .expiresAt(agora.plus(Duration.ofHours(expiracaoHoras)))
                .claim("usuario", usuario.getUsuario())
                .claim("perfil", usuario.getPerfil().name())
                .build();
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = jwtEncoder.encode(JwtEncoderParameters.from(header, claims)).getTokenValue();

        return new LoginResponse(token, usuario.getUsuario(), usuario.getPerfil().name());
    }
}
