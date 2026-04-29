package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public interface Habilidade {
    String getNome();
    void executar(Criatura usuario, Criatura alvo, BatalhaService batalhaService);
}
