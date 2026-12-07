package br.pucminas.matriculas.service;

import br.pucminas.matriculas.model.Aluno;

/**
 * Ponto de integração com o sistema de cobranças (externo ao sistema de matrículas).
 * O enunciado só exige que ele seja notificado após a inscrição do aluno no semestre.
 */
public interface CobrancaNotifier {

    void notificarInscricao(Aluno aluno, String semestre);
}
