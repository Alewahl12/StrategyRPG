package batalha;

import entidades.*;
import interfaces.Arma;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Batalha {
    private Personagem jogador;
    private List<EntidadeCombate> inimigos;
    private int turno = 0;
    private List<Arma> inventarioArmas;

    public Batalha(Personagem jogador, List<Arma> inventario) {
        this.jogador = jogador;
        this.inventarioArmas = inventario;
        this.inimigos = new ArrayList<>(Arrays.asList(
                new Inimigo("Goblin Fraco", 60, 10),
                new Inimigo("Orc Chefe", 150, 20)
        ));
    }

    private boolean todosInimigosMortos() {
        return inimigos.stream().noneMatch(EntidadeCombate::estaVivo);
    }

    // Simula a passagem de um turno
    public void proximoTurno(int acaoJogador, int armaIndex, int alvoIndex) {
        this.turno++;
        System.out.println("\n====================================");
        System.out.printf("      TURNO %d\n", this.turno);
        System.out.println("====================================");

        // --- TURNO DO JOGADOR ---
        System.out.println("--- Turno de " + jogador.getNome() + " ---");
        jogador.processarEfeitosNoInicioDoTurno();
        if (!jogador.estaVivo()) {
            System.out.println(jogador.getNome() + " foi derrotado.");
            return;
        }

        if (jogador.estaAtordoado()) {
            System.out.println(jogador.getNome() + " está atordoado e não pode agir!");
        } else {
            // Simulação da Ação do Jogador
            if (acaoJogador == 1) { // Ação: Atacar
                EntidadeCombate alvo = inimigos.get(alvoIndex);
                if(alvo.estaVivo()) {
                    jogador.atacar(alvo, inimigos);
                } else {
                    System.out.println("Alvo já está morto!");
                }
            } else if (acaoJogador == 2) { // Ação: Trocar Arma
                jogador.equiparArma(inventarioArmas.get(armaIndex));
            }
        }

        if (todosInimigosMortos()) return;

        // --- TURNO DOS INIMIGOS ---
        for (EntidadeCombate inimigo : inimigos) {
            if (inimigo.estaVivo()) {
                System.out.println("--- Turno de " + inimigo.getNome() + " ---");
                inimigo.processarEfeitosNoInicioDoTurno();
                if (!inimigo.estaVivo()) {
                    System.out.println(inimigo.getNome() + " sucumbiu aos efeitos!");
                    continue;
                }

                if (inimigo.estaAtordoado()) {
                    System.out.println(inimigo.getNome() + " está atordoado!");
                } else {
                    ((Inimigo) inimigo).atacar(jogador);
                }
            }
        }
    }

    public void iniciarBatalha() {
        // Simulação de uma batalha
        System.out.println("Uma batalha se inicia!");

        // Turno 1: Guerreiro equipa o Machado e ataca o Orc
        proximoTurno(2, 0, 0); // Ação 2 (Equipar), Arma 0 (Machado)
        proximoTurno(1, 0, 1); // Ação 1 (Atacar), Alvo 1 (Orc)

        // Turno 2: Guerreiro ataca o Orc novamente
        proximoTurno(1, 0, 1);

        // Turno 3: Guerreiro troca para Adaga (não deve conseguir)
        proximoTurno(2, 4, 0); // Ação 2 (Equipar), Arma 4 (Adaga)

        // Turno 4: Guerreiro ataca o Goblin
        proximoTurno(1, 0, 0);

        // Checagem de fim de batalha
        if (todosInimigosMortos()) {
            System.out.println("\n*** VITÓRIA! Todos os inimigos foram derrotados! ***");
        } else if (!jogador.estaVivo()) {
            System.out.println("\n*** DERROTA! Você foi vencido... ***");
        }
    }
}