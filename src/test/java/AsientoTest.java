import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.model.ubicacion.Zona;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AsientoTest {

    private Asiento asiento;
    private Zona zona;

    @BeforeEach
    void setUp() {
        zona = new Zona("Z001", "VIP", 12, 350000, new java.util.ArrayList<>(), new Tarifa());
        asiento = new Asiento("A001", "A", 1, EstadoAsiento.DISPONIBLE, zona);
    }

    @Test
    void testCrearAsiento() {
        assertNotNull(asiento);
        assertEquals("A001", asiento.getIdAsiento());
        assertEquals("A", asiento.getFila());
        assertEquals(1, asiento.getNumero());
        assertEquals(EstadoAsiento.DISPONIBLE, asiento.getEstado());
    }

    @Test
    void testReservarAsientoDisponible() {
        boolean resultado = asiento.reservarAsiento();
        assertTrue(resultado);
        assertEquals(EstadoAsiento.RESERVADO, asiento.getEstado());
    }

    @Test
    void testReservarAsientoYaReservado() {
        asiento.reservarAsiento();
        boolean resultado = asiento.reservarAsiento();
        assertFalse(resultado);
    }

    @Test
    void testLiberarAsientoReservado() {
        asiento.reservarAsiento();
        boolean resultado = asiento.liberarAsiento();
        assertTrue(resultado);
        assertEquals(EstadoAsiento.DISPONIBLE, asiento.getEstado());
    }

    @Test
    void testLiberarAsientoNoReservado() {
        boolean resultado = asiento.liberarAsiento();
        assertFalse(resultado);
    }

    @Test
    void testConsultarDisponibilidad() {
        assertTrue(asiento.consultarDisponibilidadAsiento());
        asiento.reservarAsiento();
        assertFalse(asiento.consultarDisponibilidadAsiento());
    }

    @Test
    void testCambiarEstado() {
        asiento.cambiarEstadoAsiento(EstadoAsiento.BLOQUEADO);
        assertEquals(EstadoAsiento.BLOQUEADO, asiento.getEstado());
    }
}
