import com.proyecto.model.incidencia.Incidencia;
import com.proyecto.model.incidencia.TipoIncidencia;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

class IncidenciaTest {

    private Incidencia incidencia;

    @BeforeEach
    void setUp() {
        incidencia = new Incidencia();
        incidencia.setTipo(TipoIncidencia.ERRORPAGO);
        incidencia.setDescripcion("Error en pago con tarjeta");
        incidencia.setFecha(new Date());
    }

    @Test
    void testCrearIncidencia() {
        assertNotNull(incidencia);
        assertEquals(TipoIncidencia.ERRORPAGO, incidencia.getTipo());
        assertEquals("Error en pago con tarjeta", incidencia.getDescripcion());
    }

    @Test
    void testSetTipo() {
        incidencia.setTipo(TipoIncidencia.DOBLECOMPRA);
        assertEquals(TipoIncidencia.DOBLECOMPRA, incidencia.getTipo());
    }

    @Test
    void testFechaNoNula() {
        assertNotNull(incidencia.getFecha());
    }
}