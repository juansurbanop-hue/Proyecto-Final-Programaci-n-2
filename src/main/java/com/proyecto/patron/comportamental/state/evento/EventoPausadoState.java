package com.proyecto.patron.comportamental.state.evento;

import com.proyecto.model.evento.Evento;

public class EventoPausadoState implements IEstadoEvento {

    @Override
    public void publicar(Evento evento) {
        System.out.println("[EVENTO REANUDADO] " + evento.getNombre() + " ha sido reanudado.");
        evento.setEstado(new EventoPublicadoState());
        evento.notificarEventoPublicado();
    }

    @Override
    public void pausar(Evento evento) {
        System.out.println("[EVENTO YA PAUSADO] " + evento.getNombre() + " ya está pausado.");
    }

    @Override
    public void cancelar(Evento evento, String razon) {
        System.out.println("[EVENTO CANCELADO] " + evento.getNombre() + " - Razón: " + razon);
        evento.setEstado(new EventoCanceladoState());
        evento.notificarEventoCancelado(razon);
    }

    @Override
    public void finalizar(Evento evento) {
        System.out.println("[ERROR] No se puede finalizar un evento PAUSADO. Reanude primero.");
    }

    @Override
    public void borrar(Evento evento) {
        System.out.println("[EVENTO BORRADO] " + evento.getNombre() + " ha sido marcado como borrado.");
        evento.setEstado(new EventoBorradoState());
    }

    @Override
    public String getDescripcion() {
        return "Evento Pausado - Temporalmente No Disponible";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}