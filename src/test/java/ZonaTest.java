import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.model.ubicacion.Zona;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ZonaTest {

    private Zona zona;

    @BeforeEach
    void setUp() {
        zona = new Zona("Z001", "VIP", 12, 350000, new java.util.ArrayList<>(), new Tarifa());
    }

    @Test
    void testCrearZona() {
        assertNotNull(zona);
        assertEquals("Z001", zona.getIdZona());
        assertEquals("VIP", zona.getNombre());
        assertEquals(12, zona.getCapacidad());
        assertEquals(350000, zona.getPrecioBase());
    }

    @Test
    void testDefinirPrecioZona() {
        zona.definirPrecioZona(400000);
        assertEquals(400000, zona.getPrecioBase());
    }

    @Test
    void testAgregarAsiento() {
        Asiento asiento = new Asiento("A001", "A", 1, EstadoAsiento.DISPONIBLE, zona);
        zona.getConfiguracionAsientos().add(asiento);
        assertEquals(1, zona.getConfiguracionAsientos().size());
    }
}