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
        // Entrada: 3 séries, 10 repetições, 50 kg de carga
        Exercicio exercicio = new Exercicio("Supino", 3, 10, 50.0);

        double volumeCalculado = exercicio.calcularVolume();

        // Esperado: 3 * 10 * 50 = 1500
        assertEquals(1500.0, volumeCalculado, 0.001,
                "O volume calculado deve ser 1500");
    }

    @Test
    public void testCalcularVolume_CargaZero() {
        // Volume deve ser zero quando a carga é zero
        Exercicio exercicio = new Exercicio("Agachamento", 4, 12, 0.0);

        assertEquals(0.0, exercicio.calcularVolume(), 0.001,
                "Volume deve ser 0 quando a carga é zero");
    }

    @Test
    public void testCalcularVolume_UmaSerieumaRep() {
        // Volume mínimo possível com carga
        Exercicio exercicio = new Exercicio("Rosca", 1, 1, 10.0);

        assertEquals(10.0, exercicio.calcularVolume(), 0.001,
                "Volume de 1x1x10 deve ser 10");
    }

    @Test
    public void testGetNome() {
        Exercicio exercicio = new Exercicio("Leg Press", 3, 10, 100.0);
        assertEquals("Leg Press", exercicio.getNome());
    }

    @Test
    public void testSetCarga_AtualizaVolume() {
        // Ao trocar a carga, o volume recalculado deve refletir a mudança
        Exercicio exercicio = new Exercicio("Remada", 3, 10, 40.0);
        exercicio.setCarga(50.0);

        // 3 * 10 * 50 = 1500
        assertEquals(1500.0, exercicio.calcularVolume(), 0.001,
                "Volume deve ser recalculado com a nova carga");
    }
}
