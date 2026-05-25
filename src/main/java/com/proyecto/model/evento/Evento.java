package com.proyecto.model.evento;

import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.patron.comportamental.state.evento.IEstadoEvento;
import com.proyecto.patron.comportamental.observer.IObservadorEvento;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public abstract class Evento {
    private String idEvento;
    private String nombre;
    private String categoria;
    private String descripcion;
    private String ciudad;
    private Date fecha;
    private String hora;
    private IEstadoEvento estado;
    private String politicas;
    private Recinto recintoAsociado;
    private List<IObservadorEvento> observadores = new ArrayList<>();

    public Evento() {}

    public Evento(String idEvento, String nombre, String categoria, String descripcion, String ciudad,
                  Date fecha, String hora, IEstadoEvento estado, String politicas, Recinto recintoAsociado) {
        this.idEvento = idEvento;
        this.nombre = nombre;
        this.categoria = categoria;
        this.descripcion = descripcion;
        this.ciudad = ciudad;
        this.fecha = fecha;
        this.hora = hora;
        this.estado = estado;
        this.politicas = politicas;
        this.recintoAsociado = recintoAsociado;
    }
    public void crearEvento() {
    }
    public void actualizarEvento() {
    }
    public void eliminarEvento() {
    }
    public void consultarEvento() {
    }
    public void publicarEvento() {
        if (this.estado != null) {
            this.estado.publicar(this);
        }
    }
    public void pausarEvento() {
        if (this.estado != null) {
            this.estado.pausar(this);
        }
    }
    public void cancelarEvento(String razon) {
        if (this.estado != null) {
            this.estado.cancelar(this, razon);
        }
    }

    public void consultarZonaDisponible() {
    }

    public void consultarAsientoDisponible() {
    }

    public void cambiarEstado(IEstadoEvento estado) {
        this.estado = estado;
    }

    public IEstadoEvento getEstado() {
        return this.estado;
    }

    public void suscribir(IObservadorEvento o) {
        this.observadores.add(o);
    }

    public void desuscribir(IObservadorEvento o) {
        this.observadores.remove(o);
    }

    public void notificarEventoPublicado() {
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoPublicado(this.idEvento, this.nombre);
        }
    }

    public void notificarEventoPausado() {
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoPausado(this.idEvento, this.nombre);
        }
    }

    public void notificarEventoCancelado(String razon) {
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoCancelado(this.idEvento, this.nombre,  razon);
        }
    }

    public void notificarEventoFinalizado() {
        for (IObservadorEvento observador : observadores) {
            observador.notificarEventoFinalizado(this.idEvento, this.nombre);
        }
    }

    public abstract void configurarEvento();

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

    public String getCategoria() {
        return categoria;
    }
    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public String getCiudad() {
        return ciudad;
    }
    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Date getFecha() {
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }
    public void setHora(String hora) {
        this.hora = hora;
    }


    public void setEstado(IEstadoEvento estado){this.estado = estado;}

    public String getPoliticas() {
        return politicas;
    }
    public void setPoliticas(String politicas) {
        this.politicas = politicas;
    }

    public Recinto getRecintoAsociado() {
        return recintoAsociado;
    }
    public void setRecintoAsociado(Recinto recintoAsociado) {
        this.recintoAsociado = recintoAsociado;
    }

    public List<IObservadorEvento> getObservadores() {
        return observadores;
    }
    public void setObservadores(List<IObservadorEvento> observadores) {
        this.observadores = observadores;
    }
}