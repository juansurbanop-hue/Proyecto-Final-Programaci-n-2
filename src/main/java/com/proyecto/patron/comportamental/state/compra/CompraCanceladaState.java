package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;

public class CompraCanceladaState implements IEstadoCompra {

    @Override
    public void agregarEntrada(Compra compra) {
        System.out.println("[ERROR] No se pueden agregar entradas a compra CANCELADA.");
    }

    @Override
    public void procesarPago(Compra compra) {
        System.out.println("[ERROR] No se puede procesar pago a compra CANCELADA.");
    }

    @Override
    public void confirmar(Compra compra) {
        System.out.println("[ERROR] No se puede confirmar compra CANCELADA.");
    }

    @Override
    public void cancelar(Compra compra) {
        System.out.println("[AVISO] Compra ya está CANCELADA.");
    }

    @Override
    public void reembolsar(Compra compra) {
        System.out.println("[REEMBOLSO] Reembolso ya procesado para compra CANCELADA.");
    }

    @Override
    public String getDescripcion() {
        return "Compra Cancelada - Estado Terminal";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}