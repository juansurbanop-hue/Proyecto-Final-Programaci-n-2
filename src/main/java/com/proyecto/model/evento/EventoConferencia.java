package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;

public class EventoConferencia extends Evento {
    private String expositor;

    public EventoConferencia() {
        super();
    }

    public EventoConferencia(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto, String expositor) {
        super(idEvento, nombre, descripcion, fecha, recinto);
        this.expositor = expositor;
    }

    public String getExpositor() {
        return expositor;
    }
    public void setExpositor(String expositor) {
        this.expositor = expositor;
    }
}
