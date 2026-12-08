
import java.util.List;

public class Warrior extends Hero {

    private static boolean usedBarrier = false;

    public Warrior(String name) {
        super(name, 200, 200, 20, 20, 12, 12, 13);
    }

    @Override
    public int attack(GameCharacter target) {

        if (!canAttack(target)) {
            return 0;
        }

        int damageCaused = super.attack(target);

        this.defense += 5;

        System.out.println("🛡️ " + this.name +
                " assumiu uma postura firme! Defesa aumentou para: "
                + this.defense);

        return damageCaused;
    }

    public void steelBarrier(List<Hero> aliados) {

        if (this.hp <= 0) {
            System.out.println(this.name +
                    " está derrotado e não pode usar a Barreira de Aço!");
            return;
        }

        if (usedBarrier) {
            System.out.println(this.name +
                    " tentou usar a Barreira de Aço, mas ela já foi usada neste combate!");
            return;
        }

        usedBarrier = true;

        System.out.println("✨ " + this.name +
                " ativou a Barreira de Aço!");

        // Garante que o próprio Guerreiro esteja entre os aliados.
        if (!aliados.contains(this)) {
            aliados.add(this);
        }

        for (Hero aliado : aliados) {

            if (aliado.getHp() > 0) {

                aliado.defense += 5;
                aliado.resistance += 5;

                System.out.println("   -> " + aliado.getName() +
                        " recebeu +5 de Defesa e +5 de Resistência.");
            }
        }
    }

    public static void resetBarrier() {
        usedBarrier = false;
    }
}
