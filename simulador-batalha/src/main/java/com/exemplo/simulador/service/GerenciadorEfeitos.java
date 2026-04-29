package com.exemplo.simulador.service;

import com.exemplo.simulador.model.Criatura;
import com.exemplo.simulador.model.EfeitoStatus;
import com.exemplo.simulador.model.StatusEffectType;

public class GerenciadorEfeitos {

    public void processarEfeitos(Criatura criatura) {
        criatura.setPularTurno(false);
        criatura.getEfeitos().forEach(efeito -> aplicarEfeito(criatura, efeito));
        criatura.getEfeitos().forEach(EfeitoStatus::tick);
        criatura.limparEfeitosExpirados();
    }

    private void aplicarEfeito(Criatura criatura, EfeitoStatus efeito) {
        if (efeito.estaExpirado()) {
            return;
        }

        switch (efeito.getTipo()) {
            case QUEIMADO:
                criatura.aplicarDano(efeito.getValor());
                System.out.println(criatura.getNome() + " está queimado e perdeu " + efeito.getValor() + " HP!");
                break;
            case ENVENENADO:
                criatura.aplicarDano(efeito.getValor());
                System.out.println(criatura.getNome() + " está envenenado e perdeu " + efeito.getValor() + " HP!");
                break;
            case CONGELADO:
                criatura.setPularTurno(true);
                System.out.println(criatura.getNome() + " está congelado e pulou o turno!");
                break;
            case CURADO:
                criatura.curar(efeito.getValor());
                System.out.println(criatura.getNome() + " está sendo curado e recuperou " + efeito.getValor() + " HP!");
                break;
            default:
                break;
        }
    }
}
