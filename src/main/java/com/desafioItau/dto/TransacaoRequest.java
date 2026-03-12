package com.desafioItau.dto;

import java.time.OffsetDateTime;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class TransacaoRequest {
    @NotNull
    @Min(0)
    Double valor;

    @NotNull
    OffsetDateTime dataHora;
}
