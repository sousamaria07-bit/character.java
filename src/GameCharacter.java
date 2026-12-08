import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import static java.lang.Math.max;

abstract class Character {
    protected String name;
    protected int hpMax;
    protected int hp;
    protected static int attack;
    protected int defense;
    protected int magic;
    protected int resistance;
    protected int agility;
    protected List<Item> inventory;

    public Character(String name, int hpMax, int hp, int attack, int defense, int magic, int resistance, int agility) {
        this.name = name;
        this.hpMax = hpMax;
        this.hp = hp;
        this.attack = attack;
        this.defense = defense;
        this.magic = magic;
        this.resistance = resistance;
        this.agility = agility;
        this.inventory = new ArrayList<>();
    }

    public String getName() { return name; }
    public int getHpMax() { return hpMax; }
    public int getHp() { return hp; }
    public int setHp(double v) {return hp;}
    public void setHp(int hp) {
        this.hp = Math.clamp(this.hpMax, 0, hp);
    }
    public int getDefense() { return defense; }
    public int getMagic() { return magic; }
    public int getResistance() { return resistance; }
    public int getAgility() { return agility; }
    public List<Item> getInventory() { return inventory; }

    public int attack(Character target) {

        System.out.println(this.name + " ataca " + target.getName() + "!");
        Random random = new Random();

        double damage = (1.5 * this.attack) - target.getDefense();

        double variation = 0.8 + (random.nextDouble() * 0.4);
        double damageWithVariation = damage * variation;

        int finalDamage = (int) Math.round(Math.max(0, damageWithVariation));

        target.takeDamage(finalDamage);

        return finalDamage;
    }

    public void takeDamage(double damage) {

        this.hp = (int) Math.max(0, this.hp - damage);

        if (this.hp > 0) {
            System.out.println(this.name + " ficou com " + this.hp + " de vida.");
        } else {
            System.out.println(this.name + " foi derrotado!");
        }
    }

    public void heal(int amount) {
            this.hp = (int) Math.max(0, Math.min(this.hpMax, this.hp + amount));

            System.out.println(this.name + " recuperou vida e agora está com " + this.hp + "/" + this.hpMax + " de HP.");
        }


    @Override
    public String toString() {
        return name+ "-" + "HP" +hp+ "/" +hpMax;
    }
}
