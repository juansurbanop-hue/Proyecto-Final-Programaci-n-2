import com.proyecto.model.pago.EstadoPago;
import com.proyecto.model.pago.Pago;
import com.proyecto.patron.comportamental.strategy.IEstrategiaPago;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

class PagoTest {

    private Pago pago;

    @BeforeEach
    void setUp() {
        IEstrategiaPago estrategia = new com.proyecto.patron.comportamental.strategy.PagoEfectivoStrategy(
                "REF001", "Efecty", new Date(), 150000
        );
        pago = new Pago("P001", 150000, new Date(), EstadoPago.PENDIENTE, estrategia);
    }

    @Test
    void testCrearPago() {
        assertNotNull(pago);
        assertEquals("P001", pago.getIdPago());
        assertEquals(150000, pago.getMonto());
        assertEquals(EstadoPago.PENDIENTE, pago.getEstado());
    }

    @Test
    void testProcesarPago() {
        boolean resultado = pago.procesarPago();
        assertTrue(resultado);
    }

    @Test
    void testProcesarReembolso() {
        pago.procesarPago();
        boolean resultado = pago.procesarReembolso();
        assertTrue(resultado);
        assertEquals(EstadoPago.REEMBOLSADO, pago.getEstado());
    }

    @Test
    void testGetMonto() {
        assertEquals(150000, pago.getMonto());
    }
}