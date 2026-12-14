import static org.junit.jupiter.api.Assertions.*;

import esi.uclm.iso2.aparcamiento.dominio.CalculadoraTarifa;
import esi.uclm.iso2.aparcamiento.excepciones.HorasIncoherentesException;
import esi.uclm.iso2.aparcamiento.excepciones.ValorNuloException;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class MCDCTest {

    private CalculadoraTarifa calculadora;
    private LocalDateTime base;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifa();
        base = LocalDateTime.of(2026, 12, 1, 10, 0);
    }

    @Test
    void cp1CondicionAEntradaNulaDeterminaD1() {
        assertThrows(ValorNuloException.class, () -> calculadora.calcularTarifa(null, base));
    }

    @Test
    void cp2CondicionBSalidaNulaDeterminaD1() {
        assertThrows(ValorNuloException.class, () -> calculadora.calcularTarifa(base, null));
    }

    @Test
    void cp3D1FalsaYD2Verdadera() {
        assertThrows(HorasIncoherentesException.class,
                () -> calculadora.calcularTarifa(base, base.minusMinutes(1)));
    }

    @Test
    void cp4D3VerdaderaD4VerdaderaD5Falsa() throws Exception {
        assertEquals(0.0, calculadora.calcularTarifa(base, base.plusMinutes(30)), 1e-6);
    }

    @Test
    void cp5D3VerdaderaD4VerdaderaD5VerdaderaD6Verdadera() throws Exception {
        assertEquals(20.0, calculadora.calcularTarifa(base, base.plusMinutes(431)), 1e-6);
    }

    @Test
    void cp6D3FalsaYRecursionConD4FalsaD5VerdaderaD6Falsa() throws Exception {
        assertEquals(20.05, calculadora.calcularTarifa(base, base.plusMinutes(1441)), 1e-6);
    }
}
