package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Representa um treino composto por uma lista de exercícios.
 * Responsável apenas pelos dados e cálculos relacionados ao treino.
 */
public class Treino {

    private String nome;
    private String data;
    private List<Exercicio> exercicios;

    public Treino(String nome, String data) {
        this.nome = nome;
        this.data = data;
        this.exercicios = new ArrayList<>();
    }

    /**
     * Adiciona um exercício à lista do treino.
     */
    public void adicionarExercicio(Exercicio e) {
        exercicios.add(e);
    }

    /**
     * Remove um exercício da lista do treino.
     */
    public void removerExercicio(Exercicio e) {
        exercicios.remove(e);
    }

    /**
     * Calcula o volume total somando o volume de cada exercício.
     */
    public double calcularVolumeTotal() {
        double total = 0;
        for (Exercicio e : exercicios) {
            total += e.calcularVolume();
        }
        return total;
    }

    // --- Getters e Setters ---

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public List<Exercicio> getExercicios() {
        return exercicios;
    }

    public void setExercicios(List<Exercicio> exercicios) {
        this.exercicios = exercicios;
    }

    @Override
    public String toString() {
        return String.format("Treino{nome='%s', data='%s', exercicios=%d, volumeTotal=%.1f}",
                nome, data, exercicios.size(), calcularVolumeTotal());
    }
}
