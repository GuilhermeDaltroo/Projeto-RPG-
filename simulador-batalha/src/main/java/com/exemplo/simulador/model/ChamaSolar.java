package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public class ChamaSolar implements Habilidade {
    @Override
    public String getNome() {
        return "Chama Solar";
    }

    @Override
    public void executar(Criatura usuario, Criatura alvo, BatalhaService batalhaService) {
        int danoBase = batalhaService.calcularDano(usuario, alvo);
        int danoTotal = danoBase + 8;
        alvo.aplicarDano(danoTotal);
        alvo.adicionarEfeito(new EfeitoStatus(StatusEffectType.QUEIMADO, 3, 5));
        System.out.println(usuario.getNome() + " usou " + getNome() + "!");
        System.out.println(alvo.getNome() + " recebeu " + danoTotal + " de dano!");
        System.out.println(alvo.getNome() + " foi queimado!");
    }
}
