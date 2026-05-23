package com.proyecto.model.incidencia;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import java.util.Date;

public class Incidencia {

    private String idIncidencia;
    private TipoIncidencia tipo;
    private String descripcion;
    private Date fecha;
    private Evento eventoAfectado;
    private Compra compraAfectada;
    private Usuario usuarioAfectado;

    public Incidencia() {}

    public Incidencia(String idIncidencia, TipoIncidencia tipo, String descripcion, Date fecha,
                      Evento eventoAfectado, Compra compraAfectada, Usuario usuarioAfectado) {
        this.idIncidencia = idIncidencia;
        this.tipo = tipo;
        this.descripcion = descripcion;
        this.fecha = fecha;
        this.eventoAfectado = eventoAfectado;
        this.compraAfectada = compraAfectada;
        this.usuarioAfectado = usuarioAfectado;
    }

    public void registrarIncidencia() {
    }
    public void actualizarIncidencia() {
    }
    public void asociarIncidenciaEvento(Evento e) {
        this.eventoAfectado = e;
    }
    public void asociarIncidenciaCompra(Compra c) {
        this.compraAfectada = c;
    }
    public void consultarIncidenciaFecha(Date inicio, Date fin) {
    }
    public void consultarIncidenciaTipo(TipoIncidencia t) {
    }
    public String getIdIncidencia() {
        return idIncidencia;
    }
    public void setIdIncidencia(String idIncidencia) {
        this.idIncidencia = idIncidencia;
    }
    public TipoIncidencia getTipo() {
        return tipo;
    }
    public void setTipo(TipoIncidencia tipo) {
        this.tipo = tipo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public Date getFecha() {
        return fecha;
    }
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }
    public Evento getEventoAfectado() {
        return eventoAfectado;
    }
    public void setEventoAfectado(Evento eventoAfectado) {
        this.eventoAfectado = eventoAfectado;
    }
    public Compra getCompraAfectada() {
        return compraAfectada;
    }
    public void setCompraAfectada(Compra compraAfectada) {
        this.compraAfectada = compraAfectada;
    }
    public Usuario getUsuarioAfectado() {
        return usuarioAfectado;
    }
    public void setUsuarioAfectado(Usuario usuarioAfectado) {
        this.usuarioAfectado = usuarioAfectado;
    }
}
