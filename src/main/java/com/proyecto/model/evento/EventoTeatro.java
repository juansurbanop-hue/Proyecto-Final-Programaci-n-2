package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;

public class EventoTeatro extends Evento {
    private String obraNombre;

    public EventoTeatro() {
        super();
    }

    public EventoTeatro(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto, String obraNombre) {
        super(idEvento, nombre, descripcion, fecha, recinto);
        this.obraNombre = obraNombre;
    }

    public String getObraNombre() {
        return obraNombre;
    }
    public void setObraNombre(String obraNombre) {
        this.obraNombre = obraNombre;
    }
}
