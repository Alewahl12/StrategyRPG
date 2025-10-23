package efeitos;

import entidades.EntidadeCombate;

public abstract class StatusEffect {
    protected String nome;
    protected int duracao;
    protected EntidadeCombate alvo;

    public StatusEffect(String nome, int duracao, EntidadeCombate alvo) {
        this.nome = nome;
        this.duracao = duracao;
        this.alvo = alvo;
        System.out.printf("   [EFEITO] %s agora está com %s por %d turnos.\n", alvo.getNome(), nome, duracao);
    }

    // Método chamado no inicio do turno
    public abstract void aplicarEfeitoTurno();

    public boolean tickTurno() {
        this.duracao--;
        if (this.duracao <= 0) {
            System.out.printf("   [EFEITO] O efeito %s em %s acabou.\n", this.nome, alvo.getNome());
            return false; // Retorna false se o efeito acabou
        }
        return true; // Retorna true se o efeito continua
    }

    public String getNome() { return nome; }
}

