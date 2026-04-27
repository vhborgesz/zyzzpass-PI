package model;

/**
 * Representa um exercício dentro de um treino.
 * Contém os dados básicos e o cálculo de volume individual.
 */
public class Exercicio {

    private String nome;
    private int series;
    private int repeticoes;
    private double carga;

    public Exercicio(String nome, int series, int repeticoes, double carga) {
        this.nome = nome;
        this.series = series;
        this.repeticoes = repeticoes;
        this.carga = carga;
    }

    /**
     * Calcula o volume do exercício: séries × repetições × carga.
     */
    public double calcularVolume() {
        return series * repeticoes * carga;
    }

    // --- Getters e Setters ---

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getSeries() {
        return series;
    }

    public void setSeries(int series) {
        this.series = series;
    }

    public int getRepeticoes() {
        return repeticoes;
    }

    public void setRepeticoes(int repeticoes) {
        this.repeticoes = repeticoes;
    }

    public double getCarga() {
        return carga;
    }

    public void setCarga(double carga) {
        this.carga = carga;
    }

    @Override
    public String toString() {
        return String.format("Exercicio{nome='%s', series=%d, repeticoes=%d, carga=%.1f, volume=%.1f}",
                nome, series, repeticoes, carga, calcularVolume());
    }
}
