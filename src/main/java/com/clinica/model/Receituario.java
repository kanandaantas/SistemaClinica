package com.clinica.model;

import java.util.ArrayList;
import java.util.List;

public class Receituario {

    private Integer codigo;
    private String observacao;
    private Integer prontuarioCodigo;

    private List<ItemReceituario> itens = new ArrayList<>();

    public Receituario() {}

    public Integer getCodigo() { return codigo; }
    public void setCodigo(Integer codigo) { this.codigo = codigo; }

    public String getObservacao() { return observacao; }
    public void setObservacao(String observacao) { this.observacao = observacao; }

    public Integer getProntuarioCodigo() { return prontuarioCodigo; }
    public void setProntuarioCodigo(Integer prontuarioCodigo) { this.prontuarioCodigo = prontuarioCodigo; }

    public List<ItemReceituario> getItens() { return itens; }
    public void setItens(List<ItemReceituario> itens) { this.itens = itens; }
}
