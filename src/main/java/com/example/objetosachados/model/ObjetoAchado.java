package com.example.objetosachados.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Entity
@Table(name = "objetos_achados")
@Getter
@Setter
@NoArgsConstructor
public class ObjetoAchado {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String descricao;

    @Column(nullable = false)
    private String local;

    @Column(nullable = false)
    private LocalDate dataEncontrado;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Situacao situacao;
}