package com.example.objetosachados.record;

import com.example.objetosachados.model.Situacao;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;

import java.time.LocalDate;

public record ObjetoAchadoRequest(

        @NotBlank(message = "A descrição do objeto é obrigatória")
        String descricao,

        @NotBlank(message = "O local onde foi encontrado é obrigatório")
        String local,

        @NotNull(message = "A data em que foi encontrado é obrigatória")
        @PastOrPresent(message = "A data não pode ser futura")
        LocalDate dataEncontrado,

        @NotNull(message = "A situação é obrigatória (AGUARDANDO_RETIRADA ou DEVOLVIDO)")
        Situacao situacao
) {
}