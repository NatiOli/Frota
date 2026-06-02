package com.example.frota.caixa;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "caixa")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor
@EqualsAndHashCode(of = "id")
public class Caixa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "caixa_id")
    private Long id;
    private int altura;
    private int largura;
    private int comprimento;
    private String material;
}
