package armas;

import efeitos.Sangramento;
import entidades.EntidadeCombate;
import entidades.Personagem;

import java.util.List;

// --- ESPADA LONGA ---
public class EspadaLonga extends ArmaBase {
    public EspadaLonga() {
        super("Espada Longa", 15, 10, 0, 0, 0, TipoArma.ESPADA);
    }

    @Override
    public void usar(Personagem atacante, EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos) {
        // Custo de mana (0) é checado e consumido
        if (!atacante.consumirMana(this.custoMana)) {
            System.out.println("   Sem mana para atacar!");
            return;
        }

        int danoTotal = this.danoBase + atacante.getForca(); // Dano escala com Força

        // Efeito Especial: 30% chance de Sangramento
        if (Math.random() <= 0.30) {
            alvo.adicionarEfeito(new Sangramento(3, alvo));
        }

        alvo.receberDano(danoTotal, true);
    }
}
