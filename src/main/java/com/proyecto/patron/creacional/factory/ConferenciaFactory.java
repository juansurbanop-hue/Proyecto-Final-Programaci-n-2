package com.proyecto.patron.creacional.factory;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.evento.EventoConferencia;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.EventoPublicadoState;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class ConferenciaFactory implements IEventoFactory {

    private String ponentesPorDefecto;
    public ConferenciaFactory() {

        this.ponentesPorDefecto = "Expositor Por Definir";

    }

    public ConferenciaFactory(String expositorPorDefecto) {

        this.ponentesPorDefecto = expositorPorDefecto;

    }

    @Override

    public Evento crearEvento(String idEvento, String nombre, String descripcion, Date fecha, Recinto recinto) {

        EventoConferencia conferencia = new EventoConferencia();

        conferencia.setIdEvento(idEvento);

        conferencia.setNombre(nombre);

        conferencia.setDescripcion(descripcion);

        conferencia.setFecha(fecha);

        conferencia.setRecintoAsociado(recinto);

        List<String> ponentes = new ArrayList<>();

        ponentes.add(ponentesPorDefecto);

        conferencia.setPonentes(ponentes);

        conferencia.setEstado(new EventoPublicadoState());


        System.out.println("[CONFERENCIA CREADA] ID: " + idEvento +

                " | Nombre: " + nombre +

                " | Expositor: " + ponentesPorDefecto);

        return conferencia;

    }

    @Override

    public String getTipoEvento() {

        return "Conferencia";

    }

    public String getExpositorPorDefecto() {

        return ponentesPorDefecto;
    }

    public void setExpositorPorDefecto(String expositorPorDefecto) {

        this.ponentesPorDefecto = expositorPorDefecto;

    }
    @Override

    public String toString() {

        return "ConferenciaFactory{tipo='" + getTipoEvento() + "'}";

    }

}

