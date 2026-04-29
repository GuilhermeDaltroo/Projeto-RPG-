package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public class ApoioLuminoso implements Habilidade {
    @Override
    public String getNome() {
        return "Apoio Luminoso";
    }

    @Override
    public void executar(Criatura usuario, Criatura alvo, BatalhaService batalhaService) {
        usuario.curar(20);
        usuario.adicionarEfeito(new EfeitoStatus(StatusEffectType.CURADO, 2, 10));
        System.out.println(usuario.getNome() + " usou " + getNome() + "!");
        System.out.println(usuario.getNome() + " recuperou 20 HP!");
        System.out.println(usuario.getNome() + " foi curado!");
    }
}
