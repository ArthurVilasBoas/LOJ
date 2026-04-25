package br.com.rpg.modelo;

public abstract class Personagem {


    public String nome;
    public int nivel;
    public int vida;
    public int vidaMaxima;
    public int mana;
    public int manaMaxima;
    public int ataque;
    public int defesa;
    public int experiencia;


    public Personagem(String nome, int vida, int mana, int ataque, int defesa) {
        this.nome = nome;
        this.nivel = 1;
        this.experiencia = 0;

        this.vida = vida;
        this.vidaMaxima = vida;

        this.mana = mana;
        this.manaMaxima = mana;

        this.ataque = ataque;
        this.defesa = defesa;
    }



    public void exibirStatus() {
        System.out.println("===== STATUS DO PERSONAGEM =====");
        System.out.println("Nome: " + nome);
        System.out.println("Tipo: " + getTipo());
        System.out.println("Nível: " + nivel);
        System.out.println("Experiência: " + experiencia);
        System.out.println("Vida: " + vida + "/" + vidaMaxima);
        System.out.println("Mana: " + mana + "/" + manaMaxima);
        System.out.println("Ataque: " + ataque);
        System.out.println("Defesa: " + defesa);
        System.out.println("================================");
    }


    public boolean receberDano(int dano) {
        int danoReal = dano - (defesa / 2);

        if (danoReal < 0) {
            danoReal = 0;
        }

        vida -= danoReal;

        if (vida < 0) {
            vida = 0;
        }

        System.out.println(nome + " recebeu " + danoReal + " de dano.");

        return !estaVivo();
    }



    public void curar(int quantidade) {
        vida += quantidade;

        if (vida > vidaMaxima) {
            vida = vidaMaxima;
        }

        System.out.println(nome + " recuperou " + quantidade + " de vida.");
    }


    public void ganharExperiencia(int exp) {
        experiencia += exp;
        System.out.println(nome + " ganhou " + exp + " de experiência.");

        if (experiencia >= 100) {
            subirNivel();
        }
    }


    protected void subirNivel() {
        nivel++;

        vidaMaxima += 20;
        manaMaxima += 10;
        ataque += 5;
        defesa += 3;

        vida = vidaMaxima;
        mana = manaMaxima;

        experiencia = 0;

        System.out.println("🎉 " + nome + " subiu para o nível " + nivel + "!");
    }


    public boolean estaVivo() {
        return vida > 0;
    }


    public abstract void atacar(Personagem alvo);

    public abstract void usarHabilidadeEspecial(Personagem alvo);

    public abstract String getTipo();
}