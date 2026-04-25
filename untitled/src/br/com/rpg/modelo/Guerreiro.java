package br.com.rpg.modelo;

public class Guerreiro extends Personagem {

    public Guerreiro(String nome) {
        super(nome, 120, 30, 25, 20);
    }

    @Override
    public void atacar(Personagem alvo) {
        System.out.println(nome + " desfere um golpe poderoso!");
        int dano = (int) (ataque * 1.2);

        boolean morreu = alvo.receberDano(dano);
        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        int custoMana = 20;

        if (mana < custoMana) {
            System.out.println(nome + " não tem mana suficiente para usar Investida Furiosa!");
            return;
        }

        mana -= custoMana;

        System.out.println("🔥 " + nome + " usa INVESTIDA FURIOSA! 🔥");
        int dano = (int) (ataque * 2.5);

        boolean morreu = alvo.receberDano(dano);
        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public String getTipo() {
        return "Guerreiro";
    }
}