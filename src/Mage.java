
import java.util.List;

public class Mage extends Hero {

    private static boolean rayUsed = false;

    public Mage(String name) {
        super(name, 100, 100, 10, 10, 25, 25, 18);
    }

    @Override
    protected double calculateBaseDamage(GameCharacter target) {
        return (1.5 * this.magic) - target.getResistance();
    }

    public void fireBurst(List<Enemy> enemies) {

        if (this.hp <= 0) {
            System.out.println(this.name +
                    " está derrotado e não pode usar Rajada de Fogo!");
            return;
        }

        System.out.println("🔥 " + this.name +
                " conjurou Rajada de Fogo em uma área!");

        for (Enemy enemy : enemies) {

            if (enemy.getHp() > 0) {

                double base = Math.max(0,
                        this.magic - enemy.getResistance());

                int finalDamage = (int) Math.round(
                        base * variation()) + this.level;

                System.out.println("   -> " + enemy.getName() +
                        " recebeu " + finalDamage + " de dano!");

                enemy.takeDamage(finalDamage);
            }
        }
    }

    public void weakeningRay(GameCharacter target) {

        if (this.hp <= 0) {
            System.out.println(this.name +
                    " está derrotado e não pode usar Raio Enfraquecedor!");
            return;
        }

        if (target.getHp() <= 0) {
            System.out.println(target.getName() +
                    " está derrotado e não pode receber habilidades!");
            return;
        }

        if (rayUsed) {
            System.out.println(this.name +
                    " já utilizou o Raio Enfraquecedor neste combate!");
            return;
        }

        rayUsed = true;

        target.setAttack(target.getAttack() / 2);

        System.out.println("⚡ " + this.name +
                " lançou Raio Enfraquecedor em " +
                target.getName() +
                "! Ataque reduzido à metade.");
    }

    public static void resetMage() {
        rayUsed = false;
    }
}
