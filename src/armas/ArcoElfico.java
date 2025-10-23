package armas;

import entidades.EntidadeCombate;
import entidades.Personagem;

import java.util.List;

// --- ARCO ÉLFICO ---
public class ArcoElfico extends ArmaBase {
    public ArcoElfico() {
        super("Arco Élfico", 12, 0, 8, 0, 15, TipoArma.ARCO);
    }

    @Override
    public void usar(Personagem atacante, EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos) {
        if (!atacante.consumirMana(this.custoMana)) {
            System.out.println("   Sem mana para a Chuva de Flechas!");
            return;
        }

        System.out.println("   *** CHUVA DE FLECHAS ATINGE TODOS OS INIMIGOS! ***");
        int danoTotal = this.danoBase + (atacante.getDestreza() / 2); // Dano escala com Destreza

        for (EntidadeCombate inimigo : todosOsInimigos) {
            if (inimigo.estaVivo()) {
                inimigo.receberDano(danoTotal, true);
            }
        }
    }
}
