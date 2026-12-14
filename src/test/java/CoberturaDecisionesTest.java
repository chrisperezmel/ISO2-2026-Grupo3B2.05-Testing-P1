import static org.junit.jupiter.api.Assertions.*;

import esi.uclm.iso2.aparcamiento.dominio.CalculadoraTarifa;
import esi.uclm.iso2.aparcamiento.excepciones.HorasIncoherentesException;
import esi.uclm.iso2.aparcamiento.excepciones.ValorNuloException;
import java.time.LocalDateTime;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class CoberturaDecisionesTest {

    private CalculadoraTarifa calculadora;
    private LocalDateTime base;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifa();
        base = LocalDateTime.of(2026, 12, 1, 10, 0);
    }

    @Test
    void cp1DecisionEntradaNulaVerdadera() {
        assertThrows(ValorNuloException.class, () -> calculadora.calcularTarifa(null, base));
    }

    @Test
    void cp2DecisionSalidaAnteriorAEntradaVerdadera() {
        assertThrows(HorasIncoherentesException.class,
                () -> calculadora.calcularTarifa(base, base.minusMinutes(1)));
    }

    @Test
    void cp3DecisionRestoMenorOIgualGratis() throws Exception {
        assertEquals(0.0, calculadora.calcularTarifa(base, base.plusMinutes(30)), 1e-6);
    }

    @Test
    void cp4DecisionTopeDiarioSuperado() throws Exception {
        assertEquals(20.0, calculadora.calcularTarifa(base, base.plusMinutes(431)), 1e-6);
    }

    @Test
    void cp5DecisionRecursionMultidiaYRestoConCobro() throws Exception {
        assertEquals(20.05, calculadora.calcularTarifa(base, base.plusMinutes(1441)), 1e-6);
    }
}
