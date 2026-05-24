package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;

public class CompraReembolsadaState implements IEstadoCompra {

    @Override
    public void agregarEntrada(Compra compra) {
        System.out.println("[ERROR] No se pueden agregar entradas a compra REEMBOLSADA.");
    }

    @Override
    public void procesarPago(Compra compra) {
        System.out.println("[ERROR] No se puede procesar pago a compra REEMBOLSADA.");
    }

    @Override
    public void confirmar(Compra compra) {
        System.out.println("[ERROR] No se puede confirmar compra REEMBOLSADA.");
    }

    @Override
    public void cancelar(Compra compra) {
        System.out.println("[AVISO] Compra ya está REEMBOLSADA.");
    }

    @Override
    public void reembolsar(Compra compra) {
        System.out.println("[AVISO] Reembolso ya fue procesado para esta compra.");
    }

    @Override
    public String getDescripcion() {
        return "Compra Reembolsada - Dinero Devuelto";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}