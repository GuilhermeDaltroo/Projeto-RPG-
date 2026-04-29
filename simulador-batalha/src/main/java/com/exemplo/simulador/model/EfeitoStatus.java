package com.exemplo.simulador.model;

public class EfeitoStatus {
    private final StatusEffectType tipo;
    private int duracao;
    private final int valor;

    public EfeitoStatus(StatusEffectType tipo, int duracao, int valor) {
        this.tipo = tipo;
        this.duracao = duracao;
        this.valor = valor;
    }

    public StatusEffectType getTipo() {
        return tipo;
    }

    public int getDuracao() {
        return duracao;
    }

    public int getValor() {
        return valor;
    }

    public void tick() {
        if (duracao > 0) {
            duracao--;
        }
    }

    public boolean estaExpirado() {
        return duracao <= 0;
    }
}
