package com.proyecto.model.ubicacion;

import java.util.ArrayList;
import java.util.List;

public class Zona {
    private String idZona;
    private String nombre;
    private Tarifa tarifa;
    private List<Asiento> asientos = new ArrayList<>();

    public Zona() {}

    public Zona(String idZona, String nombre, Tarifa tarifa) {
        this.idZona = idZona;
        this.nombre = nombre;
        this.tarifa = tarifa;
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

    public Tarifa getTarifa() {
        return tarifa;
    }
    public void setTarifa(Tarifa tarifa) {
        this.tarifa = tarifa;
    }

    public List<Asiento> getAsientos() {
        return asientos;
    }
    public void setAsientos(List<Asiento> asientos) {
        this.asientos = asientos;
    }

    public void addAsiento(Asiento asiento) {
        this.asientos.add(asiento);
    }
}
