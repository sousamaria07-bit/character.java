
public class Archer extends Hero {

    public Archer(String name) {
        super(name, 150, 150, 25, 15, 10, 10, 25);
    }

    @Override
    public int attack(GameCharacter target) {

        if (!canAttack(target)) {
            return 0;
        }
        System.out.println(label() +
                " dispara uma flecha contra " +
                target.getName() + "!");

        double basePhysical =
                (1.5 * this.attack) - target.getDefense();

        double damageWithAgility =
                Math.max(0, basePhysical) +
                        (0.5 * this.agility);

        int finalDamage =
                (int) Math.round(damageWithAgility * variation())
                        + bonusDamage();

        target.takeDamage(finalDamage);

        return finalDamage;
    }

    public int magicArrow(GameCharacter target) {
        if (!canAttack(target)) {
            return 0;
        }
        System.out.println(label() +
                " dispara uma Flecha Mágica em " +
                target.getName() + "!");

        double calculation =
                (1.5 * this.attack) +
                        (0.5 * this.agility) -
                        target.getResistance();

        double base = Math.max(0, calculation);

        int finalDamage =
                (int) Math.round(base * variation())
                        + this.level;

        target.takeDamage(finalDamage);

        return finalDamage;
    }
}
