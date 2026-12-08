import java.util.ArrayList;
import java.util.HashSet;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Scanner;
import java.util.Set;

/**
 * Combate por turnos no estilo Final Fantasy 1.
 *
 * A cada rodada, cada herói vivo escolhe UMA ação:
 *   1 - Atacar
 *   2 - Defender
 *   3 - Habilidade (depende da classe do herói)
 * Depois, cada inimigo vivo ataca um herói vivo escolhido aleatoriamente.
 *
 * O combate termina quando todos os inimigos ou todos os heróis são derrotados.
 */
public class Combat {

    // Bônus de Defesa e Resistência ao defender (50%), válido até o fim da rodada
    private static final double DEFEND_BONUS = 0.5;

    // Identificadores das habilidades de uso único por combate
    private static final String BARRIER = "BARRIER";
    private static final String RAY = "RAY";

    private final List<Hero> heroes;
    private final List<Enemy> enemies;
    private final Scanner scanner;
    private final Random random = new Random();

    // Bônus de defesa aplicados nesta rodada: {defesa, resistência}
    private final Map<Hero, int[]> defenseBonuses = new HashMap<>();

    // Habilidades únicas já usadas (Warrior e Mage não expõem getter)
    private final Set<String> usedSkills = new HashSet<>();

    private int round = 0;

    public Combat(List<Hero> heroes, List<Enemy> enemies, Scanner scanner) {
        this.heroes = heroes;
        this.enemies = enemies;
        this.scanner = scanner;
    }

    // =========================================================
    // FLUXO PRINCIPAL
    // =========================================================

    /**
     * Executa o combate completo.
     *
     * @return true se os heróis venceram, false se foram derrotados
     */
    public boolean start() {

        new BattleUtils().restartCombat();

        // BattleUtils não reinicia a Luz Divina (é de instância), então fazemos aqui
        for (Hero hero : heroes) {
            if (hero instanceof Healer) {
                ((Healer) hero).resetHealer();
            }
        }

        usedSkills.clear();
        defenseBonuses.clear();
        round = 0;

        System.out.println("\n⚔️  O combate começou! ⚔️");

        while (!isOver()) {

            round++;
            System.out.println("\n===== Rodada " + round + " =====");
            showStatus();

            heroesPhase();

            if (isOver()) {
                break;
            }

            enemiesPhase();

            clearDefenses();
        }

        clearDefenses();

        return finish();
    }

    private boolean isOver() {
        return livingHeroes().isEmpty() || livingEnemies().isEmpty();
    }

    private boolean finish() {

        if (livingEnemies().isEmpty()) {
            System.out.println("\n🏆 Vitória! Todos os inimigos foram derrotados.");
            return true;
        }

        System.out.println("\n💀 Derrota... todos os heróis caíram.");
        return false;
    }

    // =========================================================
    // TURNO DOS HERÓIS
    // =========================================================

    private void heroesPhase() {

        for (Hero hero : heroes) {

            if (livingEnemies().isEmpty()) {
                return;
            }

            if (hero.getHp() > 0) {
                heroTurn(hero);
            }
        }
    }

    private void heroTurn(Hero hero) {

        boolean done = false;

        while (!done) {

            System.out.println("\nVez de " + hero.getName()
                    + " (HP " + hero.getHp() + "/" + hero.getHpMax() + ")");
            System.out.println("1 - Atacar");
            System.out.println("2 - Defender");
            System.out.println("3 - Habilidade");

            int choice = readInt(1, 3);

            switch (choice) {
                case 1:
                    done = doAttack(hero);
                    break;
                case 2:
                    doDefend(hero);
                    done = true;
                    break;
                default:
                    done = doSkill(hero);
                    break;
            }
        }
    }

    // ---------------------------------------------------------
    // Ação: ATACAR
    // ---------------------------------------------------------

    private boolean doAttack(Hero hero) {

        Enemy target = chooseEnemy();

        if (target == null) {
            return false; // jogador voltou, o turno não foi gasto
        }

        hero.attack(target);
        return true;
    }

    // ---------------------------------------------------------
    // Ação: DEFENDER
    // ---------------------------------------------------------

    private void doDefend(Hero hero) {

        int defenseBonus =
                (int) Math.round(hero.getDefense() * DEFEND_BONUS);

        int resistanceBonus =
                (int) Math.round(hero.getResistance() * DEFEND_BONUS);

        hero.defense += defenseBonus;
        hero.resistance += resistanceBonus;

        defenseBonuses.put(hero, new int[]{defenseBonus, resistanceBonus});

        System.out.println("🛡️ " + hero.getName()
                + " assumiu postura defensiva! Defesa +" + defenseBonus
                + " e Resistência +" + resistanceBonus
                + " até o fim da rodada.");
    }

    // Remove os bônus temporários de defender
    private void clearDefenses() {

        for (Map.Entry<Hero, int[]> entry : defenseBonuses.entrySet()) {
            entry.getKey().defense -= entry.getValue()[0];
            entry.getKey().resistance -= entry.getValue()[1];
        }

        defenseBonuses.clear();
    }

    // ---------------------------------------------------------
    // Ação: HABILIDADE
    // ---------------------------------------------------------

    private boolean doSkill(Hero hero) {

        if (hero instanceof Warrior) {
            return warriorSkill((Warrior) hero);
        }

        if (hero instanceof Mage) {
            return mageSkill((Mage) hero);
        }

        if (hero instanceof Healer) {
            return healerSkill((Healer) hero);
        }

        if (hero instanceof Archer) {
            return archerSkill((Archer) hero);
        }

        System.out.println(hero.getName() + " não possui habilidades.");
        return false;
    }

    private boolean warriorSkill(Warrior warrior) {

        int choice = skillMenu(
                "Barreira de Aço (+5 Defesa/Resistência para todos, 1x por combate)"
                        + (usedSkills.contains(BARRIER) ? " [já usada]" : ""));

        if (choice != 1) {
            return false;
        }

        if (usedSkills.contains(BARRIER)) {
            System.out.println("A Barreira de Aço já foi usada neste combate!");
            return false;
        }

        // Cópia, pois steelBarrier pode adicionar o guerreiro à lista recebida
        warrior.steelBarrier(new ArrayList<>(heroes));
        usedSkills.add(BARRIER);
        return true;
    }

    private boolean mageSkill(Mage mage) {

        int choice = skillMenu(
                "Rajada de Fogo (dano em todos os inimigos)",
                "Raio Enfraquecedor (reduz o ataque do alvo à metade, 1x por combate)"
                        + (usedSkills.contains(RAY) ? " [já usado]" : ""));

        switch (choice) {
            case 1:
                mage.fireBurst(enemies);
                return true;

            case 2:
                if (usedSkills.contains(RAY)) {
                    System.out.println("O Raio Enfraquecedor já foi usado neste combate!");
                    return false;
                }

                Enemy target = chooseEnemy();

                if (target == null) {
                    return false;
                }

                mage.weakeningRay(target);
                usedSkills.add(RAY);
                return true;

            default:
                return false;
        }
    }

    private boolean healerSkill(Healer healer) {

        int choice = skillMenu(
                "Cura Divina (cura 25% do HP máx. do alvo + Magia)",
                "Luz Divina (dano nos inimigos e cura 10% nos aliados, 1x por combate)"
                        + (healer.isDivineLightUsed() ? " [já usada]" : ""));

        switch (choice) {
            case 1:
                Hero ally = chooseAlly();

                if (ally == null) {
                    return false;
                }

                healer.divineCure(ally);
                return true;

            case 2:
                if (healer.isDivineLightUsed()) {
                    System.out.println("A Luz Divina já foi usada neste combate!");
                    return false;
                }

                healer.divineLight(enemies, heroes);
                return true;

            default:
                return false;
        }
    }

    private boolean archerSkill(Archer archer) {

        int choice = skillMenu("Flecha Mágica (dano mágico em um inimigo)");

        if (choice != 1) {
            return false;
        }

        Enemy target = chooseEnemy();

        if (target == null) {
            return false;
        }

        archer.magicArrow(target);
        return true;
    }

    // =========================================================
    // TURNO DOS INIMIGOS
    // =========================================================

    private void enemiesPhase() {

        System.out.println("\n--- Turno dos inimigos ---");

        for (Enemy enemy : enemies) {

            if (enemy.getHp() <= 0) {
                continue;
            }

            List<Hero> alive = livingHeroes();

            if (alive.isEmpty()) {
                return;
            }

            Hero target = alive.get(random.nextInt(alive.size()));

            enemy.attack(target);
        }
    }

    // =========================================================
    // ESCOLHA DE ALVOS E MENUS
    // =========================================================

    // Retorna null se o jogador escolher voltar
    private Enemy chooseEnemy() {

        List<Enemy> alive = livingEnemies();

        if (alive.isEmpty()) {
            return null;
        }

        if (alive.size() == 1) {
            return alive.get(0);
        }

        System.out.println("Escolha o alvo:");

        for (int i = 0; i < alive.size(); i++) {
            System.out.println((i + 1) + " - " + alive.get(i));
        }

        System.out.println("0 - Voltar");

        int choice = readInt(0, alive.size());

        return choice == 0 ? null : alive.get(choice - 1);
    }

    // Lista todos os heróis, inclusive derrotados (a cura pode reerguê-los)
    private Hero chooseAlly() {

        System.out.println("Escolha o aliado:");

        for (int i = 0; i < heroes.size(); i++) {
            Hero hero = heroes.get(i);
            System.out.println((i + 1) + " - " + hero
                    + (hero.getHp() <= 0 ? " [derrotado]" : ""));
        }

        System.out.println("0 - Voltar");

        int choice = readInt(0, heroes.size());

        return choice == 0 ? null : heroes.get(choice - 1);
    }

    // Mostra as habilidades e retorna a opção escolhida (0 = voltar)
    private int skillMenu(String... options) {

        System.out.println("Habilidades:");

        for (int i = 0; i < options.length; i++) {
            System.out.println((i + 1) + " - " + options[i]);
        }

        System.out.println("0 - Voltar");

        return readInt(0, options.length);
    }

    // =========================================================
    // APOIO
    // =========================================================

    private List<Hero> livingHeroes() {

        List<Hero> alive = new ArrayList<>();

        for (Hero hero : heroes) {
            if (hero.getHp() > 0) {
                alive.add(hero);
            }
        }

        return alive;
    }

    private List<Enemy> livingEnemies() {

        List<Enemy> alive = new ArrayList<>();

        for (Enemy enemy : enemies) {
            if (enemy.getHp() > 0) {
                alive.add(enemy);
            }
        }

        return alive;
    }

    private void showStatus() {

        System.out.println("-- Heróis --");

        for (Hero hero : heroes) {
            System.out.println(hero + (hero.getHp() <= 0 ? " [derrotado]" : ""));
        }

        System.out.println("-- Inimigos --");

        for (Enemy enemy : enemies) {
            System.out.println(enemy + (enemy.getHp() <= 0 ? " [derrotado]" : ""));
        }
    }

    private int readInt(int min, int max) {

        while (true) {

            System.out.print("> ");
            String line = scanner.nextLine().trim();

            try {
                int value = Integer.parseInt(line);

                if (value >= min && value <= max) {
                    return value;
                }
            } catch (NumberFormatException e) {
                // cai na mensagem de opção inválida abaixo
            }

            System.out.println("Opção inválida. Digite um número entre "
                    + min + " e " + max + ".");
        }
    }
}
