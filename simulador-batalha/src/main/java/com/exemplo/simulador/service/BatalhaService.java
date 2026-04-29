package com.exemplo.simulador.service;

import com.exemplo.simulador.model.Criatura;
import com.exemplo.simulador.model.Habilidade;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class BatalhaService {
    private final CalculadoraElemental calculadoraElemental;
    private final GerenciadorEfeitos gerenciadorEfeitos;

    public BatalhaService(CalculadoraElemental calculadoraElemental, GerenciadorEfeitos gerenciadorEfeitos) {
        this.calculadoraElemental = calculadoraElemental;
        this.gerenciadorEfeitos = gerenciadorEfeitos;
    }

    public int calcularDano(Criatura atacante, Criatura defensor) {
        double multiplicador = calculadoraElemental.calcularMultiplicador(atacante.getTipo(), defensor.getTipo());
        int danoBase = Math.max(0, atacante.getAtk() - defensor.getDef());
        return (int) Math.max(1, Math.round(danoBase * multiplicador));
    }

    public Optional<Criatura> disputar(Criatura criatura1, Habilidade acao1, Criatura criatura2, Habilidade acao2, int maxRounds) {
        Criatura primeiro = ordenarPorVelocidade(criatura1, criatura2).get(0);
        Criatura segundo = ordenarPorVelocidade(criatura1, criatura2).get(1);
        Habilidade acaoPrimeiro = primeiro == criatura1 ? acao1 : acao2;
        Habilidade acaoSegundo = segundo == criatura1 ? acao1 : acao2;

        for (int rodada = 1; rodada <= maxRounds; rodada++) {
            executarAcao(primeiro, acaoPrimeiro, segundo);
            if (!segundo.estaViva()) {
                return Optional.of(primeiro);
            }
            executarAcao(segundo, acaoSegundo, primeiro);
            if (!primeiro.estaViva()) {
                return Optional.of(segundo);
            }
            gerenciadorEfeitos.processarEfeitos(primeiro);
            gerenciadorEfeitos.processarEfeitos(segundo);
            primeiro.setPularTurno(false);
            segundo.setPularTurno(false);
        }
        return Optional.empty();
    }

    private List<Criatura> ordenarPorVelocidade(Criatura c1, Criatura c2) {
        List<Criatura> ordem = java.util.Arrays.asList(c1, c2);
        ordem.sort(Comparator.comparingInt(Criatura::getVel).reversed());
        return ordem;
    }

    private void executarAcao(Criatura atacante, Habilidade habilidade, Criatura alvo) {
        gerenciadorEfeitos.processarEfeitos(atacante);
        if (!atacante.estaViva() || atacante.isPularTurno()) {
            return;
        }
        habilidade.executar(atacante, alvo, this);
    }
}
