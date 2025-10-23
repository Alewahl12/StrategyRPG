import batalha.Batalha;
import entidades.*;
import interfaces.Arma;
import armas.*;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class DemoRPG {
    public static void main(String[] args) {
        // 1. Criar o inventário de armas disponíveis no jogo
        List<Arma> inventarioGlobal = new ArrayList<>(Arrays.asList( new MachadoDeGuerra(), new EspadaLonga(), new ArcoElfico(), new CajadoArcano(), new AdagaSombria()));

        // 2. Criar o Personagem (Contexto)
        // Personagem jogador = new Guerreiro("Kratos");
        // Personagem jogador = new Arqueiro("Legolas");
        Personagem jogador = new Mago("Gandalf");

        // 3. Iniciar a Batalha (Simulação)
        Batalha batalha = new Batalha(jogador, inventarioGlobal);

        // --- Simulação para o Mago ---
        System.out.println("Uma batalha se inicia com o Mago!");

        // Turno 1: Mago equipa o Cajado e ataca o Orc
        batalha.proximoTurno(2, 3, 0); // Ação 2 (Equipar), Arma 3 (Cajado)
        batalha.proximoTurno(1, 0, 1); // Ação 1 (Atacar), Alvo 1 (Orc)

        // Turno 2: Mago ataca o Orc novamente (que já está queimando)
        batalha.proximoTurno(1, 0, 1);

        // Turno 3: Mago equipa a Adaga e ataca o Goblin
        batalha.proximoTurno(2, 4, 0); // Ação 2 (Equipar), Arma 4 (Adaga)
        batalha.proximoTurno(1, 0, 0); // Ação 1 (Atacar), Alvo 0 (Goblin)
    }
}