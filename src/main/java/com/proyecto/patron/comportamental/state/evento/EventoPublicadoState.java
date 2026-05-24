package com.proyecto.patron.comportamental.state.evento;

import com.proyecto.model.evento.Evento;


public class EventoPublicadoState implements IEstadoEvento {

    @Override
    public void publicar(Evento evento) {
        System.out.println("[EVENTO YA PUBLICADO] El evento " + evento.getNombre() + " ya está disponible.");
    }

    @Override
    public void pausar(Evento evento) {
        System.out.println("[EVENTO PAUSADO] " + evento.getNombre() + " ha sido pausado temporalmente.");
        evento.setEstado(new EventoPausadoState());
        evento.notificarEventoPausado();
    }

    @Override
    public void cancelar(Evento evento, String razon) {
        System.out.println("[EVENTO CANCELADO] " + evento.getNombre() + " - Razón: " + razon);
        evento.setEstado(new EventoCanceladoState());
        evento.notificarEventoCancelado(razon);
    }

    @Override
    public void finalizar(Evento evento) {
        System.out.println("[EVENTO FINALIZADO] " + evento.getNombre() + " ha sido completado.");
        evento.setEstado(new EventoFinalizadoState());
        evento.notificarEventoFinalizado();
    }

    @Override
    public void borrar(Evento evento) {
        System.out.println("[EVENTO BORRADO] " + evento.getNombre() + " ha sido marcado como borrado.");
        evento.setEstado(new EventoBorradoState());
    }

    @Override
    public String getDescripcion() {
        return "Evento Publicado - Disponible para Compra";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}