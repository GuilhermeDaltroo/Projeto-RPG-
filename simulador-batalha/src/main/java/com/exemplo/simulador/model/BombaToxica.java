package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public class BombaToxica implements Item {
    @Override
    public String getNome() {
        return "Bomba Tóxica";
    }

    @Override
    public void usar(Criatura usuario, Criatura alvo, BatalhaService batalhaService) {
        int dano = 15;
        alvo.aplicarDano(dano);
        alvo.adicionarEfeito(new EfeitoStatus(StatusEffectType.ENVENENADO, 3, 7));
    }
}
