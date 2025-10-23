package armas;

import efeitos.Queimadura;
import entidades.EntidadeCombate;
import entidades.Personagem;

import java.util.List;

// --- CAJADO ARCANO ---
public class CajadoArcano extends ArmaBase {
    public CajadoArcano() {
        super("Cajado Arcano", 8, 0, 0, 12, 25, TipoArma.CAJADO);
    }

    @Override
    public void usar(Personagem atacante, EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos) {
        if (!atacante.consumirMana(this.custoMana)) {
            System.out.println("   Sem mana para a Bola de Fogo!");
            return;
        }

        int danoTotal = this.danoBase + (atacante.getInteligencia() * 2); // Dano escala fortemente com Inteligência

        // Efeito Especial: Causa Queimadura
        alvo.adicionarEfeito(new Queimadura(2, alvo));

        alvo.receberDano(danoTotal, true);
    }
}
