package com.exemplo.simulador.model;

import com.exemplo.simulador.service.BatalhaService;
import com.exemplo.simulador.service.GerenciadorEfeitos;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

public class Criatura {
    private final String nome;
    private final TipoElemental tipo;
    private final int atkBase;
    private final int defBase;
    private final int velBase;
    private final int hpMaximoBase;
    private int hpAtual;
    private final List<Habilidade> habilidades = new ArrayList<>();
    private final List<Item> inventario = new ArrayList<>();
    private final List<Equipamento> equipamentos = new ArrayList<>();
    private final List<EfeitoStatus> efeitos = new ArrayList<>();
    private boolean pularTurno;

    public Criatura(String nome, TipoElemental tipo, int hp, int atk, int def, int vel) {
        this.nome = nome;
        this.tipo = tipo;
        this.hpMaximoBase = hp;
        this.hpAtual = hp;
        this.atkBase = atk;
        this.defBase = def;
        this.velBase = vel;
    }

    public String getNome() {
        return nome;
    }

    public TipoElemental getTipo() {
        return tipo;
    }

    public int getAtk() {
        return atkBase + equipamentos.stream().mapToInt(Equipamento::getBonusAtk).sum();
    }

    public int getDef() {
        return defBase + equipamentos.stream().mapToInt(Equipamento::getBonusDef).sum();
    }

    public int getVel() {
        return velBase + equipamentos.stream().mapToInt(Equipamento::getBonusVel).sum();
    }

    public int getHpMaximo() {
        return hpMaximoBase + equipamentos.stream().mapToInt(Equipamento::getBonusHp).sum();
    }

    public int getHpAtual() {
        return hpAtual;
    }

    public boolean estaViva() {
        return hpAtual > 0;
    }

    public void adicionarHabilidade(Habilidade habilidade) {
        habilidades.add(habilidade);
    }

    public List<Habilidade> getHabilidades() {
        return Collections.unmodifiableList(habilidades);
    }

    public void adicionarItem(Item item) {
        inventario.add(item);
    }

    public List<Item> getInventario() {
        return Collections.unmodifiableList(inventario);
    }

    public void equipar(Equipamento equipamento) {
        equipamentos.add(equipamento);
    }

    public List<Equipamento> getEquipamentos() {
        return Collections.unmodifiableList(equipamentos);
    }

    public void aplicarDano(int dano) {
        hpAtual = Math.max(0, hpAtual - Math.max(0, dano));
    }

    public void curar(int cura) {
        hpAtual = Math.min(getHpMaximo(), hpAtual + Math.max(0, cura));
    }

    public void adicionarEfeito(EfeitoStatus efeito) {
        Optional<EfeitoStatus> existente = efeitos.stream()
                .filter(e -> e.getTipo() == efeito.getTipo())
                .findFirst();
        if (existente.isPresent()) {
            efeitos.remove(existente.get());
        }
        efeitos.add(efeito);
    }

    public List<EfeitoStatus> getEfeitos() {
        return Collections.unmodifiableList(efeitos);
    }

    public boolean temEfeito(StatusEffectType tipo) {
        return efeitos.stream().anyMatch(e -> e.getTipo() == tipo && !e.estaExpirado());
    }

    public void processarEfeitos(GerenciadorEfeitos gerenciador) {
        gerenciador.processarEfeitos(this);
    }

    public boolean isPularTurno() {
        return pularTurno;
    }

    public void setPularTurno(boolean pularTurno) {
        this.pularTurno = pularTurno;
    }

    public void limparEfeitosExpirados() {
        efeitos.removeIf(EfeitoStatus::estaExpirado);
    }

    public void usarItem(String nomeItem, Criatura alvo, BatalhaService batalhaService) {
        Item item = inventario.stream()
                .filter(i -> i.getNome().equalsIgnoreCase(nomeItem))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("Item não encontrado: " + nomeItem));
        item.usar(this, alvo, batalhaService);
        inventario.remove(item);
    }
}
