package com.proyecto.model.entrada;

import com.proyecto.model.evento.Evento;
import com.proyecto.model.ubicacion.Asiento;

public class Entrada {
    private String idEntrada;
    private Evento evento;
    private Asiento asiento;
    private double precioBaseCalculado;

    public Entrada() {}

    public Entrada(String idEntrada, Evento evento, Asiento asiento, double precioBaseCalculado) {
        this.idEntrada = idEntrada;
        this.evento = evento;
        this.asiento = asiento;
        this.precioBaseCalculado = precioBaseCalculado;
    }

    public String getIdEntrada() {
        return idEntrada;
    }
    public void setIdEntrada(String idEntrada) {
        this.idEntrada = idEntrada;
    }

    public Evento getEvento() {
        return evento;
    }
    public void setEvento(Evento evento) {
        this.evento = evento;
    }

    public Asiento getAsiento() {
        return asiento;
    }
    public void setAsiento(Asiento asiento) {
        this.asiento = asiento;
    }

    public double getPrecioBaseCalculado() {
        return precioBaseCalculado;
    }
    public void setPrecioBaseCalculado(double precioBaseCalculado) {
        this.precioBaseCalculado = precioBaseCalculado;
    }
}
