package service;

import model.Treino;
import java.util.ArrayList;
import java.util.List;

/**
 * Contém as regras de negócio para gerenciamento de treinos.
 * Responsável por armazenar e manipular a lista de treinos.
 */
public class TreinoService {

    private List<Treino> listaTreinos;

    public TreinoService() {
        this.listaTreinos = new ArrayList<>();
    }

    /**
     * Adiciona um treino à lista.
     */
    public void adicionarTreino(Treino t) {
        listaTreinos.add(t);
    }

    /**
     * Remove um treino da lista pelo nome.
     */
    public void removerTreino(String nome) {
        listaTreinos.removeIf(t -> t.getNome().equalsIgnoreCase(nome));
    }

    /**
     * Retorna a lista completa de treinos.
     */
    public List<Treino> listarTreinos() {
        return new ArrayList<>(listaTreinos);
    }

    /**
     * Busca um treino pelo nome. Retorna null se não encontrado.
     */
    public Treino buscarTreinoPorNome(String nome) {
        for (Treino t : listaTreinos) {
            if (t.getNome().equalsIgnoreCase(nome)) {
                return t;
            }
        }
        return null;
    }
}
