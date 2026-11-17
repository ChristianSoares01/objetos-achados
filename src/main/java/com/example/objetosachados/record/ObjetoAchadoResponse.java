package com.example.objetosachados.record;

import com.example.objetosachados.model.Situacao;

import java.time.LocalDate;

public record ObjetoAchadoResponse(
        Long id,
        String descricao,
        String local,
        LocalDate dataEncontrado,
        Situacao situacao
) {
}