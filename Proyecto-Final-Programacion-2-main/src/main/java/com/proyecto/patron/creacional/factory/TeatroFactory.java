package com.proyecto.patron.creacional.factory;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.evento.EventoTeatro;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.EventoPublicadoState;

import java.util.Date;


public class TeatroFactory implements IEventoFactory {

    private String obraPorDefecto;

    public TeatroFactory() {
        this.obraPorDefecto = "Obra Por Definir";
    }

    public TeatroFactory(String obraPorDefecto) {
        this.obraPorDefecto = obraPorDefecto;
    }

    @Override
    public Evento crearEvento(String idEvento, String nombre, String descripcion, Date fecha, Recinto recinto) {
        EventoTeatro teatro = new EventoTeatro();
        teatro.setIdEvento(idEvento);
        teatro.setNombre(nombre);
        teatro.setDescripcion(descripcion);
        teatro.setFecha(fecha);
        teatro.setRecintoAsociado(recinto);
        teatro.setObra(obraPorDefecto);
        teatro.setEstado(new EventoPublicadoState());

        System.out.println("[TEATRO CREADO] ID: " + idEvento +
                " | Nombre: " + nombre +
                " | Obra: " + obraPorDefecto);

        return teatro;
    }

    @Override
    public String getTipoEvento() {
        return "Teatro";
    }

    public String getObraPorDefecto() {
        return obraPorDefecto;
    }

    public void setObraPorDefecto(String obraPorDefecto) {
        this.obraPorDefecto = obraPorDefecto;
    }

    @Override
    public String toString() {
        return "TeatroFactory{tipo='" + getTipoEvento() + "'}";
    }
}