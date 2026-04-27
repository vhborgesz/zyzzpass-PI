package controller;

import model.Treino;
import service.TreinoService;
import java.util.List;

/**
 * Intermediário entre a camada principal e o serviço.
 * Delega as operações ao TreinoService, sem conter regras de negócio.
 */
public class TreinoController {

    private TreinoService treinoService;

    public TreinoController(TreinoService treinoService) {
        this.treinoService = treinoService;
    }

    public void adicionarTreino(Treino t) {
        treinoService.adicionarTreino(t);
    }

    public void removerTreino(String nome) {
        treinoService.removerTreino(nome);
    }

    public List<Treino> listarTreinos() {
        return treinoService.listarTreinos();
    }

    public Treino buscarTreinoPorNome(String nome) {
        return treinoService.buscarTreinoPorNome(nome);
    }
}
