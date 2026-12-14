import static org.junit.jupiter.api.Assertions.*;

import esi.uclm.iso2.aparcamiento.dominio.CalculadoraTarifa;
import esi.uclm.iso2.aparcamiento.excepciones.HorasIncoherentesException;
import esi.uclm.iso2.aparcamiento.excepciones.ValorNuloException;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EachUseTest {

    private CalculadoraTarifa calculadora;
    private LocalDateTime base;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifa();
        base = LocalDateTime.of(2026, 12, 1, 10, 0);
    }

    @Test
    void cp01EntradaYSalidaNulas() {
        assertThrows(ValorNuloException.class, () -> calculadora.calcularTarifa(null, null));
    }

    @Test
    void cp02DuracionMenos1Minuto() {
        assertThrows(HorasIncoherentesException.class,
                () -> calculadora.calcularTarifa(base, base.minusMinutes(1)));
    }

    @Test
    void cp03Acp06DuracionesGratuitasHasta30Min() throws Exception {
        assertEquals(0.0, calculadora.calcularTarifa(base, base), 1e-6);
        assertEquals(0.0, calculadora.calcularTarifa(base, base.plusMinutes(1)), 1e-6);
        assertEquals(0.0, calculadora.calcularTarifa(base, base.plusMinutes(29)), 1e-6);
        assertEquals(0.0, calculadora.calcularTarifa(base, base.plusMinutes(30)), 1e-6);
    }

    @Test
    void cp07ACp09DuracionesEntre31Y430Min() throws Exception {
        assertEquals(0.05, calculadora.calcularTarifa(base, base.plusMinutes(31)), 1e-6);
        assertEquals(19.95, calculadora.calcularTarifa(base, base.plusMinutes(429)), 1e-6);
        assertEquals(20.0, calculadora.calcularTarifa(base, base.plusMinutes(430)), 1e-6);
    }

    @Test
    void cp10ACp12DuracionesEntre431Y1440Min() throws Exception {
        assertEquals(20.0, calculadora.calcularTarifa(base, base.plusMinutes(431)), 1e-6);
        assertEquals(20.0, calculadora.calcularTarifa(base, base.plusMinutes(1439)), 1e-6);
        assertEquals(20.0, calculadora.calcularTarifa(base, base.plusMinutes(1440)), 1e-6);
    }

    @Test
    void cp13ACp17DuracionesMultidiaYConjetura9999() throws Exception {
        assertEquals(20.05, calculadora.calcularTarifa(base, base.plusMinutes(1441)), 1e-6);
        assertEquals(39.95, calculadora.calcularTarifa(base, base.plusMinutes(1839)), 1e-6);
        assertEquals(40.0, calculadora.calcularTarifa(base, base.plusMinutes(1840)), 1e-6);
        assertEquals(40.0, calculadora.calcularTarifa(base, base.plusMinutes(1841)), 1e-6);
        assertEquals(140.0, calculadora.calcularTarifa(base, base.plusMinutes(9999)), 1e-6);
    }
}
