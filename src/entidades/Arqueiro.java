package entidades;

import armas.TipoArma;

import java.util.Arrays;

// --- ARQUEIRO ---
public class Arqueiro extends Personagem {
    public Arqueiro(String nome) {
        super(nome, 90, 80, 8, 15, 7,
                Arrays.asList(TipoArma.ARCO, TipoArma.ADAGA),
                "Esquiva");
    }

    @Override
    public int aplicarPassivaReceberDano(int dano) {
        if (Math.random() <= 0.25) { // 25% de chance de esquiva
            System.out.println("   [PASSIVA] Esquiva! Dano evitado.");
            return 0;
        }
        return dano;
    }
}
