package com.proyecto.model.entrada;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.Zona;
import com.proyecto.patron.estructural.decorator.IEntradaDecorator;

public class Entrada implements IEntradaDecorator {
    private String idEntrada;
    private Zona zona;
    private Asiento asiento;
    private Compra compra;
    private double precioFinal;
    private EstadoEntrada estado;

    public Entrada() {}

    public Entrada(String idEntrada, Zona zona, Asiento asiento, Compra compra, double precioFinal, EstadoEntrada estado) {
        this.idEntrada = idEntrada;
        this.zona = zona;
        this.asiento = asiento;
        this.compra = compra;
        this.precioFinal = precioFinal;
        this.estado = estado;
    }

    public void generarEntrada() {
    }

    public void consultarEntradaEvento() {
    }

    public void anularEntrada() {
        this.estado = EstadoEntrada.ANULADA;
    }

    @Override
    public double getPrecio() {
        return this.precioFinal;
    }

    @Override
    public String getDescripcion() {
        return "Entrada para el asiento " + (asiento != null ? asiento.toString() : "N/A") + " en Zona " + (zona != null ? zona.getNombre() : "N/A");
    }

    public EstadoEntrada getEstado() {
        return this.estado;
    }

    public String getIdEntrada() {
        return idEntrada;
    }
    public void setIdEntrada(String idEntrada) {
        this.idEntrada = idEntrada;
    }

    public Zona getZona() {
        return zona;
    }
    public void setZona(Zona zona) {
        this.zona = zona;
    }

    public Asiento getAsiento() {
        return asiento;
    }
    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }

    public Compra getCompra() {
        return compra;
    }
    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public double getPrecioFinal() {
        return precioFinal;
    }
    public void setPrecioFinal(double precioFinal) {
        this.precioFinal = precioFinal;
    }

    public void setEstado(EstadoEntrada estado) {
        this.estado = estado;
    }
}
