package efeitos;

import entidades.EntidadeCombate;

// --- Efeito de Queimadura ---
public class Queimadura extends StatusEffect {
    public Queimadura(int duracao, EntidadeCombate alvo) {
        super("Queimadura", duracao, alvo);
    }

    @Override
    public void aplicarEfeitoTurno() {
        System.out.printf("   [EFEITO] %s sofre 10 de dano de Queimadura.\n", alvo.getNome());
        alvo.receberDano(10, false);
    }
}
