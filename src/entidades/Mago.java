package entidades;

import armas.TipoArma;

import java.util.Arrays;

// --- MAGO ---
public class Mago extends Personagem {
    public Mago(String nome) {
        super(nome, 70, 150, 5, 7, 18,
                Arrays.asList(TipoArma.CAJADO, TipoArma.ADAGA),
                "Regeneração de Mana");
    }

    @Override
    public void aplicarPassivaInicioTurno() {
        System.out.println("   [PASSIVA] Regeneração de Mana ativada!");
        this.setManaAtual(this.getManaAtual() + 10);
    }
}
