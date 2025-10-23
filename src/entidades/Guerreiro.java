package entidades;

import armas.TipoArma;
import java.util.Arrays;

// --- GUERREIRO ---
public class Guerreiro extends Personagem {
    public Guerreiro(String nome) {
        super(nome, 120, 50, 15, 8, 5,
                Arrays.asList(TipoArma.ESPADA, TipoArma.MACHADO),
                "Pele Dura");
    }

    @Override
    public int aplicarPassivaReceberDano(int dano) {
        return (int) (dano * 0.80); // Reduz 20% do dano
    }
}

