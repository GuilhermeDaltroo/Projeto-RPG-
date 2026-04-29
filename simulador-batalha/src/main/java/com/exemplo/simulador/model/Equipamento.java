package com.exemplo.simulador.model;

public class Equipamento {
    private final String nome;
    private final int bonusAtk;
    private final int bonusDef;
    private final int bonusVel;
    private final int bonusHp;

    public Equipamento(String nome, int bonusAtk, int bonusDef, int bonusVel, int bonusHp) {
        this.nome = nome;
        this.bonusAtk = bonusAtk;
        this.bonusDef = bonusDef;
        this.bonusVel = bonusVel;
        this.bonusHp = bonusHp;
    }

    public String getNome() {
        return nome;
    }

    public int getBonusAtk() {
        return bonusAtk;
    }

    public int getBonusDef() {
        return bonusDef;
    }

    public int getBonusVel() {
        return bonusVel;
    }

    public int getBonusHp() {
        return bonusHp;
    }
}
