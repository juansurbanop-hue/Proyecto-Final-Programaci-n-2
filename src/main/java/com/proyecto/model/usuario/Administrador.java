package com.proyecto.model.usuario;

public class Administrador {
    private String idAdministrador;
    private String nombre;
    private String correoElectronico;
    private String codigoEmpleado;

    public Administrador() {}

    public Administrador(String idAdministrador, String nombre) {
        this.idAdministrador = idAdministrador;
        this.nombre = nombre;
        this.correoElectronico = correoElectronico;
        this.codigoEmpleado = codigoEmpleado;
    }

    public void gestionarUsuario() {
    }
    public void crearEvento() {
    }
    public void actualizarEvento() {
    }
    public void eliminarEvento() {
    }
    public void listarEvento() {
    }
    public void publicarEvento() {
    }
    public void pausarEvento() {
    }
    public void cancelarEvento() {
    }
    public void crearRecinto() {
    }
    public void crearZona() {
    }
    public void actualizarRecinto() {
    }
    public void actualizarZona() {
    }
    public void eliminarRecinto() {
    }
    public void eliminarZona() {
    }
    public void listarRecinto() {
    }
    public void listarZona() {
    }
    public void habilitarAsiento() {
    }
    public void bloquearAsiento() {
    }
    public void liberarAsiento() {
    }
    public void consultarAsiento() {
    }
    public void consultarCompra() {
    }
    public void reasignarAsiento() {
    }
    public void cancelarCompra() {
    }
    public void registrarReembolso() {
    }
    public void registrarIncidenciaEvento() {
    }
    public void registrarIncidenciaCompra() {
    }
    public void registrarCambiosEvento() {
    }
    public void registrarCambiosCompra() {
    }
    public void ventasPorPeriodo() {
    }
    public void ocupacionPorZona() {
    }
    public void ingresosAdicionales() {
    }
    public void cerrarSesion() {
    }

    public String getIdAdministrador() {
        return idAdministrador;
    }
    public void setIdAdministrador(String idAdministrador) {
        this.idAdministrador = idAdministrador;
    }

    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getCorreoElectronico() { return correoElectronico; }
    public void setCorreoElectronico(String correoElectronico) {
        this.correoElectronico = correoElectronico;
    }

    public String getCodigoEmpleado()    { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }

}