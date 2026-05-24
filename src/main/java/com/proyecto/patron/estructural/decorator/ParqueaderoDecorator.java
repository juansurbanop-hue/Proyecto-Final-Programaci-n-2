package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public class ParqueaderoDecorator extends EntradaDecoratorBase {

    private final double costoParq;
    private final String placa;
    private final String tipoVehiculo;

    public ParqueaderoDecorator(IEntradaDecorator entradaDecorator,
                                double costoParq,
                                String placa,
                                String tipoVehiculo) {
        super(entradaDecorator);
        this.costoParq    = costoParq;
        this.placa        = placa;
        this.tipoVehiculo = tipoVehiculo;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + costoParq;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion()
                + " + Parqueadero (" + tipoVehiculo + " - Placa: " + placa + ")";
    }

    @Override
    public EstadoEntrada getEstado() {
        return super.getEstado();
    }

    public String getPlaca() {
        return placa;
    }
}
