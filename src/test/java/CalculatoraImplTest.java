import br.com.exemplo.calculadora.CalculatoraImpl;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculatoraImplTest {

    @Test
    void testCalcularAdicao() {
        assertEquals(5.0, CalculatoraImpl.calcular("+", 2.0, 3.0));
    }

    @Test
    void testCalcularSubtracao() {
        assertEquals(-1.0, CalculatoraImpl.calcular("-", 2.0, 3.0));
    }

    @Test
    void testCalcularMultiplicacao() {
        assertEquals(6.0, CalculatoraImpl.calcular("*", 2.0, 3.0));
    }

    @Test
    void testCalcularDivisao() {
        assertEquals(2.0, CalculatoraImpl.calcular("/", 4.0, 2.0));
    }

    @Test
    void testCalcularDivisaoPorZero() {
        assertThrows(IllegalArgumentException.class, () -> {
            CalculatoraImpl.calcular("/", 4.0, 0.0);
        });
    }
}
