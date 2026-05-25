package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public interface IEntradaDecorator {
    double getPrecio();
    String getDescripcion();
    EstadoEntrada getEstado();
}
