package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public class OndaCongelante implements Habilidade {
    @Override
    public String getNome() {
        return "Onda Congelante";
    }

    @Override
    public void executar(Criatura usuario, Criatura alvo, BatalhaService batalhaService) {
        int danoBase = batalhaService.calcularDano(usuario, alvo);
        int danoTotal = danoBase + 6;
        alvo.aplicarDano(danoTotal);
        alvo.adicionarEfeito(new EfeitoStatus(StatusEffectType.CONGELADO, 1, 0));
        System.out.println(usuario.getNome() + " usou " + getNome() + "!");
        System.out.println(alvo.getNome() + " recebeu " + danoTotal + " de dano!");
        System.out.println(alvo.getNome() + " foi congelado!");
    }
}
