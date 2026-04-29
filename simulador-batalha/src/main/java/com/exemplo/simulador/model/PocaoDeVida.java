package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public class PocaoDeVida implements Item {
    @Override
    public String getNome() {
        return "Poção de Vida";
    }

    @Override
    public void usar(Criatura usuario, Criatura alvo, BatalhaService batalhaService) {
        usuario.curar(30);
        System.out.println(usuario.getNome() + " usou " + getNome() + "!");
        System.out.println(usuario.getNome() + " recuperou 30 HP!");
    }
}
