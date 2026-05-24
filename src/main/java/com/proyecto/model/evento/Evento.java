package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.observer.IObservadorEvento;
import com.proyecto.patron.comportamental.state.evento.IEstadoEvento;
import java.util.ArrayList;
import java.util.List;

public abstract class Evento {
    private String idEvento;
    private String nombre;
    private String descripcion;
    private String fecha;
    private Recinto recinto;

    private IEstadoEvento estado;

    private List<IObservadorEvento> observadores = new ArrayList<>();

    public Evento() {}

    public Evento(String idEvento, String nombre, String descripcion, String fecha, Recinto recinto) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.recinto = recinto;
    }


    public String getIdEvento() {
        return idEvento;
    }
    public void setIdEvento(String idEvento) {
        this.idEvento = idEvento;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public Recinto getRecinto() {
        return recinto;
    }
    public void setRecinto(Recinto recinto) {
        this.recinto = recinto;
    }



    public IEstadoEvento getEstado() {
        return estado;
    }
    public void setEstado(IEstadoEvento estado) {
        this.estado = estado;
    }

    public void publicar() {
        if (estado != null) {
            estado.publicar(this);
        }
    }

    public void pausar() {
        if (estado != null) {
            estado.pausar(this);
        }
    }

    public void cancelar(String razon) {
        if (estado != null) {
            estado.cancelar(this, razon);
        }
    }

    public void finalizar() {
        if (estado != null) {
            estado.finalizar(this);
        }
    }


    public void borrar() {
        if (estado != null) {
            estado.borrar(this);
        }
    }


    public void agregarObservador(IObservadorEvento observador) {
        if (!observadores.contains(observador)) {
            observadores.add(observador);
        }
    }

    public void eliminarObservador(IObservadorEvento observador) {
        observadores.remove(observador);
    }

    public void limpiarObservadores() {
        observadores.clear();
    }

    public void notificarEventoPublicado() {
        System.out.println("\n=== NOTIFICACIÓN: Evento Publicado ===");
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoPublicado(this.idEvento, this.nombre);
        }
    }

    public void notificarEventoPausado() {
        System.out.println("\n=== NOTIFICACIÓN: Evento Pausado ===");
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoPausado(this.idEvento, this.nombre);
        }
    }

    public void notificarEventoCancelado(String razon) {
        System.out.println("\n=== NOTIFICACIÓN: Evento Cancelado ===");
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoCancelado(this.idEvento, this.nombre, razon);
        }
    }

    public void notificarEventoFinalizado() {
        System.out.println("\n=== NOTIFICACIÓN: Evento Finalizado ===");
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoFinalizado(this.idEvento, this.nombre);
        }
    }

    public List<IObservadorEvento> getObservadores() {
        return new ArrayList<>(observadores);
    }


    @Override
    public String toString() {
        return "Evento{" +
                "idEvento='" + idEvento + '\'' +
                ", nombre='" + nombre + '\'' +
                ", fecha='" + fecha + '\'' +
                ", estado=" + (estado != null ? estado.getDescripcion() : "N/A") +
                ", observadores=" + observadores.size() +
                '}';
    }
}