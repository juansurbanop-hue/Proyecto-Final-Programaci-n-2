package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;

public class CompraPagadaState implements IEstadoCompra {

    @Override
    public void agregarEntrada(Compra compra) {
        System.out.println("[ERROR] No se pueden agregar entradas a compra PAGADA.");
    }

    @Override
    public void procesarPago(Compra compra) {
        System.out.println("[ERROR] El pago ya fue procesado.");
    }

    @Override
    public void confirmar(Compra compra) {
        System.out.println("[COMPRA CONFIRMADA] Pago aprobado, lista para entrega.");
        compra.setEstado(new CompraComfirmadaState());
    }

    @Override
    public void cancelar(Compra compra) {
        System.out.println("[COMPRA CANCELADA] Iniciando reembolso...");
        compra.setEstado(new CompraReembolsadaState());
    }

    @Override
    public void reembolsar(Compra compra) {
        System.out.println("[REEMBOLSO] Procesando reembolso de compra pagada.");
        compra.setEstado(new CompraReembolsadaState());
    }

    @Override
    public String getDescripcion() {
        return "Compra Pagada - Pago Confirmado";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}