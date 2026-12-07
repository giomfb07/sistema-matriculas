package br.pucminas.matriculas.model;

import java.time.LocalDate;

/** Período em que o aluno pode se matricular e cancelar matrículas. */
public class PeriodoMatricula {

    private LocalDate dataInicio;
    private LocalDate dataFim;
    private StatusPeriodo status = StatusPeriodo.ABERTO;

    public PeriodoMatricula() {
    }

    public PeriodoMatricula(LocalDate dataInicio, LocalDate dataFim) {
        this.dataInicio = dataInicio;
        this.dataFim = dataFim;
    }

    public boolean estaAberto(LocalDate hoje) {
        return status == StatusPeriodo.ABERTO && !hoje.isBefore(dataInicio) && !hoje.isAfter(dataFim);
    }

    /** O prazo terminou, mas o período ainda não foi processado. */
    public boolean venceu(LocalDate hoje) {
        return status == StatusPeriodo.ABERTO && hoje.isAfter(dataFim);
    }

    public void encerrar() {
        this.status = StatusPeriodo.ENCERRADO;
    }

    public LocalDate getDataInicio() { return dataInicio; }
    public void setDataInicio(LocalDate dataInicio) { this.dataInicio = dataInicio; }
    public LocalDate getDataFim() { return dataFim; }
    public void setDataFim(LocalDate dataFim) { this.dataFim = dataFim; }
    public StatusPeriodo getStatus() { return status; }
}
