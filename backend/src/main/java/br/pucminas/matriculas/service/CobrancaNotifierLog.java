package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

/** Stub: registra a notificação em log. Substitua por uma chamada real ao sistema de cobranças. */
@Component
public class CobrancaNotifierLog implements CobrancaNotifier {

    private static final Logger log = LoggerFactory.getLogger(CobrancaNotifierLog.class);

    @Override
    public void notificarInscricao(Aluno aluno, String semestre) {
        log.info("[COBRANÇA] Sistema de cobranças notificado: aluno '{}' inscrito no semestre {}.",
                aluno.getUsuario(), semestre);
    }
}
