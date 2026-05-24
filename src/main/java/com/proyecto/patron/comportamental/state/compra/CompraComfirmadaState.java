package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;

public class CompraComfirmadaState implements IEstadoCompra {

    @Override
    public void agregarEntrada(Compra compra) {
        System.out.println("[ERROR] No se pueden agregar entradas a compra CONFIRMADA.");
    }

    @Override
    public void procesarPago(Compra compra) {
        System.out.println("[ERROR] El pago ya fue procesado.");
    }

    @Override
    public void confirmar(Compra compra) {
        System.out.println("[COMPRA COMPLETADA] Entradas entregadas/descargadas.");
        // Aquí se generaría el QR o se enviarían las entradas
    }

    @Override
    public void cancelar(Compra compra) {
        System.out.println("[COMPRA CANCELADA] Iniciando reembolso desde estado CONFIRMADA.");
        compra.setEstado(new CompraReembolsadaState());
    }

    @Override
    public void reembolsar(Compra compra) {
        System.out.println("[REEMBOLSO] Reembolsando compra confirmada.");
        compra.setEstado(new CompraReembolsadaState());
    }

    @Override
    public String getDescripcion() {
        return "Compra Confirmada - Lista para Entrega";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}