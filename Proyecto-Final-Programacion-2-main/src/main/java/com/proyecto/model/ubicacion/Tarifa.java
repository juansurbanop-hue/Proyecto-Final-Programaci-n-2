package com.proyecto.model.ubicacion;

public class Tarifa {
    private String idTarifa;
    private String tipo;
    private double precio;
    private String descripcion;

    public Tarifa() {}

    public Tarifa(String idTarifa, String tipo, double precio, String descripcion) {
        this.idTarifa = idTarifa;
        this.tipo = tipo;
        this.precio = precio;
        this.descripcion = descripcion;
    }

    public double calcularPrecio() {
        return this.precio;
    }
    public void consultarTarifa() {
    }

    public void actualizarPrecio(double precio) {
        this.precio = precio;
    }


    public String getIdTarifa() {
        return idTarifa;
    }
    public void setIdTarifa(String idTarifa) {
        this.idTarifa = idTarifa;
    }
    public String getTipo() {
        return tipo;
    }
    public void setTipo(String tipo) {
        this.tipo = tipo;
    }
    public double getPrecio() {
        return precio;
    }
    public void setPrecio(double precio) {
        this.precio = precio;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
}
