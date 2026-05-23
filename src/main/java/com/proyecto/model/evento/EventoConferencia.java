package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.IEstadoEvento;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EventoConferencia extends Evento {
    private List<String> ponentes = new ArrayList<>();
    private String tematica;
    private boolean entradaGeneral;
    private String modalidad;

    public EventoConferencia() {
        super();
    }

    public EventoConferencia(String idEvento, String nombre, String categoria, String descripcion, String ciudad,
                             Date fecha, String hora, IEstadoEvento estado, String politicas, Recinto recintoAsociado,
                             List<String> ponentes, String tematica, boolean entradaGeneral, String modalidad) {
        super(idEvento, nombre, categoria, descripcion, ciudad, fecha, hora, estado, politicas, recintoAsociado);
        this.ponentes = ponentes;
        this.tematica = tematica;
        this.entradaGeneral = entradaGeneral;
        this.modalidad = modalidad;
    }

    @Override
    public void configurarEvento() {
    }

    public List<String> getPonentes() {
        return this.ponentes;
    }
    public String getTematica() {
        return this.tematica;
    }
    public String getModalidad() {
        return this.modalidad;
    }
    public boolean entradaGeneral() {
        return this.entradaGeneral;
    }
    public void setPonentes(List<String> ponentes) {
        this.ponentes = ponentes;
    }
    public void setTematica(String tematica) {
        this.tematica = tematica;
    }
    public void setEntradaGeneral(boolean entradaGeneral) {
        this.entradaGeneral = entradaGeneral;
    }
    public void setModalidad(String modalidad) {
        this.modalidad = modalidad;
    }
    public void addPonente(String ponente) {
        this.ponentes.add(ponente);
    }
}
