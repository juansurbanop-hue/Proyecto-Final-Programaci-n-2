package com.proyecto.patron.creacional.factory;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.evento.EventoConcierto;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.EventoPublicadoState;

public class ConciertoFactory implements IEventoFactory {

    private String artistaPorDefecto;

    public ConciertoFactory() {
        this.artistaPorDefecto = "Artista Por Definir";
    }

    public ConciertoFactory(String artistaPorDefecto) {
        this.artistaPorDefecto = artistaPorDefecto;
    }

    @Override
    public Evento crearEvento(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto) {
        EventoConcierto concierto = new EventoConcierto();
        concierto.setIdEvento(idEvento);
        concierto.setNombre(nombre);
        concierto.setDescripcion(descripcion);
        concierto.setFecha(fecha);
        concierto.setRecinto(recinto);
        concierto.setArtistaPrincipal(artistaPorDefecto);
        concierto.setEstado(new EventoPublicadoState());

        System.out.println("[CONCIERTO CREADO] ID: " + idEvento +
                " | Nombre: " + nombre +
                " | Artista: " + artistaPorDefecto);

        return concierto;
    }

    @Override
    public String getTipoEvento() {
        return "Concierto";
    }

    public String getArtistaPorDefecto() {
        return artistaPorDefecto;
    }

    public void setArtistaPorDefecto(String artistaPorDefecto) {
        this.artistaPorDefecto = artistaPorDefecto;
    }

    @Override
    public String toString() {
        return "ConciertoFactory{tipo='" + getTipoEvento() + "'}";
    }
}