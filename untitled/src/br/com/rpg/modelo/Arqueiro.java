package br.com.rpg.modelo;

public class Arqueiro extends Personagem {

    private int flechas;

    public Arqueiro(String nome) {
        super(nome, 100, 50, 48, 12);
        this.flechas = 30;
    }

    @Override
    public void atacar(Personagem alvo) {
        if (flechas <= 0) {
            System.out.println(nome + " está sem flechas!");
            return;
        }

        flechas--;

        System.out.println(nome + " dispara uma flecha certeira!");
        int dano = (int) (ataque * 1.3);

        boolean morreu = alvo.receberDano(dano);
        if (morreu) {
            ganharExperiencia(50);
        }
    }

    @Override
    public void usarHabilidadeEspecial(Personagem alvo) {
        int custoMana = 15;
        int custoFlechas = 5;

        if (mana < custoMana || flechas < custoFlechas) {
            System.out.println(nome + " não tem recursos suficientes para usar Chuva de Flechas!");
            return;
        }

        mana -= custoMana;
        flechas -= custoFlechas;

        System.out.println("🏹 " + nome + " executa a CHUVA DE FLECHAS! 🏹");

        // 3 ataques consecutivos
        for (int i = 0; i < 3; i++) {
            int dano = (int) (ataque * 2.0);
            boolean morreu = alvo.receberDano(dano);

            if (morreu) {
                ganharExperiencia(50);
                break;
            }
        }
    }


    public void recarregarFlechas(int quantidade) {
        flechas += quantidade;
        System.out.println(nome + " recarregou " + quantidade + " flechas.");
    }

    @Override
    public String getTipo() {
        return "Arqueiro";
    }
}