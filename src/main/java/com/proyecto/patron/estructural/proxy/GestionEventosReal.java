package com.proyecto.patron.estructural.proxy;

import com.proyecto.model.evento.EventoConcierto;
import com.proyecto.model.evento.EventoConferencia;
import com.proyecto.model.evento.EventoTeatro;
import com.proyecto.patron.creacional.singleton.GestorDatos;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.Asiento;

import java.util.Map;

public class GestionEventosReal implements IGestionEventos {

    private Evento evento;
    private Asiento asiento;

    public GestionEventosReal() {}

    @Override
    public Evento crearEvento(Map<String, String> datos) {
        System.out.println("[GestionReal] Creando evento: " + datos.get("nombre"));

        String tipo = datos.getOrDefault("tipo", "CONCIERTO");
        Evento nuevoEvento;

        switch (tipo.toUpperCase()) {
            case "TEATRO"      -> nuevoEvento = new EventoTeatro();
            case "CONFERENCIA" -> nuevoEvento = new EventoConferencia();
            default            -> nuevoEvento = new EventoConcierto();
        }

        nuevoEvento.setNombre(datos.get("nombre"));
        nuevoEvento.setDescripcion(datos.get("descripcion"));
        nuevoEvento.setCiudad(datos.get("ciudad"));
        GestorDatos.getInstance().agregarEvento(nuevoEvento);
        return nuevoEvento;
    }

    @Override
    public boolean actualizarEvento(String id, Map<String, String> datos) {
        System.out.println("[GestionReal] Actualizando evento ID: " + id);
        return GestorDatos.getInstance().buscarEventoPorId(id)
                .map(e -> {
                    if (datos.containsKey("nombre"))      e.setNombre(datos.get("nombre"));
                    if (datos.containsKey("descripcion")) e.setDescripcion(datos.get("descripcion"));
                    if (datos.containsKey("ciudad"))      e.setCiudad(datos.get("ciudad"));
                    return true;
                }).orElse(false);
    }

    @Override
    public boolean eliminarEvento(String id) {
        System.out.println("[GestionReal] Eliminando evento ID: " + id);
        GestorDatos.getInstance().eliminarEvento(id);
        return true;
    }

    @Override
    public boolean publicarEvento(String id) {
        System.out.println("[GestionReal] Publicando evento ID: " + id);
        return GestorDatos.getInstance().buscarEventoPorId(id)
                .map(e -> {
                    e.publicarEvento();
                    return true;
                }).orElse(false);
    }

    @Override
    public boolean cancelarEvento(String id) {
        System.out.println("[GestionReal] Cancelando evento ID: " + id);
        return GestorDatos.getInstance().buscarEventoPorId(id)
                .map(e -> {
                    e.cancelarEvento("Razón de cancelación");
                    return true;
                }).orElse(false);
    }

    @Override
    public boolean liberarAsiento(String id) {
        System.out.println("[GestionReal] Liberando asiento ID: " + id);
        return GestorDatos.getInstance().buscarAsientoPorId(id)
                .map(a -> {
                    a.liberarAsiento();
                    return true;
                }).orElse(false);
    }
}
