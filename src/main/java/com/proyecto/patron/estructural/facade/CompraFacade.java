package com.proyecto.patron.estructural.facade;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.pago.EstadoPago;
import com.proyecto.model.pago.Pago;
import com.proyecto.patron.comportamental.state.compra.IEstadoCompra;

public class CompraFacade {
    private final GestorAsientos        gestorAsientos;
    private final PasarelaPago          pasarelaPago;
    private final ServicioNotificacion  servicioNotificacion;
    private final GeneradorTicket       generadorTicket;

    public CompraFacade() {
        this.gestorAsientos       = new GestorAsientos();
        this.pasarelaPago         = new PasarelaPago();
        this.servicioNotificacion = new ServicioNotificacion();
        this.generadorTicket      = new GeneradorTicket();
    }


    public boolean finalizarCompra(Compra compra) {
        if (compra == null) return false;

        try {

            Pago pago = compra.getPago();
            if (!pasarelaPago.validarPago(pago)) {
                servicioNotificacion.notificarError(compra.getUsuario());
                return false;
            }


            boolean pagado = pasarelaPago.procesarPago(pago);
            if (!pagado) {
                servicioNotificacion.notificarError(compra.getUsuario());
                return false;
            }


            generadorTicket.generarTicket(compra);


            servicioNotificacion.notificarConfirmacion(compra.getUsuario());

            System.out.println("[CompraFacade] Compra finalizada: "
                    + compra.getIdCompra());
            return true;

        } catch (Exception e) {
            System.out.println("[CompraFacade] Error al finalizar compra: "
                    + e.getMessage());
            return false;
        }
    }


    public boolean cancelarCompra(Compra compra) {
        if (compra == null) return false;

        try {

            compra.getItems().forEach(entrada -> {
                if (entrada.getAsiento() != null) {
                    gestorAsientos.liberarAsiento(entrada.getAsiento());
                }
            });


            Pago pago = compra.getPago();
            if (pago != null && pago.getEstado() == EstadoPago.APROBADO) {
                pasarelaPago.procesarReembolso(pago);
            }


            servicioNotificacion.notificarCancelacion(compra.getUsuario());

            System.out.println("[CompraFacade] Compra cancelada: "
                    + compra.getIdCompra());
            return true;

        } catch (Exception e) {
            System.out.println("[CompraFacade] Error al cancelar compra: "
                    + e.getMessage());
            return false;
        }
    }

    public IEstadoCompra consultarEstadoCompra(String id) {
        System.out.println("[CompraFacade] Consultando estado compra: " + id);

        return null;
    }
}
