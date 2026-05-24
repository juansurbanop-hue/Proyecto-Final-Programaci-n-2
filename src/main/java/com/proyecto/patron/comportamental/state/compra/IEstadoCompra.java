package com.proyecto.patron.comportamental.state.compra;

import com.proyecto.model.compra.Compra;

public interface IEstadoCompra {

    void agregarEntrada(Compra compra);

    void procesarPago(Compra compra);

    void confirmar(Compra compra);

    void cancelar(Compra compra);

    void reembolsar(Compra compra);

    String getDescripcion();
}