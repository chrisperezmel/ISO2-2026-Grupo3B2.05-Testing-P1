import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class ExcepcionesTest {

    @Test
    void excepcionesPersonalizadasSeInstancianCorrectamente() {
        assertNotNull(new ValorNuloException());
        assertNotNull(new HorasIncoherentesException());
        assertNotNull(new FormatoFechaException());
    }
}
