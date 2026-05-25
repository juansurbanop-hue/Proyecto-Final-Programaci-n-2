package com.proyecto.model.ubicacion;

import java.util.ArrayList;
import java.util.List;

public class Recinto {
    private String idRecinto;
    private String nombre;
    private String direccion;
    private String ciudad;
    private List<Zona> conjuntoZones = new ArrayList<>();

    public Recinto() {}

    public Recinto(String idRecinto, String nombre, String direccion, String ciudad, List<Zona> conjuntoZones) {
        this.idRecinto = idRecinto;
        this.nombre = nombre;
        this.direccion = direccion;
        this.ciudad = ciudad;
        this.conjuntoZones = conjuntoZones;
    }

    public void crearRecinto() {
    }
    public void actualizarRecinto() {
    }
    public void eliminarRecinto() {
    }
    public void consultarRecinto() {
    }
    public void agregarZona(Zona z) {
        this.conjuntoZones.add(z);
    }
    public void eliminarZona(String idZona) {
        this.conjuntoZones.removeIf(zona -> zona != null && zona.getIdZona() != null && zona.getIdZona().equals(idZona));
    }
    public void listarZonas() {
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
    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    public List<Zona> getConjuntoZonas() {
        return conjuntoZones;
    }
    public void setConjuntoZonas(List<Zona> conjuntoZonas) {
        this.conjuntoZones = conjuntoZonas;
    }
}