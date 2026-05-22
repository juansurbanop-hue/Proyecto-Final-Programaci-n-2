package com.proyecto.model.ubicacion;

public class Tarifa {
    private String idTarifa;
    private double precioBase;

    public Tarifa() {}

    public Tarifa(String idTarifa, double precioBase) {
        this.idTarifa = idTarifa;
        this.precioBase = precioBase;
    }

    public String getIdTarifa() {
        return idTarifa;
    }
    public void setIdTarifa(String idTarifa) {
        this.idTarifa = idTarifa;
    }

    public double getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }
}
