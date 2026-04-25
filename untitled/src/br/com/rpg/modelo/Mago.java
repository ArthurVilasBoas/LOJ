package br.com.rpg.modelo;

public class Mago extends Personagem {

    public Mago(String nome) {
        super(nome, 80, 120, 25, 11);
    }

    @Override
    public void atacar(Personagem alvo) {
        int custoMana = 10;

        if (mana < custoMana) {
            System.out.println(nome + " não tem mana suficiente para lançar uma bola de fogo!");
            return;
        }

        mana -= custoMana;
        System.out.println(nome + " lança uma bola de fogo!");
        int dano = (int) (ataque * 1.5);

        boolean morreu = alvo.receberDano(dano);
        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        int custoMana = 40;

        if (mana < custoMana) {
            System.out.println(nome + " não tem mana suficiente para usar Meteoro Arcano!");
            return;
        }

        mana -= custoMana;

        System.out.println("☄️ " + nome + " conjura o METEORO ARCANO! ☄️");
        int dano = (int) (ataque * 3.0);

        boolean morreu = alvo.receberDano(dano);
        if (morreu) {
            ganharExperiencia(50);
        }
    }


    public void regenerarMana(int quantidade) {
        mana += quantidade;

        if (mana > manaMaxima) {
            mana = manaMaxima;
        }

        System.out.println(nome + " regenerou " + quantidade + " de mana.");
    }

    @Override
    public String getTipo() {
        return "Mago";
    }
}