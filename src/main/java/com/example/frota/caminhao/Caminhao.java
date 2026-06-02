package com.example.frota.caminhao;

import com.example.frota.marca.Marca;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "caminhao")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Caminhao {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "caminhao_id")
    private Long id;

    private String modelo;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "marca_id", referencedColumnName = "marca_id")
    private Marca marca;

    private String placa;
    private double cargaMaxima;
    private int ano;

    public Caminhao(AtualizacaoCaminhao dados, Marca marca) {
        this.modelo = dados.modelo();
        this.placa = dados.placa();
        this.cargaMaxima = dados.cargaMaxima();
        this.marca = marca;
        this.ano = dados.ano();
    }

    public void atualizarInformacoes(AtualizacaoCaminhao dados, Marca marca) {
        if (dados.modelo() != null) this.modelo = dados.modelo();
        if (dados.placa() != null) this.placa = dados.placa();
        if (dados.cargaMaxima() != 0) this.cargaMaxima = dados.cargaMaxima();
        if (marca != null) this.marca = marca;
        if (dados.ano() != 0) this.ano = dados.ano();
    }
}
