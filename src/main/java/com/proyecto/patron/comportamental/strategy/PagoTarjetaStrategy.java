package com.proyecto.patron.comportamental.strategy;

public class PagoTarjetaStrategy implements IEstrategiaPago {

    private final String numeroTarjeta;
    private final String cvv;
    private final String fechaVencimiento;
    private final String franquicia;

    public PagoTarjetaStrategy(String numeroTarjeta, String cvv,
                               String fechaVencimiento, String franquicia) {
        this.numeroTarjeta     = numeroTarjeta;
        this.cvv               = cvv;
        this.fechaVencimiento  = fechaVencimiento;
        this.franquicia        = franquicia;
    }

    @Override
    public boolean pagar(double monto) {
        if (!validarPago()) {
            System.out.println("[TarjetaStrategy] Tarjeta inválida.");
            return false;
        }
        // Se agregaron los comodines para imprimir el monto y la tarjeta correctamente
        System.out.printf("[TarjetaStrategy] Pago de $%.2f aprobado con tarjeta %s terminada en %s\n",
                monto, franquicia, numeroTarjeta.substring(numeroTarjeta.length() - 4));
        return true;
    }

    @Override
    public boolean procesarReembolso() {
        System.out.println("[TarjetaStrategy] Reembolso procesado a tarjeta "
                + franquicia + " ..." + numeroTarjeta.substring(numeroTarjeta.length() - 4));
        return true;
    }

    @Override
    public boolean validarPago() {
        return numeroTarjeta != null && !numeroTarjeta.isEmpty()
                && cvv != null && !cvv.isEmpty()
                && fechaVencimiento != null && !fechaVencimiento.isEmpty();
    }
}

