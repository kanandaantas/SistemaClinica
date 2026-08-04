package com.clinica.model;

import java.time.LocalDateTime;

public class Consulta {

    private Integer codigo;
    private LocalDateTime dataHora;
    private LocalDateTime dataHoraVolta;
    private String observacao;
    private String medicoCrm;
    private String pacienteCpf;

    private String medicoNome;
    private String pacienteNome;
    private boolean realizada;

    public Consulta() {}

    public Integer getCodigo() { return codigo; }
    public void setCodigo(Integer codigo) { this.codigo = codigo; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }

    public LocalDateTime getDataHoraVolta() { return dataHoraVolta; }
    public void setDataHoraVolta(LocalDateTime dataHoraVolta) { this.dataHoraVolta = dataHoraVolta; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public String getMedicoCrm() { return medicoCrm; }
    public void setMedicoCrm(String medicoCrm) { this.medicoCrm = medicoCrm; }

    public String getPacienteCpf() { return pacienteCpf; }
    public void setPacienteCpf(String pacienteCpf) { this.pacienteCpf = pacienteCpf; }

    public String getMedicoNome() { return medicoNome; }
    public void setMedicoNome(String medicoNome) { this.medicoNome = medicoNome; }

    public String getPacienteNome() { return pacienteNome; }
    public void setPacienteNome(String pacienteNome) { this.pacienteNome = pacienteNome; }

    public boolean isRealizada() { return realizada; }
    public void setRealizada(boolean realizada) { this.realizada = realizada; }
}
