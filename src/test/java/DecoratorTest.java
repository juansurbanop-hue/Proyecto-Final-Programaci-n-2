import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.model.ubicacion.Tarifa;
import com.proyecto.model.ubicacion.EstadoAsiento;
import com.proyecto.patron.estructural.decorator.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;

class DecoratorTest {

    private IEntradaDecorator entrada;
    private Zona zona;

    @BeforeEach
    void setUp() {
        zona = new Zona("Z001", "VIP", 12, 200000, new ArrayList<>(), new Tarifa());
        entrada = new Entrada("E001", zona, new Asiento(), new Compra(), 200000, null );
    }

    @Test
    void testPrecioBase() {
        assertEquals(200000, entrada.getPrecio());
    }

    @Test
    void testVIPDecorator() {
        IEntradaDecorator entradaVIP = new VIPDecorator(entrada, 50000, "Palco Norte");
        assertEquals(250000, entradaVIP.getPrecio());
        assertTrue(entradaVIP.getDescripcion().contains("VIP"));
    }

    @Test
    void testSeguroDecorator() {
        IEntradaDecorator entradaSeguro = new SeguroDecorator(entrada, 15000, "Total", "Sura");
        assertEquals(215000, entradaSeguro.getPrecio());
        assertTrue(entradaSeguro.getDescripcion().contains("Seguro"));
    }

    @Test
    void testMerchandisingDecorator() {
        IEntradaDecorator entradaMerchan = new MerchandisingDecorator(entrada, 30000, "Camiseta", 1);
        assertEquals(230000, entradaMerchan.getPrecio());
        assertTrue(entradaMerchan.getDescripcion().contains("Merchandising"));
    }

    @Test
    void testParqueaderoDecorator() {
        IEntradaDecorator entradaParq = new ParqueaderoDecorator(entrada, 20000, "ABC123", "Carro");
        assertEquals(220000, entradaParq.getPrecio());
        assertTrue(entradaParq.getDescripcion().contains("Parqueadero"));
    }

    @Test
    void testDecoradorCombinado() {
        IEntradaDecorator entradaVIP = new VIPDecorator(entrada, 50000, "Palco");
        IEntradaDecorator entradaConSeguro = new SeguroDecorator(entradaVIP, 15000, "Total", "Sura");
        assertEquals(265000, entradaConSeguro.getPrecio());
    }
}
