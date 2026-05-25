package com.proyecto.patron.creacional.factory;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.Recinto;

import java.util.Date;

public interface IEventoFactory {

    Evento crearEvento(String idEvento, String nombre, String descripcion, Date fecha, Recinto recinto);

    String getTipoEvento();
}