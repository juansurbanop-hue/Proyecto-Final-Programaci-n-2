import com.proyecto.model.usuario.Usuario;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class UsuarioTest {

    private Usuario usuario;

    @BeforeEach
    void setUp() {
        usuario = new Usuario("U001", "Ana García", "ana@mail.com", "3001234567", "TARJETA", "USUARIO", "clave1234");
    }

    @Test
    void testCrearUsuario() {
        assertNotNull(usuario);
        assertEquals("U001", usuario.getIdUsuario());
        assertEquals("Ana García", usuario.getNombre());
        assertEquals("ana@mail.com", usuario.getCorreo());
        assertEquals("USUARIO", usuario.getRol());
    }

    @Test
    void testGetNombre() {
        assertEquals("Ana García", usuario.getNombre());
    }

    @Test
    void testGetCorreo() {
        assertEquals("ana@mail.com", usuario.getCorreo());
    }

    @Test
    void testGetRol() {
        assertEquals("USUARIO", usuario.getRol());
    }

    @Test
    void testSetNombre() {
        usuario.setNombre("Ana López");
        assertEquals("Ana López", usuario.getNombre());
    }

    @Test
    void testSetCorreo() {
        usuario.setCorreo("analopez@mail.com");
        assertEquals("analopez@mail.com", usuario.getCorreo());
    }

    @Test
    void testRolAdmin() {
        Usuario admin = new Usuario("U002", "Admin", "admin@mail.com", "3009999999", "TARJETA", "ADMIN", "admin123");
        assertEquals("ADMIN", admin.getRol());
    }
}