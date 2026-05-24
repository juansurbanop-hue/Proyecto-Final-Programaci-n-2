package com.proyecto.patron.creacional.factory;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.Recinto;

public interface IEventoFactory {

    Evento crearEvento(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto);

    String getTipoEvento();
}