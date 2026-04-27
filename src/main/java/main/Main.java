package main;

import controller.TreinoController;
import model.Exercicio;
import model.Treino;
import service.TreinoService;
import java.util.List;

/**
 * Classe principal do sistema ZyzzPass.
 * Realiza testes manuais das funcionalidades implementadas.
 */
public class Main {

    public static void main(String[] args) {

        TreinoService service = new TreinoService();
        TreinoController controller = new TreinoController(service);

        // --- Treino A ---
        Treino treinoA = new Treino("Treino A - Peito e Tríceps", "27/04/2025");
        treinoA.adicionarExercicio(new Exercicio("Supino Reto", 4, 10, 80.0));
        treinoA.adicionarExercicio(new Exercicio("Crucifixo", 3, 12, 14.0));
        treinoA.adicionarExercicio(new Exercicio("Tríceps Corda", 3, 15, 25.0));

        // --- Treino B ---
        Treino treinoB = new Treino("Treino B - Costas e Bíceps", "28/04/2025");
        treinoB.adicionarExercicio(new Exercicio("Puxada Frontal", 4, 10, 70.0));
        treinoB.adicionarExercicio(new Exercicio("Remada Curvada", 4, 8, 60.0));
        treinoB.adicionarExercicio(new Exercicio("Rosca Direta", 3, 12, 20.0));

        controller.adicionarTreino(treinoA);
        controller.adicionarTreino(treinoB);

        // --- Listar treinos ---
        System.out.println("========== ZYZZPASS - LISTA DE TREINOS ==========");
        List<Treino> treinos = controller.listarTreinos();
        for (Treino t : treinos) {
            System.out.println("\n>> " + t.getNome() + " | Data: " + t.getData());
            for (Exercicio e : t.getExercicios()) {
                System.out.println("   - " + e.getNome()
                        + " | Séries: " + e.getSeries()
                        + " | Reps: " + e.getRepeticoes()
                        + " | Carga: " + e.getCarga() + "kg"
                        + " | Volume: " + e.calcularVolume() + "kg");
            }
            System.out.printf("   Volume Total do Treino: %.1f kg%n", t.calcularVolumeTotal());
        }

        // --- Busca por nome ---
        System.out.println("\n========== BUSCA POR NOME ==========");
        Treino encontrado = controller.buscarTreinoPorNome("Treino B - Costas e Bíceps");
        if (encontrado != null) {
            System.out.println("Treino encontrado: " + encontrado.getNome());
        } else {
            System.out.println("Treino não encontrado.");
        }

        // --- Remoção ---
        System.out.println("\n========== REMOVENDO TREINO A ==========");
        controller.removerTreino("Treino A - Peito e Tríceps");
        System.out.println("Treinos restantes:");
        for (Treino t : controller.listarTreinos()) {
            System.out.println("   - " + t.getNome());
        }

        System.out.println("\n========== FIM DA EXECUÇÃO ==========");
    }
}
