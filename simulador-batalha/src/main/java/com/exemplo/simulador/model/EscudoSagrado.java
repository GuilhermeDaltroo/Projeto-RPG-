package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;

public class EscudoSagrado implements Item {
    @Override
    public String getNome() {
        return "Escudo Sagrado";
    }

    @Override
    public void usar(Criatura usuario, Criatura alvo, BatalhaService batalhaService) {
        usuario.equipar(new Equipamento("Escudo Sagrado", 0, 6, 0, 10));
    }
}
