package br.com.rpg.Principal;

import br.com.rpg.modelo.*;
import br.com.rpg.sistema.Arena;
import java.util.ArrayList;

public class JogoRPG {

    public static void main(String[] args) {


        System.out.println("🎮 CRIAÇÃO DOS PERSONAGENS 🎮");

        Personagem guerreiro = new Guerreiro("Arthur");
        Personagem mago = new Mago("Gandalf");
        Personagem arqueiro = new Arqueiro("Robin");



        ArrayList<Personagem> personagens = new ArrayList<>();
        personagens.add(guerreiro);
        personagens.add(mago);
        personagens.add(arqueiro);

        for (Personagem p : personagens) {
            p.exibirStatus();
        }


        System.out.println("\n✨ TESTE DE HABILIDADES ESPECIAIS ✨");

        guerreiro.usarHabilidadeEspecial(mago);
        mago.usarHabilidadeEspecial(arqueiro);
        arqueiro.usarHabilidadeEspecial(guerreiro);

        System.out.println("\n🔧 MÉTODOS EXCLUSIVOS 🔧");

        ((Mago) mago).regenerarMana(30);
        ((Arqueiro) arqueiro).recarregarFlechas(10);


        System.out.println("\n📊 SISTEMA DE EXPERIÊNCIA 📊");

        guerreiro.ganharExperiencia(100);
        mago.ganharExperiencia(120);
        arqueiro.ganharExperiencia(150);


        System.out.println("\n⚔️ BATALHA INDIVIDUAL ⚔️");

        Arena.batalhar(guerreiro, mago);


        System.out.println("\n🏆 TORNEIO FINAL 🏆");

        ArrayList<Personagem> torneio = new ArrayList<>();

        torneio.add(new Guerreiro("Leonidas"));
        torneio.add(new Mago("Merlin"));
        torneio.add(new Arqueiro("Legolas"));
        torneio.add(new Guerreiro("Bjorn"));

        Arena.torneio(torneio);
    }
}