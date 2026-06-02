package com.example.frota.manutencao;

public enum TipoManutencao {
    PREVENTIVA("Preventiva"),
    CORRETIVA("Corretiva"),
    PREDITIVA("Preditiva"),
    REVISAO("Revisão"),
    EMERGENCIAL("Emergencial");

    private final String descricao;

    TipoManutencao(String descricao) { this.descricao = descricao; }

    public String getDescricao() { return descricao; }
}
