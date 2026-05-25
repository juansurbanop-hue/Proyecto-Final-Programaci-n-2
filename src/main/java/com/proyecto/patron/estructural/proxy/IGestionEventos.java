package com.proyecto.patron.estructural.proxy;

import com.proyecto.model.evento.Evento;

import java.util.Map;

public interface IGestionEventos {
    Evento crearEvento(Map<String, String> datos);
    boolean actualizarEvento(String id, Map<String, String> datos);
    boolean eliminarEvento(String id);
    boolean publicarEvento(String id);
    boolean cancelarEvento(String id);
    boolean liberarAsiento(String id);
}
