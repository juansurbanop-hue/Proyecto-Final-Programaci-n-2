package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;

public class EventoConcierto extends Evento {
    private String artistaPrincipal;

    public EventoConcierto() {
        super();
    }

    public EventoConcierto(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto, String artistaPrincipal) {
        super(idEvento, nombre, descripcion, fecha, recinto);
        this.artistaPrincipal = artistaPrincipal;
    }

    public String getArtistaPrincipal() {
        return artistaPrincipal;
    }
    public void setArtistaPrincipal(String artistaPrincipal) {
        this.artistaPrincipal = artistaPrincipal;
    }
}
