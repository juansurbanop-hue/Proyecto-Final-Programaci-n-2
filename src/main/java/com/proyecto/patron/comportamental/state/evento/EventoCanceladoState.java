package com.proyecto.patron.comportamental.state.evento;

import com.proyecto.model.evento.Evento;

public class EventoCanceladoState implements IEstadoEvento {

    @Override
    public void publicar(Evento evento) {
        System.out.println("[ERROR] No se puede publicar un evento CANCELADO.");
    }

    @Override
    public void pausar(Evento evento) {
        System.out.println("[ERROR] No se puede pausar un evento CANCELADO.");
    }

    @Override
    public void cancelar(Evento evento, String razon) {
        System.out.println("[AVISO] El evento " + evento.getNombre() + " ya está CANCELADO.");
    }

    @Override
    public void finalizar(Evento evento) {
        System.out.println("[ERROR] No se puede finalizar un evento CANCELADO.");
    }

    @Override
    public void borrar(Evento evento) {
        System.out.println("[EVENTO BORRADO] " + evento.getNombre() + " ha sido marcado como borrado.");
        evento.setEstado(new EventoBorradoState());
    }

    @Override
    public String getDescripcion() {
        return "Evento Cancelado - Se Procesan Reembolsos";
    }

    @Override
    public String toString() {
        return getDescripcion();
    }
}