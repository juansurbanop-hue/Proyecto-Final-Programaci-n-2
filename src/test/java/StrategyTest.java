import com.proyecto.patron.comportamental.strategy.IEstrategiaPago;
import com.proyecto.patron.comportamental.strategy.PagoEfectivoStrategy;
import com.proyecto.patron.comportamental.strategy.PagoTarjetaStrategy;
import com.proyecto.patron.comportamental.strategy.PagoTransferenciaStrategy;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.util.Date;

class StrategyTest {

    @Test
    void testPagoTarjetaValido() {
        IEstrategiaPago estrategia = new PagoTarjetaStrategy(
                "4532123456781234", "123", "12/27", "Visa"
        );
        assertTrue(estrategia.validarPago());
        assertTrue(estrategia.pagar(150000));
    }

    @Test
    void testPagoTarjetaInvalido() {
        IEstrategiaPago estrategia = new PagoTarjetaStrategy(
                "", "", "", "Visa"
        );
        assertFalse(estrategia.validarPago());
    }

    @Test
    void testPagoTransferenciaValido() {
        IEstrategiaPago estrategia = new PagoTransferenciaStrategy(
                "001234567", "Bancolombia", "Ahorros", "1234567890"
        );
        assertTrue(estrategia.validarPago());
        assertTrue(estrategia.pagar(200000));
    }

    @Test
    void testPagoEfectivoValido() {
        IEstrategiaPago estrategia = new PagoEfectivoStrategy(
                "REF001", "Efecty", new Date(), 100000
        );
        assertTrue(estrategia.validarPago());
        assertTrue(estrategia.pagar(100000));
    }

    @Test
    void testReembolsoTarjeta() {
        IEstrategiaPago estrategia = new PagoTarjetaStrategy(
                "4532123456781234", "123", "12/27", "Visa"
        );
        assertTrue(estrategia.procesarReembolso());
    }

    @Test
    void testReembolsoEfectivo() {
        IEstrategiaPago estrategia = new PagoEfectivoStrategy(
                "REF001", "Efecty", new Date(), 100000
        );
        assertTrue(estrategia.procesarReembolso());
    }
}
