
/**
 * ============================================================
 * 🎮 SISTEMA RPG EM JAVA
 * ============================================================
 *
 * Projeto de um sistema simples de RPG desenvolvido em Java
 * com o objetivo de demonstrar conceitos fundamentais de
 * Programação Orientada a Objetos (POO).
 *
 * ------------------------------------------------------------
 * 📌 FUNCIONALIDADES
 * ------------------------------------------------------------
 * - Criação de personagens com atributos distintos
 * - Três classes jogáveis:
 *      - Guerreiro
 *      - Mago
 *      - Arqueiro
 * - Ataques normais e habilidades especiais
 * - Sistema de vida, mana, ataque e defesa
 * - Sistema de experiência e evolução de nível (level up)
 * - Batalhas individuais (1x1)
 * - Torneio eliminatório
 *
 * ------------------------------------------------------------
 * 🧱 ESTRUTURA DO PROJETO
 * ------------------------------------------------------------
 * - Personagem (classe abstrata base)
 * - Guerreiro (herda de Personagem)
 * - Mago (herda de Personagem)
 * - Arqueiro (herda de Personagem)
 * - Arena (gerencia batalhas e torneios)
 * - JogoRPG (classe principal com método main)
 *
 * ------------------------------------------------------------
 * 🧍 CLASSE ABSTRATA PERSONAGEM
 * ------------------------------------------------------------
 * A classe Personagem define os atributos e comportamentos
 * comuns a todos os personagens do jogo.
 *
 * Atributos principais:
 * - nome
 * - vida / vidaMaxima
 * - mana / manaMaxima
 * - ataque
 * - defesa
 * - nivel
 * - experiencia
 *
 * Métodos principais:
 * - receberDano(int dano)
 * - curar(int quantidade)
 * - ganharExperiencia(int xp)
 * - subirNivel()
 * - exibirStatus()
 * - estaVivo()
 *
 * Métodos abstratos:
 * - atacar(Personagem alvo)
 * - usarHabilidadeEspecial(Personagem alvo)
 * - getTipo()
 *
 * ------------------------------------------------------------
 * ⚔️ CLASSES DE PERSONAGENS
 * ------------------------------------------------------------
 *
 * GUERREIRO
 * - Alta vida e defesa
 * - Ataque físico forte
 * - Ataque normal: ataque * 1.2
 * - Habilidade especial: Investida Furiosa
 *   Dano: ataque * 2.5
 *
 * MAGO
 * - Alta quantidade de mana
 * - Vida baixa
 * - Ataque mágico
 * - Ataque normal consome mana
 * - Habilidade especial: Meteoro Arcano
 *   Dano: ataque * 3.0
 * - Método exclusivo: regenerarMana(int quantidade)
 *
 * ARQUEIRO
 * - Usa flechas como recurso
 * - Ataques à distância
 * - Ataque normal consome 1 flecha
 *   Dano: ataque * 1.3
 * - Habilidade especial: Chuva de Flechas
 *   Executa 3 ataques consecutivos
 * - Método exclusivo: recarregarFlechas(int quantidade)
 *
 * ------------------------------------------------------------
 * ⚙️ MECÂNICA DE COMBATE
 * ------------------------------------------------------------
 * - O dano do ataque é calculado pelo atacante
 * - A defesa reduz parte do dano recebido:
 *      danoReal = dano - (defesa / 2)
 * - A vida nunca fica negativa
 * - Quando a vida chega a 0, o personagem morre
 * - Ao derrotar um inimigo, o personagem ganha 50 XP
 *
 * ------------------------------------------------------------
 * 📈 SISTEMA DE EXPERIÊNCIA
 * ------------------------------------------------------------
 * - Personagens ganham experiência ao derrotar inimigos
 * - Ao atingir 100 pontos de experiência:
 *      - O personagem sobe de nível
 *      - Atributos são aumentados
 *      - Vida e mana são restauradas
 *      - A experiência é zerada
 *
 * ------------------------------------------------------------
 * 🏟️ CLASSE ARENA
 * ------------------------------------------------------------
 * - Controla batalhas individuais
 * - Implementa torneios no formato eliminatório
 * - O vencedor de cada batalha é curado completamente
 * - O último personagem restante é o campeão
 *
 * ------------------------------------------------------------
 * 🎮 CLASSE JOGORPG (MAIN)
 * ------------------------------------------------------------
 * - Cria personagens
 * - Demonstra polimorfismo
 * - Testa habilidades especiais
 * - Demonstra métodos exclusivos
 * - Simula batalhas e torneio final
 *
 * ------------------------------------------------------------
 * 🧠 CONCEITOS DE POO APLICADOS
 * ------------------------------------------------------------
 * - Herança
 * - Abstração
 * - Polimorfismo
 * - Encapsulamento
 *
 * ------------------------------------------------------------
 * 📄 OBSERVAÇÃO
 * ------------------------------------------------------------
 * Este projeto possui fins educacionais e acadêmicos.
 *
 * ============================================================
 */
