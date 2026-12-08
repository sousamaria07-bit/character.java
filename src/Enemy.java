
public class Enemy extends GameCharacter {

    public static int numDefeated = 0;

    public Enemy(String name, int hpMax, int hp,
                 int attack, int defense, int magic,
                 int resistance, int agility) {

        super(name, hpMax, hp, attack, defense,
                magic, resistance, agility);
    }

    public static void restartCombat() {
        numDefeated = 0;
    }

    @Override
    public void takeDamage(int damage) {

        boolean wasAlive = this.hp > 0;

        super.takeDamage(damage);

        if (wasAlive && this.hp <= 0) {
            numDefeated++;
        }
    }

    @Override
    public void heal(int amount) {

        boolean wasDefeated = this.hp <= 0;

        super.heal(amount);

        if (wasDefeated && this.hp > 0) {
            numDefeated = Math.max(0, numDefeated - 1);
        }
    }

    @Override
    public int attack(GameCharacter target) {
        if (!canAttack(target)) {
            return 0;
        }

        System.out.println(label() +
                " ataca " + target.getName() + "!");

        double base = Math.max(0, calculateBaseDamage(target));

        double calculatedDamage =
                Math.round(base * variation()) + bonusDamage();

        double multiplier = 1.0 + (numDefeated * 0.10);

        int finalDamage =
                (int) Math.round(calculatedDamage * multiplier);

        target.takeDamage(finalDamage);

        return finalDamage;
    }
}
