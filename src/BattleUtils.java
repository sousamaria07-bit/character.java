
public class BattleUtils {

    public void restartCombat() {

        Enemy.restartCombat();

        Warrior.resetBarrier();

        Mage.resetMage();



        System.out.println(
                "=== Um novo combate começa! " +
                        "Contadores e habilidades únicas foram redefinidos. ==="
        );
    }
}
