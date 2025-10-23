package efeitos;
import entidades.EntidadeCombate;

// --- Efeito de Sangramento ---
public class Sangramento extends StatusEffect {
    public Sangramento(int duracao, EntidadeCombate alvo) {
        super("Sangramento", duracao, alvo);
    }

    @Override
    public void aplicarEfeitoTurno() {
        System.out.printf("   [EFEITO] %s sofre 5 de dano de Sangramento.\n", alvo.getNome());
        alvo.receberDano(5, false); // false = não aplicar passiva de redução
    }
}
