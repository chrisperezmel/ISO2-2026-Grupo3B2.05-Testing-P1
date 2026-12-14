import static org.junit.jupiter.api.Assertions.*;

import esi.uclm.iso2.aparcamiento.excepciones.FormatoFechaException;
import esi.uclm.iso2.aparcamiento.excepciones.HorasIncoherentesException;
import esi.uclm.iso2.aparcamiento.excepciones.ValorNuloException;
import org.junit.jupiter.api.Test;

class ExcepcionesTest {

    @Test
    void excepcionesPersonalizadasSeInstancianCorrectamente() {
        assertNotNull(new ValorNuloException());
        assertNotNull(new HorasIncoherentesException());
        assertNotNull(new FormatoFechaException());
    }
}
