package entidades;

import efeitos.StatusEffect;
import java.util.ArrayList;
import java.util.List;
import java.util.Iterator;

public abstract class EntidadeCombate {
    protected String nome;
    protected int vidaMaxima, vidaAtual, manaMaxima, manaAtual;
    protected int forca, destreza, inteligencia;
    protected boolean atordoado = false;
    protected List<StatusEffect> efeitosAtivos = new ArrayList<>();

    public EntidadeCombate(String nome, int hp, int mp, int str, int dex, int intel) {
        this.nome = nome;
        this.vidaMaxima = hp; this.vidaAtual = hp;
        this.manaMaxima = mp; this.manaAtual = mp;
        this.forca = str; this.destreza = dex; this.inteligencia = intel;
    }

    // Métodos de combate
    public void receberDano(int dano, boolean aplicarPassivas) {
        this.vidaAtual -= dano;
        if (this.vidaAtual < 0) this.vidaAtual = 0;
        System.out.printf("-> %s recebeu %d de dano! (Vida: %d/%d)\n", nome, dano, vidaAtual, vidaMaxima);
    }

    public boolean consumirMana(int custo) {
        if (this.manaAtual >= custo) {
            this.manaAtual -= custo;
            return true;
        }
        return false;
    }

    // Gerenciamento de Efeitos
    public void adicionarEfeito(StatusEffect efeito) {
        this.efeitosAtivos.add(efeito);
    }

    public void processarEfeitosNoInicioDoTurno() {
        System.out.printf("--- Processando efeitos para %s ---\n", this.nome);
        Iterator<StatusEffect> iterator = efeitosAtivos.iterator();
        while (iterator.hasNext()) {
            StatusEffect efeito = iterator.next();
            efeito.aplicarEfeitoTurno();
            if (!efeito.tickTurno()) { // Se tickTurno retornar false, o efeito acabou
                iterator.remove();
            }
        }
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public int getVidaAtual() { return vidaAtual; }
    public int getManaAtual() { return manaAtual; }
    public void setManaAtual(int m) { this.manaAtual = Math.min(m, this.manaMaxima); }
    public boolean estaVivo() { return this.vidaAtual > 0; }
    public boolean estaAtordoado() { return this.atordoado; }
    public void setAtordoado(boolean s) { this.atordoado = s; }
    public int getForca() { return forca; }
    public int getDestreza() { return destreza; }
    public int getInteligencia() { return inteligencia; }
}