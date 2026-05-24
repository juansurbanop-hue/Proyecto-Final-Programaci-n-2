package com.proyecto.patron.comportamental.state.evento;

import com.proyecto.model.evento.Evento;

public class EventoBorradoState implements IEstadoEvento {

    @Override
    public void publicar(Evento evento) {
        System.out.println("[ERROR] No se puede publicar un evento BORRADO.");
    }

    @Override
    public void pausar(Evento evento) {
        System.out.println("[ERROR] No se puede pausar un evento BORRADO.");
    }

    @Override
    public void cancelar(Evento evento, String razon) {
        System.out.println("[ERROR] No se puede cancelar un evento BORRADO.");
    }

    @Override
    public void finalizar(Evento evento) {
        System.out.println("[ERROR] No se puede finalizar un evento BORRADO.");
    }

    @Override
    public void borrar(Evento evento) {
        System.out.println("[AVISO] El evento " + evento.getNombre() + " ya está BORRADO.");
    }

    @Override
    public String getDescripcion() {
        return "Evento Borrado - Estado Terminal (Archivado)";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}