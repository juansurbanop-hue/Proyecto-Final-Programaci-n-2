package com.proyecto.patron.comportamental.strategy;

public class PagoTransferenciaStrategy implements IEstrategiaPago {

    private final String cuentaOrigen;
    private final String banco;
    private final String tipoCuenta;
    private final String cedulaTitular;

    public PagoTransferenciaStrategy(String cuentaOrigen, String banco,
                                     String tipoCuenta, String cedulaTitular) {
        this.cuentaOrigen  = cuentaOrigen;
        this.banco         = banco;
        this.tipoCuenta    = tipoCuenta;
        this.cedulaTitular = cedulaTitular;
    }

    @Override
    public boolean pagar(double monto) {
        if (!validarPago()) {
            System.out.println("[TransferenciaStrategy] ❌ Datos de transferencia inválidos.");
            return false;
        }
        System.out.printf("[TransferenciaStrategy] ✅ Transferencia de $%.2f desde %s - %s%n",
                monto, banco, tipoCuenta);
        return true;
    }

    @Override
    public boolean procesarReembolso() {
        System.out.println("[TransferenciaStrategy] 🔄 Reembolso a cuenta "
                + cuentaOrigen + " en " + banco);
        return true;
    }

    @Override
    public boolean validarPago() {
        return cuentaOrigen != null && !cuentaOrigen.isEmpty()
                && banco != null && !banco.isEmpty()
                && cedulaTitular != null && !cedulaTitular.isEmpty();
    }
}
