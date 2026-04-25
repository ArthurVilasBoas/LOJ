package br.com.rpg.sistema;

import java.util.ArrayList;
import br.com.rpg.modelo.Personagem;

public class Arena {


    public static Personagem batalhar(Personagem p1, Personagem p2) {

        System.out.println("\n⚔️ INÍCIO DA BATALHA ⚔️");
        System.out.println(p1.getTipo() + " " + p1.nome + " VS " +
                p2.getTipo() + " " + p2.nome);
        System.out.println("--------------------------------");

        while (p1.estaVivo() && p2.estaVivo()) {

            p1.atacar(p2);
            if (!p2.estaVivo()) {
                System.out.println("\n🏆 " + p1.nome + " venceu a batalha!");
                return p1;
            }

            p2.atacar(p1);
            if (!p1.estaVivo()) {
                System.out.println("\n🏆 " + p2.nome + " venceu a batalha!");
                return p2;
            }


            System.out.println("\n--- STATUS APÓS O TURNO ---");
            p1.exibirStatus();
            p2.exibirStatus();
        }

        return null;
    }


    public static void torneio(ArrayList<Personagem> participantes) {

        if (participantes == null || participantes.size() < 2) {
            System.out.println("❌ É necessário no mínimo 2 participantes para o torneio.");
            return;
        }

        System.out.println("\n🏟️ INÍCIO DO TORNEIO 🏟️");
        System.out.println("Participantes: " + participantes.size());
        System.out.println("--------------------------------");

        while (participantes.size() > 1) {

            Personagem p1 = participantes.get(0);
            Personagem p2 = participantes.get(1);

            Personagem vencedor = batalhar(p1, p2);


            Personagem perdedor = (vencedor == p1) ? p2 : p1;


            participantes.remove(perdedor);

            vencedor.mana = vencedor.manaMaxima;

            System.out.println("✅ " + vencedor.nome + " está totalmente recuperado!");
            System.out.println("Restam " + participantes.size() + " participantes\n");
        }

        Personagem campeao = participantes.get(0);
        System.out.println("👑 CAMPEÃO DO TORNEIO 👑");
        System.out.println(campeao.getTipo() + " " + campeao.nome);
    }
}