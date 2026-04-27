package test;

import model.Exercicio;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Testes unitários da classe Exercicio.
 * Valida o cálculo de volume com JUnit 5.
 */
public class ExercicioTest {

    @Test
    public void testCalcularVolume_ResultadoEsperado() {
        Exercicio exercicio = new Exercicio("Supino", 3, 10, 50.0);
        // 3 * 10 * 50 = 1500
        assertEquals(1500.0, exercicio.calcularVolume(), 0.001);
    }

    @Test
    public void testCalcularVolume_CargaZero() {
        Exercicio exercicio = new Exercicio("Agachamento", 4, 12, 0.0);
        assertEquals(0.0, exercicio.calcularVolume(), 0.001);
    }

    @Test
    public void testCalcularVolume_UmaSerieUmaRep() {
        Exercicio exercicio = new Exercicio("Rosca", 1, 1, 10.0);
        assertEquals(10.0, exercicio.calcularVolume(), 0.001);
    }

    @Test
    public void testGetNome() {
        Exercicio exercicio = new Exercicio("Leg Press", 3, 10, 100.0);
        assertEquals("Leg Press", exercicio.getNome());
    }

    @Test
    public void testSetCarga_AtualizaVolume() {
        Exercicio exercicio = new Exercicio("Remada", 3, 10, 40.0);
        exercicio.setCarga(50.0);
        // 3 * 10 * 50 = 1500
        assertEquals(1500.0, exercicio.calcularVolume(), 0.001);
    }
}
