# Simulador de Batalha de Criaturas Místicas

Um simulador de batalha por turnos inspirado em Pokemon, onde criaturas místicas com tipos elementais, habilidades especiais e efeitos de status batalham entre si.

## Funcionalidades

- **Modos de Jogo**: PvE (Jogador vs IA) e PvP (Jogador vs Jogador)
- **4 Criaturas Únicas**: Salamandra (Fogo), Golem (Terra), Kraken (Água), Fênix (Ar)
- **Sistema Elemental**: Vantagens e desvantagens entre tipos
- **Habilidades Especiais**: Cada criatura tem habilidades únicas com efeitos de status
- **Efeitos de Status**: Queimadura, Congelamento, Envenenamento, Paralisia, Cura
- **Itens**: Poções de vida para recuperação durante batalha
- **Mensagens Detalhadas**: Narrativa estilo Pokemon ("Criatura X usou Habilidade Y!")

## Como Executar

### Opção 1: Executável (.exe) - MAIS FÁCIL!
1. Vá para a pasta `target/`
2. Execute `simulador-batalha.exe`
3. Certifique-se de ter Java 8+ instalado no sistema

### Opção 2: JAR Executável
```bash
java -jar target/simulador-batalha-1.0.0-jar-with-dependencies.jar
```

### Opção 3: Compilar e Executar
```bash
mvn clean compile
java -cp target/classes com.exemplo.simulador.App
```

## Como Jogar

1. **Escolha o Modo**: PvE ou PvP
2. **Selecione sua Criatura**: Escolha entre as 4 opções disponíveis
3. **Batalha por Turnos**:
   - **Ações Disponíveis**: Usar habilidade ou usar item
   - **Habilidades**: Causam dano e aplicam efeitos de status
   - **Itens**: Recuperam HP (usados automaticamente pela IA quando HP < 50%)
4. **Vence** quem derrotar a criatura adversária primeiro

## Criaturas e Habilidades

### Salamandra (Fogo)
- **Chama Solar**: Dano + Queimadura (3 turnos, 5 dano/turno)
- **Onda Congelante**: Dano + Congelamento (1 turno, pula turno)

### Golem (Terra)
- **Onda Congelante**: Dano + Congelamento
- **Apoio Luminoso**: Cura 20 HP + Efeito de Cura (2 turnos, 10 HP/turno)

### Kraken (Água)
- **Onda Congelante**: Dano + Congelamento
- **Apoio Luminoso**: Cura + Efeito de Cura

### Fênix (Ar)
- **Chama Solar**: Dano + Queimadura
- **Apoio Luminoso**: Cura + Efeito de Cura

## Sistema Elemental

- **Fogo > Ar**: 1.5x dano
- **Ar > Terra**: 1.5x dano
- **Terra > Água**: 1.5x dano
- **Água > Fogo**: 1.5x dano
- **Mesmo tipo**: 0.5x dano

## Desenvolvimento

### Tecnologias
- Java 8
- Maven
- JUnit 5
- Mockito
- Launch4j (para gerar .exe)

### Estrutura do Projeto
```
src/
├── main/java/com/exemplo/simulador/
│   ├── App.java                    # Classe principal
│   ├── model/                      # Modelos de dados
│   └── service/                    # Lógica de negócio
└── test/                           # Testes unitários
```

### Executar Testes
```bash
mvn test
```

### Gerar Executável
```bash
mvn clean package
```
Isso gera:
- `simulador-batalha-1.0.0.jar` - JAR simples
- `simulador-batalha-1.0.0-jar-with-dependencies.jar` - JAR com dependências
- `simulador-batalha.exe` - Executável Windows

## Estrutura de pacotes
- `com.exemplo.simulador.model`
- `com.exemplo.simulador.service`

## Design
- `Criatura` contém atributos base, inventário, equipamentos e efeitos de status.
- `Habilidade` define ações especiais de batalha.
- `BatalhaService` controla ordem de turno, cálculo de dano e aplicação de efeitos.
- `CalculadoraElemental` define vantagens/desvantagens entre elementos.
- `GerenciadorEfeitos` aplica efeitos entre turnos.

## Exemplos de habilidades
- `ChamaSolar`: dano em área e queimadura.
- `OndaCongelante`: dano e congelamento.
- `ApoioLuminoso`: cura o usuário.

## Fluxo de batalha
1. Iniciar batalha com duas criaturas.
2. Ordenar por velocidade.
3. Executar habilidade do jogador mais rápido.
4. Aplicar efeitos entre turnos.
5. Repetir até que uma criatura seja derrotada.
