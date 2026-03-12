package com.desafioItau.repository;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.desafioItau.dto.TransacaoRequest;

@Repository
public class TransacaoRepository {
    
    private final List<TransacaoRequest> transacoes = new ArrayList<>();

    public void addTransaction(TransacaoRequest transacaoRequest) {
        transacoes.add(transacaoRequest);
    }

    public void clearTransactions() {
        transacoes.removeAll(transacoes);
    }
}
