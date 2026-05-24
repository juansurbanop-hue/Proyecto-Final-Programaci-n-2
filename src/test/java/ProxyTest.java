import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.UserSession;
import com.proyecto.patron.estructural.proxy.GestionEventosProxy;
import com.proyecto.patron.estructural.proxy.IGestionEventos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.HashMap;
import java.util.Map;

class ProxyTest {

    private IGestionEventos proxy;
    private UserSession session;

    @BeforeEach
    void setUp() {
        session = UserSession.obtenerInstancia();
        session.reiniciar();
        proxy = new GestionEventosProxy();
    }

    @Test
    void testCrearEventoSinSesion() {
        Map<String, String> datos = new HashMap<>();
        datos.put("nombre", "Concierto Test");
        assertNull(proxy.crearEvento(datos));
    }

    @Test
    void testCrearEventoUsuarioNormal() {
        Usuario usuario = new Usuario("U001", "Ana", "ana@mail.com", "300", "TARJETA", "USUARIO", "clave");
        session.login(usuario);
        Map<String, String> datos = new HashMap<>();
        datos.put("nombre", "Concierto Test");
        assertNull(proxy.crearEvento(datos));
    }

    @Test
    void testCrearEventoAdmin() {
        Usuario admin = new Usuario("U002", "Admin", "admin@mail.com", "300", "TARJETA", "ADMIN", "admin");
        session.login(admin);
        Map<String, String> datos = new HashMap<>();
        datos.put("nombre", "Concierto Test");
        datos.put("descripcion", "Test");
        datos.put("ciudad", "Armenia");
        datos.put("tipo", "CONCIERTO");
        assertNotNull(proxy.crearEvento(datos));
    }

    @Test
    void testEliminarEventoSinPermiso() {
        assertFalse(proxy.eliminarEvento("E001"));
    }

    @Test
    void testPublicarEventoSinPermiso() {
        assertFalse(proxy.publicarEvento("E001"));
    }
}
