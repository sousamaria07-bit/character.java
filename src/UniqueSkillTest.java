
import java.util.ArrayList;
import java.util.List;

public class UniqueSkillTest {

    public static void main(String[] args) {

        Healer healer = new Healer("Clerigo");

        List<Enemy> enemies = new ArrayList<>();
        List<Hero> allies = new ArrayList<>();

        int passed = 0;
        int failed = 0;

        System.out.println("===== TESTE: HEALER =====");

        // TESTE 1: Primeira utilização
        System.out.println("\nTeste 1 - Primeira utilização");

        healer.divineLight(enemies, allies);

        if (healer.isDivineLightUsed()) {
            System.out.println("[PASSOU] Habilidade utilizada.");
            passed++;
        } else {
            System.out.println("[FALHOU] Habilidade não foi registrada.");
            failed++;
        }

        // TESTE 2: Segunda utilização
        System.out.println("\nTeste 2 - Bloqueio da segunda utilização");

        healer.divineLight(enemies, allies);

        if (healer.isDivineLightUsed()) {
            System.out.println("[PASSOU] Habilidade continua bloqueada.");
            passed++;
        } else {
            System.out.println("[FALHOU] Controle de utilização incorreto.");
            failed++;
        }

        // TESTE 3: Reinicialização
        System.out.println("\nTeste 3 - Novo combate");

        healer.resetHealer();

        if (!healer.isDivineLightUsed()) {
            System.out.println("[PASSOU] Habilidade liberada para novo combate.");
            passed++;
        } else {
            System.out.println("[FALHOU] Habilidade continua bloqueada.");
            failed++;
        }

        // RESULTADO FINAL
        System.out.println("\n===== RESULTADO FINAL =====");
        System.out.println("Testes aprovados: " + passed);
        System.out.println("Testes reprovados: " + failed);

        if (failed == 0) {
            System.out.println("TODOS OS TESTES PASSARAM!");
        } else {
            System.out.println("EXISTEM TESTES COM FALHAS!");
        }
    }
}
