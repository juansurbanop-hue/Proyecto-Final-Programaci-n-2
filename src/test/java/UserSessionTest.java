import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.creacional.singleton.UserSession;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UserSessionTest {

    private UserSession session;
    private Usuario usuario;
    private Usuario admin;

    @BeforeEach
    void setUp() {
        session = UserSession.obtenerInstancia();
        session.reiniciar();
        usuario = new Usuario("U001", "Ana", "ana@mail.com", "300", "TARJETA", "USUARIO", "clave");
        admin = new Usuario("U002", "Admin", "admin@mail.com", "300", "TARJETA", "ADMIN", "admin");
    }

    @Test
    void testSingleton() {
        UserSession s2 = UserSession.obtenerInstancia();
        assertSame(session, s2);
    }

    @Test
    void testLoginExitoso() {
        boolean resultado = session.login(usuario);
        assertTrue(resultado);
        assertTrue(session.estaAutenticado());
    }

    @Test
    void testLoginNulo() {
        boolean resultado = session.login(null);
        assertFalse(resultado);
    }

    @Test
    void testLogout() {
        session.login(usuario);
        session.logout();
        assertFalse(session.estaAutenticado());
    }

    @Test
    void testEsAdministrador() {
        session.login(admin);
        assertTrue(session.esAdministrador());
    }

    @Test
    void testNoEsAdministrador() {
        session.login(usuario);
        assertFalse(session.esAdministrador());
    }

    @Test
    void testObtenerUsuarioActual() {
        session.login(usuario);
        assertNotNull(session.obtenerUsuarioActual());
        assertEquals("Ana", session.obtenerUsuarioActual().getNombre());
    }

    @Test
    void testSinSesionActiva() {
        assertFalse(session.estaAutenticado());
        assertNull(session.obtenerUsuarioActual());
    }
}