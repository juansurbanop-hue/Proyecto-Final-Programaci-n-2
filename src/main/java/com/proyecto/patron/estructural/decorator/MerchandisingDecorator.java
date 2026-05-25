package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public class MerchandisingDecorator extends EntradaDecoratorBase {

    private final double costoMerchan;
    private final String descripProducto;
    private final int    cantidad;

    public MerchandisingDecorator(IEntradaDecorator entradaDecorator,
                                  double costoMerchan,
                                  String descripProducto,
                                  int cantidad) {
        super(entradaDecorator);
        this.costoMerchan   = costoMerchan;
        this.descripProducto = descripProducto;
        this.cantidad        = cantidad;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + costoMerchan;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion()
                + " + Merchandising: " + cantidad + "x " + descripProducto;
    }

    @Override
    public EstadoEntrada getEstado() {
        return super.getEstado();
    }

    public String getProducto() {
        return descripProducto;
    }
}