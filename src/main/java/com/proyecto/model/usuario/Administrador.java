package com.proyecto.model.usuario;

public class Administrador extends Usuario {
    private String codigoEmpleado;

    public Administrador() {
        super();
    }

    public Administrador(String idUsuario, String nombreCompleto, String correoElectronico, String telefono, String codigoEmpleado) {
        super(idUsuario, nombreCompleto, correoElectronico, telefono);
        this.codigoEmpleado = codigoEmpleado;
    }

    public String getCodigoEmpleado() {
        return codigoEmpleado;
    }
    public void setCodigoEmpleado(String codigoEmpleado) {
        this.codigoEmpleado = codigoEmpleado;
    }
}