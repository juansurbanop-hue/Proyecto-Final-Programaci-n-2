package com.proyecto.model.ubicacion;

import java.util.ArrayList;
import java.util.List;

public class Recinto {
    private String idRecinto;
    private String nombre;
    private String direccion;
    private List<Zona> zonas = new ArrayList<>();

    public Recinto() {}

    public Recinto(String idRecinto, String nombre, String direccion) {
        this.idRecinto = idRecinto;
        this.nombre = nombre;
        this.direccion = direccion;
    }

    public String getIdRecinto() {
        return idRecinto;
    }
    public void setIdRecinto(String idRecinto) {
        this.idRecinto = idRecinto;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public List<Zona> getZonas() {
        return zonas;
    }
    public void setZonas(List<Zona> zonas) {
        this.zonas = zonas;
    }

    public void addZona(Zona zona) {
        this.zonas.add(zona);
    }
}
