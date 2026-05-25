package com.proyecto.model.ubicacion;

import java.util.ArrayList;
import java.util.List;

public class Zona {
    private String idZona;
    private String nombre;
    private int capacity;
    private double precioBase;
    private List<Asiento> configuracionAsientos = new ArrayList<>();
    private Tarifa tarifa;

    public Zona() {}

    public Zona(String idZona, String nombre, int capacity, double precioBase,
                List<Asiento> configuracionAsientos, Tarifa tarifa) {
        this.idZona = idZona;
        this.nombre = nombre;
        this.capacity = capacity;
        this.precioBase = precioBase;
        this.configuracionAsientos = configuracionAsientos;
        this.tarifa = tarifa;
    }

    public void crearZona() {
    }
    public void actualizarZona() {
    }
    public void eliminarZona() {
    }
    public void consultarZona() {
    }
    public void definirPrecioZona(double precio) {
        this.precioBase = precio;
    }
    public void definirCapacidadZona() {
        this.capacity = this.configuracionAsientos.size();
    }
    public void consultarOcupacionZona() {
    }
    public void listarAsientos() {
    }


    public String getIdZona() {
        return idZona;
    }
    public void setIdZona(String idZona) {
        this.idZona = idZona;
    }
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public int getCapacidad() {
        return this.capacity;
    }
    public void setCapacidad(int capacity) {
        this.capacity = capacity;
    }
    public double getPrecioBase() {
        return precioBase;
    }
    public void setPrecioBase(double precioBase) {
        this.precioBase = precioBase;
    }
    public List<Asiento> getConfiguracionAsientos() {
        return configuracionAsientos;
    }
    public void setConfiguracionAsientos(List<Asiento> configuracionAsientos) {
        this.configuracionAsientos = configuracionAsientos;
    }
    public Tarifa getTarifa() {
        return tarifa;
    }
    public void setTarifa(Tarifa tarifa) {
        this.tarifa = tarifa;
    }
}
