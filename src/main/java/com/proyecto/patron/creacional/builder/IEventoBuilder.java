package com.proyecto.patron.creacional.builder;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.Recinto;

import java.util.Date;

public interface IEventoBuilder {

    void reset();

    void setIdEvento(String idEvento);

    void setNombre(String nombre);

    void setCategoria(String categoria);

    void setDescripcion(String descripcion);

    void setCiudad(String ciudad);

    void setFecha(Date fecha);

    void setRecinto(Recinto recinto);

    Evento build();

}

