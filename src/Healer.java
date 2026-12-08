import java.util.List;

public class Healer extends Hero {

    private boolean divineLightUsed = false;

    public boolean isDivineLightUsed() {
        return divineLightUsed;
    }

    public Healer(String name) {
        super(name, 180, 180, 20, 10, 20, 20, 8);
    }

    // Cura um personagem
    public void divineCure(GameCharacter target) {

        if (this.hp <= 0) {
            System.out.println(this.name + " está derrotado e não pode usar Cura Divina!");
            return;
        }

        double baseHeal = (target.getHpMax() * 0.25) + this.magic;

        int finalHeal = (int) Math.round(baseHeal * variation());

        System.out.println("✨ " + this.name +
                " usou Cura Divina em " + target.getName() + "!");

        target.heal(finalHeal);
    }

    // Causa dano aos inimigos e cura os aliados
    public void divineLight(List<Enemy> enemies, List<Hero> allies) {

        if (this.hp <= 0) {
            System.out.println(this.name + " está derrotado e não pode usar Luz Divina!");
            return;
        }

        if (divineLightUsed) {
            System.out.println(this.name +
                    " tentou usar Luz Divina, mas ela já foi usada neste combate!");
            return;
        }

        divineLightUsed = true;

        System.out.println("🌟 " + this.name +
                " canalizou a Luz Divina!");

        // Dano aos inimigos vivos
        for (Enemy enemy : enemies) {

            if (enemy.getHp() > 0) {

                double baseDamage = Math.max(
                        0, this.magic - enemy.getResistance());

                int finalDamage =
                        (int) Math.round(baseDamage * variation())
                                + this.level;

                System.out.println("Luz Divina causou " +
                        finalDamage + " de dano em " + enemy.getName());

                enemy.takeDamage(finalDamage);
            }
        }

        // Cura todos os aliados, inclusive os derrotados
        for (Hero ally : allies) {

            int allyHeal = (int) Math.round(
                    ally.getHpMax() * 0.10);

            ally.heal(allyHeal);
        }
    }

    // Reinicia o uso da habilidade para um novo combate
    public void resetHealer() {
        divineLightUsed = false;
    }
}