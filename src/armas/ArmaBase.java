package armas;

import interfaces.Arma;
import entidades.EntidadeCombate;
import entidades.Personagem;
import efeitos.*;
import java.util.List;

// Classe base para facilitar
public abstract class ArmaBase implements Arma {
    protected String nome;
    protected int danoBase, reqStr, reqDex, reqInt, custoMana;
    protected TipoArma tipo;

    public ArmaBase(String n, int d, int str, int dex, int intel, int mana, TipoArma t) {
        this.nome = n; this.danoBase = d; this.reqStr = str; this.reqDex = dex;
        this.reqInt = intel; this.custoMana = mana; this.tipo = t;
    }

    // Implementação padrão dos getters
    @Override public String getNome() { return nome; }
    @Override public int getRequisitoForca() { return reqStr; }
    @Override public int getRequisitoDestreza() { return reqDex; }
    @Override public int getRequisitoInteligencia() { return reqInt; }
    @Override public int getCustoMana() { return custoMana; }
    @Override public TipoArma getTipoArma() { return tipo; }
}


