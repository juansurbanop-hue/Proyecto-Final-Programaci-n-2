package com.proyecto.model.ubicacion;

public class Asiento {
    private String idAsiento;
      private String fila;
    private int numero;
    private EstadoAsiento estado;
    private Zona zona;

    public Asiento() {}

    public Asiento(String idAsiento, String fila, int numero, EstadoAsiento estado, Zona zona) {
        this.idAsiento = idAsiento;
        this.fila = fila;
        this.numero = numero;
        this.estado = estado;
        this.zona = zona;
    }

    public void crearAsiento() {
    }
    public void actualizarAsiento() {
    }
    public void eliminarAsiento() {
    }
    public void consultarAsiento() {
    }
    public void cambiarEstadoAsiento(EstadoAsiento e) {
        this.estado = e;
    }

    public boolean consultarDisponibilidadAsiento() {
        return this.estado == EstadoAsiento.DISPONIBLE;
    }

    public boolean reservarAsiento() {
        if (this.estado == EstadoAsiento.DISPONIBLE) {
            this.estado = EstadoAsiento.RESERVADO;
            return true;
        }
        return false;
    }

    public boolean liberarAsiento() {
        if (this.estado == EstadoAsiento.RESERVADO) {
            this.estado = EstadoAsiento.DISPONIBLE;
            return true;
        }
        return false;
    }

    public String getIdAsiento() {
        return idAsiento;
    }
    public void setIdAsiento(String idAsiento) {
        this.idAsiento = idAsiento;
    }

    public String getFila() {
        return fila;
    }
    public void setFila(String fila) {
        this.fila = fila;
    }

    public int getNumero() {
        return numero;
    }
    public void setNumero(int numero) {
        this.numero = numero;
    }

    public EstadoAsiento getEstado() {
        return estado;
    }
    public void setEstado(EstadoAsiento estado) {
        this.estado = estado;
    }

    public Zona getZona() {
        return zona;
    }
    public void setZona(Zona zona) {
        this.zona = zona;
    }
}