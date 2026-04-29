package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;
import com.exemplo.simulador.service.CalculadoraElemental;
import com.exemplo.simulador.service.GerenciadorEfeitos;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class CriaturaTest {
    private Criatura fenix;
    private GerenciadorEfeitos gerenciadorEfeitos;
    private BatalhaService batalhaService;

    @BeforeEach
    void setup() {
        fenix = new Criatura("Fênix", TipoElemental.FOGO, 100, 25, 10, 20);
        gerenciadorEfeitos = new GerenciadorEfeitos();
        batalhaService = new BatalhaService(new CalculadoraElemental(), gerenciadorEfeitos);
    }

    @Test
    void deveAplicarEquipamentoNosAtributos() {
        Equipamento bracelete = new Equipamento("Bracelete Antigo", 5, 3, 2, 10);
        fenix.equipar(bracelete);

        Assertions.assertEquals(30, fenix.getAtk());
        Assertions.assertEquals(13, fenix.getDef());
        Assertions.assertEquals(22, fenix.getVel());
        Assertions.assertEquals(110, fenix.getHpMaximo());
    }

    @Test
    void deveAdicionarEFiltarEfeitoDeStatus() {
        fenix.adicionarEfeito(new EfeitoStatus(StatusEffectType.QUEIMADO, 2, 5));
        Assertions.assertTrue(fenix.temEfeito(StatusEffectType.QUEIMADO));

        gerenciadorEfeitos.processarEfeitos(fenix);
        Assertions.assertEquals(95, fenix.getHpAtual());
    }

    @Test
    void deveUsarItemDoInventarioECurar() {
        fenix.aplicarDano(50);
        fenix.adicionarItem(new PocaoDeVida());

        fenix.usarItem("Poção de Vida", fenix, batalhaService);
        Assertions.assertEquals(80, fenix.getHpAtual());
    }
}
