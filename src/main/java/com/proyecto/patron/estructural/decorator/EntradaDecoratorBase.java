package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public abstract class EntradaDecoratorBase implements IEntradaDecorator {

    protected final IEntradaDecorator entradaDecorator;

    public EntradaDecoratorBase(IEntradaDecorator entradaDecorator) {
        this.entradaDecorator = entradaDecorator;
    }

    @Override
    public double getPrecio() {
        return entradaDecorator.getPrecio();
    }

    @Override
    public String getDescripcion() {
        return entradaDecorator.getDescripcion();
    }

    @Override
    public EstadoEntrada getEstado() {
        return entradaDecorator.getEstado();
    }
}