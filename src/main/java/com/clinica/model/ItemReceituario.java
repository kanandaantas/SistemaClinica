package com.clinica.model;

public class ItemReceituario {

    private Integer codigo;
    private Integer dosagem;
    private Integer intervaloEntreDoses;
    private String observacao;
    private Integer medicamentoCodigo;
    private Integer receituarioCodigo;

    private String medicamentoNome;

    public ItemReceituario() {}

    public Integer getCodigo() { return codigo; }
    public void setCodigo(Integer codigo) { this.codigo = codigo; }

    public Integer getDosagem() { return dosagem; }
    public void setDosagem(Integer dosagem) { this.dosagem = dosagem; }

    public Integer getIntervaloEntreDoses() { return intervaloEntreDoses; }
    public void setIntervaloEntreDoses(Integer intervaloEntreDoses) { this.intervaloEntreDoses = intervaloEntreDoses; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public Integer getMedicamentoCodigo() { return medicamentoCodigo; }
    public void setMedicamentoCodigo(Integer medicamentoCodigo) { this.medicamentoCodigo = medicamentoCodigo; }

    public Integer getReceituarioCodigo() { return receituarioCodigo; }
    public void setReceituarioCodigo(Integer receituarioCodigo) { this.receituarioCodigo = receituarioCodigo; }

    public String getMedicamentoNome() { return medicamentoNome; }
    public void setMedicamentoNome(String medicamentoNome) { this.medicamentoNome = medicamentoNome; }
}
