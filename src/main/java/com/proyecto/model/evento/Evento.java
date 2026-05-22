package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;

public abstract class Evento {
    private String idEvento;
    private String nombre;
    private String descripcion;
    private String fecha;
    private Recinto recinto;

    public Evento() {}

    public Evento(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.recinto = recinto;
    }

    public String getIdEvento() {
        return idEvento;
    }
    public void setIdEvento(String idEvento) {
        this.idEvento = idEvento;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Recinto getRecinto() {
        return recinto;
    }
    public void setRecinto(Recinto recinto) {
        this.recinto = recinto;
    }
}
