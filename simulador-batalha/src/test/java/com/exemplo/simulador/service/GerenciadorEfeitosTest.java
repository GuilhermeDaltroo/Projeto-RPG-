package com.exemplo.simulador.service;

import com.exemplo.simulador.model.Criatura;
import com.exemplo.simulador.model.EfeitoStatus;
import com.exemplo.simulador.model.StatusEffectType;
import com.exemplo.simulador.model.TipoElemental;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class GerenciadorEfeitosTest {
    private GerenciadorEfeitos gerenciador;
    private Criatura kraken;

    @BeforeEach
    void setup() {
        gerenciador = new GerenciadorEfeitos();
        kraken = new Criatura("Kraken", TipoElemental.AGUA, 120, 20, 15, 18);
    }

    @Test
    void deveAplicarQueimaduraEPerdaDeVidaEntreTurnos() {
        kraken.adicionarEfeito(new EfeitoStatus(StatusEffectType.QUEIMADO, 2, 6));
        gerenciador.processarEfeitos(kraken);

        Assertions.assertEquals(114, kraken.getHpAtual());
        Assertions.assertTrue(kraken.temEfeito(StatusEffectType.QUEIMADO));
    }

    @Test
    void devePularTurnoQuandoCongelado() {
        kraken.adicionarEfeito(new EfeitoStatus(StatusEffectType.CONGELADO, 1, 0));
        gerenciador.processarEfeitos(kraken);

        Assertions.assertTrue(kraken.isPularTurno());
        Assertions.assertFalse(kraken.temEfeito(StatusEffectType.CONGELADO));
    }
}
