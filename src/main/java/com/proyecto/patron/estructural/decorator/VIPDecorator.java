package com.proyecto.patron.estructural.decorator;

import com.proyecto.model.entrada.EstadoEntrada;

public class VIPDecorator extends EntradaDecoratorBase {

    private final double costoVIP;
    private final String descripVIP;
    private final String zonaExclusiva;

    public VIPDecorator(IEntradaDecorator entradaDecorator,
                        double costoVIP,
                        String zonaExclusiva) {
        super(entradaDecorator);
        this.costoVIP       = costoVIP;
        this.zonaExclusiva  = zonaExclusiva;
        this.descripVIP     = "Acceso VIP zona: " + zonaExclusiva;
    }

    @Override
    public double getPrecio() {
        return super.getPrecio() + costoVIP;
    }

    @Override
    public String getDescripcion() {
        return super.getDescripcion() + " + " + descripVIP;
    }

    @Override
    public EstadoEntrada getEstado() {
        return super.getEstado();
    }

    public String getZonaExclusiva() {
        return zonaExclusiva;
    }
}
