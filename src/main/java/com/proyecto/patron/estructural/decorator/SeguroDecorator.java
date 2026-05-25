package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public class SeguroDecorator extends EntradaDecoratorBase {

    private final double costoSeguro;
    private final String tipoCobertura;
    private final String aseguradora;

    public SeguroDecorator(IEntradaDecorator entradaDecorator,
                           double costoSeguro,
                           String tipoCobertura,
                           String aseguradora) {
        super(entradaDecorator);
        this.costoSeguro   = costoSeguro;
        this.tipoCobertura = tipoCobertura;
        this.aseguradora   = aseguradora;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + costoSeguro;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion()
                + " + Seguro de cancelación (" + tipoCobertura + " - " + aseguradora + ")";
    }

    @Override
    public EstadoEntrada getEstado() {
        return super.getEstado();
    }

    public String getCobertura() {
        return tipoCobertura;
    }
}