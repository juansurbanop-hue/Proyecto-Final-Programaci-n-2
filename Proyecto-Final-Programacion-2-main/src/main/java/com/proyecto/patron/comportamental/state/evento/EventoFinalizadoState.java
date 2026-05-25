package com.proyecto.patron.comportamental.state.evento;

import com.proyecto.model.evento.Evento;

public class EventoFinalizadoState implements IEstadoEvento {

    @Override
    public void publicar(Evento evento) {
        System.out.println("[ERROR] No se puede publicar un evento FINALIZADO.");
    }

    @Override
    public void pausar(Evento evento) {
        System.out.println("[ERROR] No se puede pausar un evento FINALIZADO.");
    }

    @Override
    public void cancelar(Evento evento, String razon) {
        System.out.println("[ERROR] No se puede cancelar un evento FINALIZADO.");
    }

    @Override
    public void finalizar(Evento evento) {
        System.out.println("[AVISO] El evento " + evento.getNombre() + " ya está FINALIZADO.");
    }

    @Override
    public void borrar(Evento evento) {
        System.out.println("[EVENTO BORRADO] " + evento.getNombre() + " ha sido archivado/borrado.");
        evento.setEstado(new EventoBorradoState());
    }

    @Override
    public String getDescripcion() {
        return "Evento Finalizado - Ya Se Realizó";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}