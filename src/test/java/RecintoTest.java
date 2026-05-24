import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.model.ubicacion.Zona;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RecintoTest {

    private Recinto recinto;
    private Zona zona;

    @BeforeEach
    void setUp() {
        recinto = new Recinto("R001", "Estadio Centenario", "Av. Centenario #45", "Armenia", new java.util.ArrayList<>());
        zona = new Zona("Z001", "VIP", 12, 350000, new java.util.ArrayList<>(), new Tarifa());
    }

    @Test
    void testCrearRecinto() {
        assertNotNull(recinto);
        assertEquals("R001", recinto.getIdRecinto());
        assertEquals("Estadio Centenario", recinto.getNombre());
        assertEquals("Armenia", recinto.getCiudad());
    }

    @Test
    void testAgregarZona() {
        recinto.agregarZona(zona);
        assertEquals(1, recinto.getConjuntoZonas().size());
    }

    @Test
    void testEliminarZona() {
        recinto.agregarZona(zona);
        recinto.eliminarZona("Z001");
        assertEquals(0, recinto.getConjuntoZonas().size());
    }
}