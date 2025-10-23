package armas;

import efeitos.Atordoado;
import entidades.EntidadeCombate;
import entidades.Personagem;

import java.util.List;

// --- MACHADO DE GUERRA ---
public class MachadoDeGuerra extends ArmaBase {
    public MachadoDeGuerra() {
        super("Machado de Guerra", 18, 15, 0, 0, 5, TipoArma.MACHADO);
    }

    @Override
    public void usar(Personagem atacante, EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos) {
        if (!atacante.consumirMana(this.custoMana)) {
            System.out.println("   Sem mana para o Golpe Esmagador!");
            return;
        }

        int danoTotal = this.danoBase + (int)(atacante.getForca() * 1.5);

        // Efeito Especial: 25% chance de Atordoar
        if (Math.random() <= 0.25) {
            alvo.adicionarEfeito(new Atordoado(1, alvo));
        }

        alvo.receberDano(danoTotal, true);
    }
}
