package com.proyecto.model.ubicacion;

public class Asiento {
    private String idAsiento;
    private String numero;
    private String fila;
    private EstadoAsiento estado;

    public Asiento() {}

    public Asiento(String idAsiento, String numero, String fila, EstadoAsiento estado) {
        this.idAsiento = idAsiento;
        this.numero = numero;
        this.fila = fila;
        this.estado = estado;
    }

    public String getIdAsiento() {
        return idAsiento;
    }
    public void setIdAsiento(String idAsiento) {
        this.idAsiento = idAsiento;
    }

    public String getNumero() {
        return numero;
    }
    public void setNumero(String numero) {
        this.numero = numero;
    }

    public String getFila() {
        return fila;
    }
    public void setFila(String fila) {
        this.fila = fila;
    }

    public EstadoAsiento getEstado() {
        return estado;
    }
    public void setEstado(EstadoAsiento estado) {
        this.estado = estado;
    }
}
