package com.proyecto.patron.creacional.factory;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.evento.EventoConferencia;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.EventoPublicadoState;

public class ConferenciaFactory implements IEventoFactory {

    private String expositorPorDefecto;

    public ConferenciaFactory() {
        this.expositorPorDefecto = "Expositor Por Definir";
    }

    public ConferenciaFactory(String expositorPorDefecto) {
        this.expositorPorDefecto = expositorPorDefecto;
    }

    @Override
    public Evento crearEvento(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto) {
        EventoConferencia conferencia = new EventoConferencia();
        conferencia.setIdEvento(idEvento);
        conferencia.setNombre(nombre);
        conferencia.setDescripcion(descripcion);
        conferencia.setFecha(fecha);
        conferencia.setRecinto(recinto);
        conferencia.setExpositor(expositorPorDefecto);
        conferencia.setEstado(new EventoPublicadoState());

        System.out.println("[CONFERENCIA CREADA] ID: " + idEvento +
                " | Nombre: " + nombre +
                " | Expositor: " + expositorPorDefecto);

        return conferencia;
    }

    @Override
    public String getTipoEvento() {
        return "Conferencia";
    }

    public String getExpositorPorDefecto() {
        return expositorPorDefecto;
    }

    public void setExpositorPorDefecto(String expositorPorDefecto) {
        this.expositorPorDefecto = expositorPorDefecto;
    }

    @Override
    public String toString() {
        return "ConferenciaFactory{tipo='" + getTipoEvento() + "'}";
    }
}