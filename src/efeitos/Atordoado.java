package efeitos;

import entidades.EntidadeCombate;

// --- Efeito de Atordoamento ---
public class Atordoado extends StatusEffect {
    public Atordoado(int duracao, EntidadeCombate alvo) {
        super("Atordoado", duracao, alvo);
        alvo.setAtordoado(true);
    }

    @Override
    public void aplicarEfeitoTurno() {
        // Atordoamento não causa dano por turno, apenas impede a ação.
        // A lógica de "tickTurno" cuidará da duração.
    }

    @Override
    public boolean tickTurno() {
        boolean continua = super.tickTurno();
        if (!continua) {
            alvo.setAtordoado(false); // Libera o alvo quando o efeito acaba
        }
        return continua;
    }
}
