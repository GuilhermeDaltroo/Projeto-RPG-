package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public interface Item {
    String getNome();
    void usar(Criatura usuario, Criatura alvo, BatalhaService batalhaService);
}
