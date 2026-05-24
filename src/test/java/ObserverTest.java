import com.proyecto.model.usuario.Usuario;
import com.proyecto.model.usuario.Administrador;
import com.proyecto.patron.comportamental.observer.AdminObserver;
import com.proyecto.patron.comportamental.observer.UsuarioObserver;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ObserverTest {

    private UsuarioObserver usuarioObserver;
    private AdminObserver adminObserver;
    private Usuario usuario;
    private Administrador admin;

    @BeforeEach
    void setUp() {
        usuario = new Usuario("U001", "Ana", "ana@mail.com", "300", "TARJETA", "USUARIO", "clave");
        admin = new Administrador();
        admin.setIdAdministrador("A001");
        admin.setNombre("Admin");
        admin.setCorreoElectronico("admin@mail.com");
        admin.setCodigoEmpleado("EMP001");

        usuarioObserver = new UsuarioObserver(usuario);
        adminObserver = new AdminObserver(admin);
    }

    @Test
    void testUsuarioObserverNoNulo() {
        assertNotNull(usuarioObserver);
    }

    @Test
    void testAdminObserverNoNulo() {
        assertNotNull(adminObserver);
    }

    @Test
    void testGetUsuario() {
        assertEquals(usuario, usuarioObserver.getUsuario());
    }

    @Test
    void testGetAdmin() {
        assertEquals(admin, adminObserver.getAdministrador());
    }
}