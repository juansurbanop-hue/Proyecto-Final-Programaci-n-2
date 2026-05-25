package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public class AccesoPreferencialDecorator extends EntradaDecoratorBase {

    private final double costoAcceso;

    public AccesoPreferencialDecorator(IEntradaDecorator entradaDecorator, double costoAcceso) {
        super(entradaDecorator);
        this.costoAcceso = costoAcceso;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + costoAcceso;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + Acceso Preferencial (fila exclusiva, ingreso anticipado)";
    }

    @Override
    public EstadoEntrada getEstado() {
        return super.getEstado();
    }

    public double getCostoAcceso() {
        return costoAcceso;
    }
}