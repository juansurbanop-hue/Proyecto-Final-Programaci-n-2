import com.proyecto.model.usuario.Usuario;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class GestorDatosTest {

    private GestorDatos gd;

    @BeforeEach
    void setUp() {
        gd = GestorDatos.getInstance();

        gd.getUsuarios().clear();
        gd.getEventos().clear();
        gd.getRecintos().clear();
    }

    @Test
    void testSingleton() {
        GestorDatos gd2 = GestorDatos.getInstance();
        assertSame(gd, gd2);
    }

    @Test
    void testAgregarUsuario() {
        Usuario u = new Usuario("U001", "Ana", "ana@mail.com", "300", "TARJETA", "USUARIO", "clave");
        gd.agregarUsuario(u);
        assertEquals(1, gd.getUsuarios().size());
    }

    @Test
    void testBuscarUsuarioPorId() {
        Usuario u = new Usuario("U001", "Ana", "ana@mail.com", "300", "TARJETA", "USUARIO", "clave");
        gd.agregarUsuario(u);
        assertTrue(gd.buscarUsuarioPorCorreo("ana@mail.com").isPresent());
    }

    @Test
    void testBuscarUsuarioInexistente() {
        assertFalse(gd.buscarUsuarioPorCorreo("xx@mail.com").isPresent());
    }

    @Test
    void testAgregarRecinto() {
        Recinto r = new Recinto("R001", "Estadio", "Av. 1", "Armenia", new ArrayList<>());
        gd.agregarRecinto(r);
        assertEquals(1, gd.getRecintos().size());
    }

    @Test
    void testGetInstanciaNoNula() {
        assertNotNull(GestorDatos.getInstance());
    }
}
