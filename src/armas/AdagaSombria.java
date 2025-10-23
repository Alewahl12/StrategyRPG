package armas;

import entidades.EntidadeCombate;
import entidades.Personagem;

import java.util.List;

// --- ADAGA SOMBRIA ---
public class AdagaSombria extends ArmaBase {
    public AdagaSombria() {
        super("Adaga Sombria", 10, 0, 12, 0, 10, TipoArma.ADAGA);
    }

    @Override
    public void usar(Personagem atacante, EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos) {
        if (!atacante.consumirMana(this.custoMana)) {
            System.out.println("   Sem mana para o Ataque Furtivo!");
            return;
        }

        int danoTotal = this.danoBase + atacante.getDestreza();

        // Efeito Especial: Dano triplo se alvo estiver atordoado ("desprevenido")
        if (alvo.estaAtordoado()) {
            System.out.println("   *** ATAQUE FURTIVO! Alvo estava desprevenido! ***");
            danoTotal *= 3;
        }

        alvo.receberDano(danoTotal, true);
    }
}
