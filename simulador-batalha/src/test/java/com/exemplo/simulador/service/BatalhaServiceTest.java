package com.exemplo.simulador.service;

import com.exemplo.simulador.model.ApoioLuminoso;
import com.exemplo.simulador.model.Criatura;
import com.exemplo.simulador.model.ChamaSolar;
import com.exemplo.simulador.model.Habilidade;
import com.exemplo.simulador.model.OndaCongelante;
import com.exemplo.simulador.model.TipoElemental;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

@ExtendWith(MockitoExtension.class)
public class BatalhaServiceTest {

    @Mock
    private CalculadoraElemental calculadoraElemental;

    @Mock
    private GerenciadorEfeitos gerenciadorEfeitos;

    @InjectMocks
    private BatalhaService batalhaService;

    private Criatura dragao;
    private Criatura titã;

    @BeforeEach
    void setup() {
        dragao = new Criatura("Dragão", TipoElemental.FOGO, 100, 30, 12, 22);
        titã = new Criatura("Titã", TipoElemental.TERRA, 120, 25, 18, 18);
    }

    @Test
    void deveUsarHabilidadeEOponentePerderVida() {
        Mockito.when(calculadoraElemental.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.TERRA)).thenReturn(1.5);
        Habilidade chamaSolar = new ChamaSolar();

        batalhaService.disputar(dragao, chamaSolar, titã, new ApoioLuminoso(), 1);

        Assertions.assertTrue(titã.getHpAtual() < titã.getHpMaximo());
        Mockito.verify(calculadoraElemental, Mockito.atLeastOnce())
                .calcularMultiplicador(TipoElemental.FOGO, TipoElemental.TERRA);
        Mockito.verify(gerenciadorEfeitos, Mockito.atLeastOnce()).processarEfeitos(dragao);
    }

    @Test
    void deveRetornarVencedorQuandoOponenteMorrer() {
        Mockito.when(calculadoraElemental.calcularMultiplicador(TipoElemental.FOGO, TipoElemental.TERRA)).thenReturn(2.0);
        Habilidade bomba = new ChamaSolar();

        Optional<Criatura> vencedor = batalhaService.disputar(dragao, bomba, titã, new OndaCongelante(), 5);

        Assertions.assertTrue(vencedor.isPresent());
    }
}
