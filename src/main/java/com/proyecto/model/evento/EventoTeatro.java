package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.IEstadoEvento;
import java.util.Date;

public class EventoTeatro extends Evento {
    private String obra;
    private String director;
    private boolean asientosNumerados;
    private int duracionMin;

    public EventoTeatro() {
        super();
    }

    public EventoTeatro(String idEvento, String nombre, String categoria, String descripcion, String ciudad,
                        Date fecha, String hora, IEstadoEvento estado, String politicas, Recinto recintoAsociado,
                        String obra, String director, boolean asientosNumerados, int duracionMin) {
        super(idEvento, nombre, categoria, descripcion, ciudad, fecha, hora, estado, politicas, recintoAsociado);
        this.obra = obra;
        this.director = director;
        this.asientosNumerados = asientosNumerados;
        this.duracionMin = duracionMin;
    }

    @Override
    public void configurarEvento() {
    }
    public String getObra() {
        return this.obra;
    }
    public String getDirector() {
        return this.director;
    }
    public boolean asientosNumerados() {
        return this.asientosNumerados;
    }
    public int getDuracion() {
        return this.duracionMin;
    }
    public void setObra(String obra) {
        this.obra = obra;
    }
    public void setDirector(String director) {
        this.director = director;
    }
    public void setAsientosNumerados(boolean asientosNumerados) {
        this.asientosNumerados = asientosNumerados;
    }
    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }
}
