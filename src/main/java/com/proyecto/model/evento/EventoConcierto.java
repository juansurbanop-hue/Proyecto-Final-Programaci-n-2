package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.IEstadoEvento;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class EventoConcierto extends Evento {
    private List<String> artistas = new ArrayList<>();
    private String generoMusica;
    private int duracionMin;
    private boolean tieneAforo;

    public EventoConcierto() {
        super();
    }

    public EventoConcierto(String idEvento, String nombre, String categoria, String descripcion, String ciudad,
                           Date fecha, String hora, IEstadoEvento estado, String politicas, Recinto recintoAsociado,
                           List<String> artistas, String generoMusica, int duracionMin, boolean tieneAforo) {
        super(idEvento, nombre, categoria, descripcion, ciudad, fecha, hora, estado, politicas, recintoAsociado);
        this.artistas = artistas;
        this.generoMusica = generoMusica;
        this.duracionMin = duracionMin;
        this.tieneAforo = tieneAforo;
    }

    @Override
    public void configurarEvento() {
    }

    public List<String> getArtistas() {
        return this.artistas;
    }
    public void setGenero(String g) {
        this.generoMusica = g;
    }
    public int getDuracion() {
        return this.duracionMin;
    }
    public boolean tieneAforo() {
        return this.tieneAforo;
    }
    public void setArtistas(List<String> artistas) {
        this.artistas = artistas;
    }
    public String getGeneroMusica() {
        return generoMusica;
    }
    public void setGeneroMusica(String generoMusica) {
        this.generoMusica = generoMusica;
    }
    public int getDuracionMin() {
        return duracionMin;
    }
    public void setDuracionMin(int duracionMin) {
        this.duracionMin = duracionMin;
    }
    public void setTieneAforo(boolean tieneAforo) {
        this.tieneAforo = tieneAforo;
    }
    public void addArtista(String artista) {
        this.artistas.add(artista);
    }
}
