package br.pucminas.matriculas.model;

import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

/** Testes das regras do enunciado que ficam no domínio (sem Spring nem banco de dados). */
class RegrasDeNegocioTest {

    private DisciplinaOfertada oferta(int inscritos) {
        DisciplinaOfertada oferta = new DisciplinaOfertada("c1", "d1", "p1", TipoDisciplina.OBRIGATORIA);
        oferta.setInscritos(inscritos);
        return oferta;
    }

    @Test
    void disciplinaComTresInscritosFicaAtiva() {
        DisciplinaOfertada oferta = oferta(3);
        oferta.aplicarRegraFimPeriodo();
        assertThat(oferta.getSituacao()).isEqualTo(SituacaoDisciplina.ATIVA);
    }

    @Test
    void disciplinaComMenosDeTresInscritosEhCancelada() {
        DisciplinaOfertada oferta = oferta(2);
        oferta.aplicarRegraFimPeriodo();
        assertThat(oferta.getSituacao()).isEqualTo(SituacaoDisciplina.CANCELADA);
    }

    @Test
    void disciplinaComSessentaInscritosEstaLotada() {
        assertThat(oferta(59).estaLotada()).isFalse();
        assertThat(oferta(60).estaLotada()).isTrue();
    }

    @Test
    void periodoSoEstaAbertoDentroDasDatas() {
        LocalDate hoje = LocalDate.of(2026, 8, 15);
        PeriodoMatricula periodo = new PeriodoMatricula(LocalDate.of(2026, 8, 10), LocalDate.of(2026, 8, 21));

        assertThat(periodo.estaAberto(hoje)).isTrue();
        assertThat(periodo.estaAberto(LocalDate.of(2026, 8, 9))).isFalse();
        assertThat(periodo.estaAberto(LocalDate.of(2026, 8, 22))).isFalse();
        assertThat(periodo.venceu(LocalDate.of(2026, 8, 22))).isTrue();
    }

    @Test
    void periodoEncerradoNaoFicaAberto() {
        LocalDate hoje = LocalDate.of(2026, 8, 15);
        PeriodoMatricula periodo = new PeriodoMatricula(LocalDate.of(2026, 8, 10), LocalDate.of(2026, 8, 21));
        periodo.encerrar();

        assertThat(periodo.estaAberto(hoje)).isFalse();
        assertThat(periodo.getStatus()).isEqualTo(StatusPeriodo.ENCERRADO);
    }

    @Test
    void limitesDoEnunciado() {
        assertThat(RegrasMatricula.MAX_OBRIGATORIAS).isEqualTo(4);
        assertThat(RegrasMatricula.MAX_OPTATIVAS).isEqualTo(2);
        assertThat(RegrasMatricula.MAX_ALUNOS).isEqualTo(60);
        assertThat(RegrasMatricula.MIN_ALUNOS).isEqualTo(3);
    }
}
