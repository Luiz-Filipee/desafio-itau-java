package com.desafioItau.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.desafioItau.dto.TransacaoRequest;
import com.desafioItau.repository.TransacaoRepository;

import jakarta.validation.Valid;

import java.time.OffsetDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/transacao")
public class TransacaoController {
    
    @Autowired
    TransacaoRepository transacaoRepository;

    @PostMapping
    public ResponseEntity<Void> createTransaction(@Valid @RequestBody TransacaoRequest request) {
        if (request.getDataHora().isAfter(OffsetDateTime.now())) {
            return ResponseEntity.unprocessableContent().build();
        }
        transacaoRepository.addTransaction(new TransacaoRequest(request.getValor(), request.getDataHora()));
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }

    @DeleteMapping
    public ResponseEntity<Void> clearTransactions() {
        transacaoRepository.clearTransactions();
        return ResponseEntity.ok().build();
    }
}
