package com.proyecto.patron.creacional.builder;

import java.time.LocalDateTime;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.evento.EventoConcierto;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.EventoPublicadoState;

public class EventoBuilder implements IEventoBuilder {

    private Evento evento;

    public EventoBuilder() {
        reset();
    }

    @Override
    public void reset() {
        evento = new EventoConcierto();
        evento.setEstado(new EventoPublicadoState());
    }

    @Override
    public void setIdEvento(String idEvento) {
        evento.setIdEvento(idEvento);
    }

    @Override
    public void setNombre(String nombre) {
        evento.setNombre(nombre);
    }

    @Override
    public void setCategoria(String categoria) {
    }

    @Override
    public void setDescripcion(String descripcion) {
        evento.setDescripcion(descripcion);
    }

    @Override
    public void setCiudad(String ciudad) {
    }

    @Override
    public void setFecha(LocalDateTime fecha) {
        // Evento.setFecha() espera String, convertir LocalDateTime
        if (fecha != null) {
            evento.setFecha(fecha.toString());
        }
    }

    @Override
    public void setRecinto(Recinto recinto) {
        evento.setRecinto(recinto);
    }

    @Override
    public Evento build() {
        Evento eventoFinal = evento;
        reset();
        return eventoFinal;
    }
}