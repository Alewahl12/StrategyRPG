package entidades;

import interfaces.Arma;
import armas.TipoArma;
import java.util.List;

public abstract class Personagem extends EntidadeCombate {

    // O campo que armazena a Estratégia atual
    protected Arma armaEquipada;

    protected List<TipoArma> armasPermitidas;
    protected String passivaDescricao;

    public Personagem(String nome, int hp, int mp, int str, int dex, int intel, List<TipoArma> permitidas, String passiva) {
        super(nome, hp, mp, str, dex, intel);
        this.armasPermitidas = permitidas;
        this.passivaDescricao = passiva;
    }

    public void equiparArma(Arma novaArma) {
        // 1. Checagem de tipo de arma
        if (!armasPermitidas.contains(novaArma.getTipoArma())) {
            System.out.printf("!!! %s não pode equipar %s.\n", this.nome, novaArma.getNome());
            return;
        }
        // 2. Checagem de atributos
        if (this.forca < novaArma.getRequisitoForca() ||
                this.destreza < novaArma.getRequisitoDestreza() ||
                this.inteligencia < novaArma.getRequisitoInteligencia()) {
            System.out.printf("!!! %s não tem atributos para equipar %s.\n", this.nome, novaArma.getNome());
            return;
        }

        // Estratégia trocada com sucesso
        this.armaEquipada = novaArma;
        System.out.printf("+++ %s equipou %s.\n", this.nome, this.armaEquipada.getNome());
    }

    public void atacar(EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos) {
        if (this.armaEquipada == null) {
            System.out.println("!!! " + this.nome + " está desarmado!");
            return;
        }
        System.out.printf(">>> %s usa %s contra %s!\n", this.nome, this.armaEquipada.getNome(), alvo.getNome());
        this.armaEquipada.usar(this, alvo, todosOsInimigos);
    }

    // Métodos para passivas (a serem sobrescritos)
    public void aplicarPassivaInicioTurno() { /* Padrão: não faz nada */ }

    public int aplicarPassivaReceberDano(int dano) {
        return dano; // Padrão: não reduz dano
    }

    // Sobrescreve metodo base para passiva
    @Override
    public void receberDano(int dano, boolean aplicarPassivas) {
        int danoFinal = dano;
        if (aplicarPassivas) {
            danoFinal = aplicarPassivaReceberDano(dano);
            if (danoFinal < dano) {
                System.out.printf("   [PASSIVA] %s! Dano reduzido para %d.\n", this.passivaDescricao, danoFinal);
            }
        }
        super.receberDano(danoFinal, aplicarPassivas);
    }

    // Sobrescreve metodobase para incluir passiva
    @Override
    public void processarEfeitosNoInicioDoTurno() {
        super.processarEfeitosNoInicioDoTurno();
        aplicarPassivaInicioTurno(); // Aplica passivas de regeneração, etc.
    }
}