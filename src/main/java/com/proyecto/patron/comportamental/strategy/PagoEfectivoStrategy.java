package com.proyecto.patron.comportamental.strategy;

import java.util.Date;

public class PagoEfectivoStrategy implements IEstrategiaPago {

    private final String codigoReferencia;
    private final String entidad;
    private final Date fechaLimite;
    private final double monto;

    public PagoEfectivoStrategy(String codigoReferencia, String entidad,
                                Date fechaLimite, double monto) {
        this.codigoReferencia = codigoReferencia;
        this.entidad          = entidad;
        this.fechaLimite      = fechaLimite;
        this.monto            = monto;
    }

    @Override
    public boolean pagar(double monto) {
        if (!validarPago()) {
            System.out.println("[EfectivoStrategy] ❌ Código de referencia inválido.");
            return false;
        }
        System.out.printf("[EfectivoStrategy] ✅ Pago en efectivo de $%.2f%n", monto);
        System.out.println("   Código: " + codigoReferencia);
        System.out.println("   Entidad: " + entidad);
        System.out.println("   Fecha límite: " + fechaLimite);
        return true;
    }

    @Override
    public boolean procesarReembolso() {
        System.out.println("[EfectivoStrategy] 🔄 Reembolso en efectivo en " + entidad);
        return true;
    }

    @Override
    public boolean validarPago() {
        return codigoReferencia != null && !codigoReferencia.isEmpty()
                && entidad != null && !entidad.isEmpty()
                && fechaLimite != null;
    }
}
