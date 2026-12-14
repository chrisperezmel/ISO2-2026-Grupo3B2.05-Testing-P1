import static org.junit.jupiter.api.Assertions.*;

import esi.uclm.iso2.aparcamiento.dominio.CalculadoraTarifa;
import esi.uclm.iso2.aparcamiento.excepciones.HorasIncoherentesException;
import esi.uclm.iso2.aparcamiento.excepciones.ValorNuloException;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class PairwiseTest {

    private CalculadoraTarifa calculadora;
    private LocalDateTime base;

    record FilaPairwise(String caso, boolean entradaValida, boolean salidaValida,
                          long minutos, String resultadoEsperado) {}

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifa();
        base = LocalDateTime.of(2026, 12, 1, 10, 0);
    }

    static Stream<FilaPairwise> casosDesdeCsv() throws Exception {
        InputStream is = PairwiseTest.class.getClassLoader()
                .getResourceAsStream("casos/pairwise.csv");
        assertNotNull(is, "No se encontró casos/pairwise.csv en test resources");

        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(is, StandardCharsets.UTF_8))) {
            return br.lines()
                    .skip(1)
                    .filter(linea -> !linea.isBlank())
                    .map(linea -> linea.split(","))
                    .map(cols -> new FilaPairwise(
                            cols[0].trim(),
                            Boolean.parseBoolean(cols[1].trim()),
                            Boolean.parseBoolean(cols[2].trim()),
                            Long.parseLong(cols[3].trim()),
                            cols[4].trim()))
                    .toList()
                    .stream();
        }
    }

    @ParameterizedTest(name = "{0}")
    @MethodSource("casosDesdeCsv")
    void evaluarCasoPairwise(FilaPairwise fila) throws Exception {
        LocalDateTime entrada = fila.entradaValida() ? base : null;
        LocalDateTime salida = fila.salidaValida() ? base.plusMinutes(fila.minutos()) : null;

        switch (fila.resultadoEsperado()) {
            case "ValorNuloException" ->
                    assertThrows(ValorNuloException.class,
                            () -> calculadora.calcularTarifa(entrada, salida));
            case "HorasIncoherentesException" ->
                    assertThrows(HorasIncoherentesException.class,
                            () -> calculadora.calcularTarifa(entrada, salida));
            default -> {
                double esperado = Double.parseDouble(fila.resultadoEsperado());
                assertEquals(esperado, calculadora.calcularTarifa(entrada, salida), 1e-6);
            }
        }
    }
}
