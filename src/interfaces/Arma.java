package interfaces;

import armas.TipoArma;
import entidades.EntidadeCombate;
import entidades.Personagem;

import java.util.List;

/**
 * A interface Strategy (Estratégia).
 * Define o comportamento de ataque que um personagem pode ter.
 */
public interface Arma {

  //Metodo principal
    void usar(Personagem atacante, EntidadeCombate alvo, List<EntidadeCombate> todosOsInimigos);

    // Métodos para checagem de requisitos pelo Contexto (Personagem)
    String getNome();
    int getRequisitoForca();
    int getRequisitoDestreza();
    int getRequisitoInteligencia();
    int getCustoMana();
    TipoArma getTipoArma();
}