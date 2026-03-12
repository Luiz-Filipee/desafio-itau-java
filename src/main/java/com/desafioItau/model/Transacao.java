package com.desafioItau.model;

import java.time.OffsetDateTime;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class Transacao {
    Double valor;
    OffsetDateTime dataHora;
}
