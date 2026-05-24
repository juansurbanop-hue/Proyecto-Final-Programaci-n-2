package com.proyecto.patron.estructural.facade;

import com.proyecto.model.pago.Pago;

public class PasarelaPago {
    private Pago pago;

    public PasarelaPago() {}

    public boolean procesarPago(Pago p) {
        if (p == null) return false;
        System.out.println("[PasarelaPago] Procesando pago ID: " + p.getIdPago());
        return p.procesarPago();
    }

    public boolean procesarReembolso(Pago p) {
        if (p == null) return false;
        System.out.println("[PasarelaPago] Procesando reembolso ID: " + p.getIdPago());
        return p.procesarReembolso();
    }

    public boolean validarPago(Pago p) {
        if (p == null) return false;
        return p.getMonto() > 0;
    }
}
