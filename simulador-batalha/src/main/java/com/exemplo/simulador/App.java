package com.exemplo.simulador;

import com.exemplo.simulador.model.ApoioLuminoso;
import com.exemplo.simulador.model.BombaToxica;
import com.exemplo.simulador.model.Criatura;
import com.exemplo.simulador.model.Item;
import com.exemplo.simulador.model.OndaCongelante;
import com.exemplo.simulador.model.PocaoDeVida;
import com.exemplo.simulador.model.TipoElemental;
import com.exemplo.simulador.service.BatalhaService;
import com.exemplo.simulador.service.CalculadoraElemental;
import com.exemplo.simulador.service.GerenciadorEfeitos;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Random;
import java.util.Scanner;

public class App {
    private final Scanner scanner = new Scanner(System.in);
    private final GerenciadorEfeitos gerenciadorEfeitos = new GerenciadorEfeitos();
    private final BatalhaService batalhaService = new BatalhaService(new CalculadoraElemental(), gerenciadorEfeitos);
    private final Random random = new Random();

    public static void main(String[] args) {
        new App().run();
    }

    public void run() {
        printTitulo();
        int modo = selecionarModo();
        Criatura jogador1 = selecionarCriatura("Escolha sua criatura:");
        Criatura jogador2;

        if (modo == 1) { // PvE
            jogador2 = selecionarCriaturaInimigo(jogador1);
            System.out.println("Modo: Jogador vs IA\n");
        } else { // PvP
            System.out.println("Modo: Jogador vs Jogador\n");
            jogador2 = selecionarCriatura("Escolha a criatura do Jogador 2:");
        }

        System.out.println("Batalha iniciada entre " + jogador1.getNome() + " e " + jogador2.getNome() + "!\n");

        boolean turnoJogador1 = true;
        while (jogador1.estaViva() && jogador2.estaViva()) {
            Criatura atacante = turnoJogador1 ? jogador1 : jogador2;
            Criatura defensor = turnoJogador1 ? jogador2 : jogador1;
            boolean humano = modo == 2 || turnoJogador1; // PvP: ambos humanos; PvE: apenas jogador1 humano

            executarTurno(atacante, defensor, humano);
            mostrarStatusDetalhado(jogador1, jogador2);
            turnoJogador1 = !turnoJogador1;
        }

        System.out.println();
        if (jogador1.estaViva()) {
            System.out.println("Parabéns! " + jogador1.getNome() + " venceu a batalha!");
        } else {
            System.out.println("Parabéns! " + jogador2.getNome() + " venceu a batalha!");
        }
    }

    private void printTitulo() {
        System.out.println("==============================");
        System.out.println(" Simulador de Batalha Mística ");
        System.out.println("==============================\n");
    }

    private int selecionarModo() {
        System.out.println("Escolha o modo de jogo:");
        System.out.println("1. Jogador vs IA (automática)");
        System.out.println("2. Jogador vs Jogador (PvP)");
        System.out.print("Opção: ");
        return lerInteiro(1, 2);
    }

    private Criatura selecionarCriatura(String prompt) {
        List<String> opcoes = Arrays.asList("Salamandra", "Golem", "Kraken", "Fênix");
        System.out.println(prompt);
        for (int i = 0; i < opcoes.size(); i++) {
            System.out.println((i + 1) + ". " + opcoes.get(i));
        }
        System.out.print("Digite o número da criatura: ");
        int escolha = lerInteiro(1, opcoes.size());
        return criarCriatura(opcoes.get(escolha - 1));
    }

    private Criatura selecionarCriaturaInimigo(Criatura jogador) {
        List<String> opcoes = new ArrayList<>(Arrays.asList("Salamandra", "Golem", "Kraken", "Fênix"));
        opcoes.remove(jogador.getNome());
        String escolha = opcoes.get(random.nextInt(opcoes.size()));
        System.out.println("Inimigo selecionado: " + escolha + "\n");
        return criarCriatura(escolha);
    }

    private Criatura criarCriatura(String nome) {
        Criatura criatura;
        switch (nome) {
            case "Salamandra":
                criatura = new Criatura("Salamandra", TipoElemental.FOGO, 95, 28, 10, 24);
                criatura.adicionarHabilidade(new com.exemplo.simulador.model.ChamaSolar());
                criatura.adicionarHabilidade(new OndaCongelante());
                criatura.adicionarItem(new PocaoDeVida());
                criatura.adicionarItem(new BombaToxica());
                break;
            case "Golem":
                criatura = new Criatura("Golem", TipoElemental.TERRA, 130, 22, 20, 16);
                criatura.adicionarHabilidade(new OndaCongelante());
                criatura.adicionarHabilidade(new ApoioLuminoso());
                criatura.adicionarItem(new PocaoDeVida());
                criatura.adicionarItem(new com.exemplo.simulador.model.EscudoSagrado());
                break;
            case "Kraken":
                criatura = new Criatura("Kraken", TipoElemental.AGUA, 120, 25, 18, 18);
                criatura.adicionarHabilidade(new OndaCongelante());
                criatura.adicionarHabilidade(new com.exemplo.simulador.model.ChamaSolar());
                criatura.adicionarItem(new PocaoDeVida());
                criatura.adicionarItem(new BombaToxica());
                break;
            case "Fênix":
                criatura = new Criatura("Fênix", TipoElemental.LUZ, 105, 26, 14, 22);
                criatura.adicionarHabilidade(new com.exemplo.simulador.model.ChamaSolar());
                criatura.adicionarHabilidade(new ApoioLuminoso());
                criatura.adicionarItem(new PocaoDeVida());
                criatura.adicionarItem(new com.exemplo.simulador.model.EscudoSagrado());
                break;
            default:
                throw new IllegalArgumentException("Criatura desconhecida: " + nome);
        }
        return criatura;
    }

    private void executarTurno(Criatura atacante, Criatura defensor, boolean jogadorHumano) {
        gerenciadorEfeitos.processarEfeitos(atacante);
        if (!atacante.estaViva()) {
            return;
        }
        if (atacante.isPularTurno()) {
            System.out.println(atacante.getNome() + " está congelado e perde o turno!\n");
            atacante.setPularTurno(false);
            return;
        }

        if (jogadorHumano) {
            executarAcaoDoJogador(atacante, defensor);
        } else {
            executarAcaoDoInimigo(atacante, defensor);
        }
    }

    private void executarAcaoDoJogador(Criatura atacante, Criatura defensor) {
        System.out.println("É a vez de " + atacante.getNome() + ". Escolha uma ação:");
        System.out.println("1. Usar habilidade");
        System.out.println("2. Usar item");
        System.out.print("Opção: ");
        int opcao = lerInteiro(1, 2);

        if (opcao == 1) {
            executarHabilidade(atacante, defensor);
        } else {
            executarItem(atacante, defensor);
        }
    }

    private void executarAcaoDoInimigo(Criatura atacante, Criatura defensor) {
        if (atacante.getHpAtual() < atacante.getHpMaximo() / 2 && !atacante.getInventario().isEmpty()) {
            System.out.println(atacante.getNome() + " decide usar um item para se recuperar.");
            Item item = atacante.getInventario().get(0);
            item.usar(atacante, atacante, batalhaService);
            System.out.println();
            return;
        }

        System.out.println(atacante.getNome() + " usa uma habilidade contra " + defensor.getNome() + ".");
        executarHabilidade(atacante, defensor);
    }

    private void executarHabilidade(Criatura atacante, Criatura defensor) {
        List<com.exemplo.simulador.model.Habilidade> habilidades = atacante.getHabilidades();
        for (int i = 0; i < habilidades.size(); i++) {
            System.out.println((i + 1) + ". " + habilidades.get(i).getNome());
        }
        System.out.print("Escolha a habilidade: ");
        int escolha = lerInteiro(1, habilidades.size());
        com.exemplo.simulador.model.Habilidade habilidade = habilidades.get(escolha - 1);
        habilidade.executar(atacante, defensor, batalhaService);
        System.out.println();
    }

    private void executarItem(Criatura atacante, Criatura defensor) {
        List<Item> inventario = atacante.getInventario();
        if (inventario.isEmpty()) {
            System.out.println("Nenhum item disponível. Usando habilidade automaticamente.\n");
            executarHabilidade(atacante, defensor);
            return;
        }

        for (int i = 0; i < inventario.size(); i++) {
            System.out.println((i + 1) + ". " + inventario.get(i).getNome());
        }
        System.out.print("Escolha o item: ");
        int escolha = lerInteiro(1, inventario.size());
        Item item = inventario.get(escolha - 1);
        atacante.usarItem(item.getNome(), atacante, batalhaService);
        System.out.println();
    }

    private int lerInteiro(int min, int max) {
        while (true) {
            try {
                int valor = Integer.parseInt(scanner.nextLine().trim());
                if (valor >= min && valor <= max) {
                    return valor;
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.print("Entrada inválida. Digite um número entre " + min + " e " + max + ": ");
        }
    }

    private void mostrarStatusDetalhado(Criatura jogador1, Criatura jogador2) {
        System.out.println("--- Status da batalha ---");
        mostrarStatusCriatura(jogador1);
        mostrarStatusCriatura(jogador2);
        System.out.println();
    }

    private void mostrarStatusCriatura(Criatura criatura) {
        System.out.println(criatura.getNome() + ": " + criatura.getHpAtual() + "/" + criatura.getHpMaximo() + " HP");
        if (!criatura.getEfeitos().isEmpty()) {
            System.out.print("  Efeitos: ");
            criatura.getEfeitos().forEach(efeito ->
                System.out.print(efeito.getTipo() + " (" + efeito.getDuracao() + " turnos) "));
            System.out.println();
        }
    }
}
