
abstract class Hero extends GameCharacter {

    protected int level;

    protected Hero(String name, int hpMax, int hp,
                   int attack, int defense, int magic,
                   int resistance, int agility, int level) {

        super(name, hpMax, hp, attack, defense,
                magic, resistance, agility);

        this.level = Math.min(100, Math.max(1, level));
    }

    protected Hero(String name, int hpMax, int hp,
                   int attack, int defense, int magic,
                   int resistance, int agility) {

        this(name, hpMax, hp, attack, defense,
                magic, resistance, agility, 1);
    }

    @Override
    protected int bonusDamage() {
        return this.level;
    }

    @Override
    protected String label() {
        return this.name + " (Nível " + this.level + ")";
    }

    public int getLevel() {
        return level;
    }

    public void breathe() {

        int amountOfHealing =
                (int) Math.round(this.hpMax * 0.10);

        System.out.println(this.name +
                " usou Fôlego/Descanso!");

        this.heal(amountOfHealing);
    }

    public boolean focus() {

        if (this.level < 100) {

            this.level++;

            System.out.println(this.name +
                    " subiu para o nível " + this.level + "!");

            return true;
        }

        System.out.println(this.name +
                " já está no nível máximo!");

        return false;
    }
}
