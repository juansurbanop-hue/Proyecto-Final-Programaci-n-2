package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;

public class CompraIncidenciaState implements IEstadoCompra {

    @Override
    public void agregarEntrada(Compra compra) {
        System.out.println("[ERROR] No se pueden agregar entradas a compra con INCIDENCIA.");
    }

    @Override
    public void procesarPago(Compra compra) {
        System.out.println("[INCIDENCIA] Revisión de pago para resolver incidencia.");
    }

    @Override
    public void confirmar(Compra compra) {
        System.out.println("[INCIDENCIA RESUELTA] Compra confirmada después de resolver incidencia.");
        compra.setEstado(new CompraComfirmadaState());
    }

    @Override
    public void cancelar(Compra compra) {
        System.out.println("[INCIDENCIA] Cancelando compra con incidencia. Procesando reembolso.");
        compra.setEstado(new CompraReembolsadaState());
    }

    @Override
    public void reembolsar(Compra compra) {
        System.out.println("[INCIDENCIA] Reembolso como resolución de incidencia.");
        compra.setEstado(new CompraReembolsadaState());
    }

    @Override
    public String getDescripcion() {
        return "Compra con Incidencia - En Resolución";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}