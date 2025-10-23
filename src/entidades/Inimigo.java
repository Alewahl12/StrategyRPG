package entidades;

public class Inimigo extends EntidadeCombate {
    public Inimigo(String nome, int hp, int str) {
        super(nome, hp, 0, str, 5, 5); // Inimigos simples
    }

    // Inimigos têm uma lógica de ataque simples
    public void atacar(Personagem alvo) {
        System.out.printf(">>> %s ataca %s!\n", this.nome, alvo.getNome());
        int dano = this.forca;
        alvo.receberDano(dano, true); // O personagem aplica sua passiva
    }
}