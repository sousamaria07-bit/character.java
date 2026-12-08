public class TestBackend {
    public static void testDeadCharacterCannotAttack() {

        System.out.println("\n=== TESTE: PERSONAGEM DERROTADO NÃO ATACA ===");

        Archer archer = new Archer("Legolas");
        Warrior enemy = new Warrior("Inimigo");

        // Derrotando o arqueiro
        archer.takeDamage(archer.getHp());

        System.out.println("HP do arqueiro: " + archer.getHp());

        // Tentando atacar mesmo derrotado
        int damage = archer.attack(enemy);

        // Verificando o resultado
        if (damage == 0) {
            System.out.println("PASSOU: personagem derrotado não conseguiu atacar!");
        } else {
            System.out.println("FALHOU: personagem derrotado conseguiu atacar!");
        }
    }
    public static void main(String[] args) {

        testDeadCharacterCannotAttack();
        testDeadCharacterCannotReceiveDamage();
        testDeadCharacterCanBeHealed();
        testHealthLimits();


    }

    private static void testDeadCharacterCanBeHealed() {
    }

    public static void testDeadCharacterCannotReceiveDamage() {

        System.out.println("\n=== TESTE: PERSONAGEM DERROTADO NÃO RECEBE DANO ===");

        Archer archer = new Archer("Legolas");

        // Derrotando o personagem
        archer.takeDamage(archer.getHp());

        System.out.println("HP após derrota: " + archer.getHp());

        // Tentando causar mais dano
        archer.takeDamage(50);

        System.out.println("HP após novo dano: " + archer.getHp());

        // Verificando resultado
        if (archer.getHp() == 0) {
            System.out.println("PASSOU: personagem derrotado não recebeu dano adicional!");
        } else {
            System.out.println("FALHOU: personagem derrotado recebeu dano!");
        }
    }
    public static void testHealthLimits() {

        System.out.println("\n=== TESTE: LIMITES DE HP ===");

        Archer archer = new Archer("Legolas");

        // Teste 1: HP não pode ultrapassar o máximo
        archer.heal(1000);

        System.out.println("HP após cura excessiva: " + archer.getHp());

        if (archer.getHp() == 150) {
            System.out.println("PASSOU: HP não ultrapassou o máximo!");
        } else {
            System.out.println("FALHOU: HP ultrapassou o máximo!");
        }

        // Teste 2: HP não pode ficar negativo
        archer.takeDamage(1000);

        System.out.println("HP após dano excessivo: " + archer.getHp());

        if (archer.getHp() == 0) {
            System.out.println("PASSOU: HP não ficou negativo!");
        } else {
            System.out.println("FALHOU: HP ficou negativo!");
        }
    }

}


