package com.proyecto.patron.comportamental.strategy;

public interface IEstrategiaPago {
    boolean pagar(double monto);
    boolean procesarReembolso();
    boolean validarPago();
}
