package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;


public class CompraCreadaState implements IEstadoCompra {

    @Override
    public void agregarEntrada(Compra compra) {
        System.out.println("[ESTADO: CREADA] Agregando entradas a la compra...");
    }

    @Override
    public void procesarPago(Compra compra) {
        System.out.println("[ERROR] No se puede procesar pago en estado CREADA. Agregue entradas primero.");
    }

    @Override
    public void confirmar(Compra compra) {
        System.out.println("[ERROR] No se puede confirmar compra en estado CREADA.");
    }

    @Override
    public void cancelar(Compra compra) {
        System.out.println("[COMPRA CANCELADA] Compra cancelada en estado CREADA.");
        compra.setEstado(new CompraCanceladaState());
    }

    @Override
    public void reembolsar(Compra compra) {
        System.out.println("[ERROR] No hay nada que reembolsar en estado CREADA.");
    }

    @Override
    public String getDescripcion() {
        return "Compra Creada - Sin entradas";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}