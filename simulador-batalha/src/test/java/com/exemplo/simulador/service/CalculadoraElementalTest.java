package com.exemplo.simulador.service;

import com.exemplo.simulador.model.TipoElemental;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CalculadoraElementalTest {
    private final CalculadoraElemental calculadora = new CalculadoraElemental();

    @Test
    void deveRetornarMaiorMultiplicadorParaVantagem() {
        Assertions.assertEquals(1.5, calculadora.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.AR));
        Assertions.assertEquals(1.5, calculadora.calcularMultiplicador(TipoElemental.AGUA, TipoElemental.FOGO));
        Assertions.assertEquals(1.5, calculadora.calcularMultiplicador(TipoElemental.AR, TipoElemental.TREVAS));
    }

    @Test
    void deveRetornarMenorMultiplicadorParaDesvantagem() {
        Assertions.assertEquals(0.7, calculadora.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.AGUA));
        Assertions.assertEquals(0.7, calculadora.calcularMultiplicador(TipoElemental.TERRA, TipoElemental.FOGO));
        Assertions.assertEquals(0.7, calculadora.calcularMultiplicador(TipoElemental.AR, TipoElemental.TERRA));
    }

    @Test
    void deveRetornarMultiplicadorNeutroParaTiposIguais() {
        Assertions.assertEquals(1.0, calculadora.calcularMultiplicador(TipoElemental.LUZ, TipoElemental.LUZ));
    }
}
