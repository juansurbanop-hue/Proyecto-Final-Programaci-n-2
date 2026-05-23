package com.proyecto.model.incidencia;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.usuario.Usuario;

public class Incidencia {
    private String idIncidencia;
    private Compra compra;
    private Usuario usuarioReporta;
    private String descripcion;
    private TipoIncidencia tipo;
    private String fecha;

    public Incidencia() {}

    public Incidencia(String idIncidencia, Compra compra, Usuario usuarioReporta, String descripcion, TipoIncidencia tipo, String fecha) {
        this.idIncidencia = idIncidencia;
        this.compra = compra;
        this.usuarioReporta = usuarioReporta;
        this.descripcion = descripcion;
        this.tipo = tipo;
        this.fecha = fecha;
    }

    public String getIdIncidencia() {
        return idIncidencia;
    }
    public void setIdIncidencia(String idIncidencia) {
        this.idIncidencia = idIncidencia;
    }

    public Compra getCompra() {
        return compra;
    }
    public void setCompra(Compra compra) {
        this.compra = compra;
    }

    public Usuario getUsuarioReporta() {
        return usuarioReporta;
    }
    public void setUsuarioReporta(Usuario usuarioReporta) {
        this.usuarioReporta = usuarioReporta;
    }

    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public TipoIncidencia getTipo() {
        return tipo;
    }
    public void setTipo(TipoIncidencia tipo) {
        this.tipo = tipo;
    }

    public String getFecha() {
        return fecha;
    }
    public void setFecha(String fecha) {
        this.fecha = fecha;
    }
}
