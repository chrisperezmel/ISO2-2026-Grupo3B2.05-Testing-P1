import static org.junit.jupiter.api.Assertions.*;

import esi.uclm.iso2.aparcamiento.Principal;
import esi.uclm.iso2.aparcamiento.excepciones.FormatoFechaException;
import esi.uclm.iso2.aparcamiento.ui.IUConsola;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import java.time.LocalDateTime;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class ConsolaYPrincipalTest {

    private final InputStream originalIn = System.in;
    private final PrintStream originalOut = System.out;

    @AfterEach
    void restaurarFlujos() {
        System.setIn(originalIn);
        System.setOut(originalOut);
    }

    @Test
    void leerFechaHoraValidaYMostrarMensajes() throws Exception {
        String entradaSimulada = "01/12/2026 10:00\n";
        System.setIn(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8)));

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida, true, StandardCharsets.UTF_8));

        IUConsola consola = new IUConsola();
        LocalDateTime fecha = consola.leerFechaHora("Entrada");
        consola.mostrarCoste(20.0);
        consola.mostrarError("Mensaje de prueba");

        assertEquals(LocalDateTime.of(2026, 12, 1, 10, 0), fecha);
        String textoSalida = salida.toString(StandardCharsets.UTF_8);
        assertTrue(textoSalida.contains("Entrada (dd/MM/yyyy HH:mm)"));
        assertTrue(textoSalida.contains("Coste total:"));
        assertTrue(textoSalida.contains("Error: Mensaje de prueba"));
    }

    @Test
    void leerFechaHoraInvalidaLanzaFormatoFechaException() {
        String entradaSimulada = "fecha-no-valida\n";
        System.setIn(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8)));

        IUConsola consola = new IUConsola();
        assertThrows(FormatoFechaException.class, () -> consola.leerFechaHora("Entrada"));
    }

    @Test
    void principalEjecutaFlujoCompletoConEntradasValidas() {
        String entradaSimulada = "01/12/2026 10:00\n01/12/2026 11:00\n";
        System.setIn(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8)));

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida, true, StandardCharsets.UTF_8));

        Principal.main(new String[]{});

        String textoSalida = salida.toString(StandardCharsets.UTF_8);
        assertTrue(textoSalida.contains("Coste total:"));
    }

    @Test
    void principalCapturaFormatoFechaOHorasIncoherentes() {
        String entradaSimulada = "mal-formato\n";
        System.setIn(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8)));

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida, true, StandardCharsets.UTF_8));

        Principal.main(new String[]{});

        String textoSalida = salida.toString(StandardCharsets.UTF_8);
        assertTrue(textoSalida.contains("Error:"));
    }

    @Test
    void principalCapturaHorasIncoherentesException() {
        String entradaSimulada = "01/12/2026 12:00\n01/12/2026 10:00\n";
        System.setIn(new ByteArrayInputStream(entradaSimulada.getBytes(StandardCharsets.UTF_8)));

        ByteArrayOutputStream salida = new ByteArrayOutputStream();
        System.setOut(new PrintStream(salida, true, StandardCharsets.UTF_8));

        Principal.main(new String[]{});

        String textoSalida = salida.toString(StandardCharsets.UTF_8);
        assertTrue(textoSalida.contains("Error:"));
    }
}
