package com.proyecto.model.usuario;

public class Administrador {
    private String idAdministrador;
    private String nombre;
    private String correo;
    private String codigoEmpleado;
    private String contrasena;

    public Administrador() {}

    public Administrador(String idAdministrador, String nombre, String correo, String codigoEmpleado, String contrasena) {
        this.idAdministrador = idAdministrador;
        this.nombre = nombre;
        this.correo = correo;
        this.codigoEmpleado = codigoEmpleado;
        this.contrasena = contrasena;
    }

    // --- MÉTODOS DEL UML ---
    public void gestionarUsuario() {}
    public void crearEvento() {}
    public void actualizarEvento() {}
    public void eliminarEvento() {}
    public void listarEvento() {}
    public void publicarEvento() {}
    public void pausarEvento() {}
    public void cancelarEvento() {}
    public void crearRecinto() {}
    public void crearZona() {}
    public void actualizarRecinto() {}
    public void actualizarZona() {}
    public void eliminarRecinto() {}
    public void eliminarZona() {}
    public void listarRecinto() {}
    public void listarZona() {}
    public void habilitarAsiento() {}
    public void bloquearAsiento() {}
    public void liberarAsiento() {}
    public void consultarAsiento() {}
    public void consultarCompra() {}
    public void reasignarAsiento() {}
    public void cancelarCompra() {}
    public void registrarReembolso() {}
    public void registrarIncidenciaEvento() {}
    public void registrarIncidenciaCompra() {}
    public void registrarCambiosEvento() {}
    public void registrarCambiosCompra() {}
    public void ventasPorPeriodo() {}
    public void ocupacionPorZona() {}
    public void ingresosAdicionales() {}
    public void cerrarSesion() {}

    // --- GETTERS Y SETTERS ---
    public String getIdAdministrador() { return idAdministrador; }
    public void setIdAdministrador(String idAdministrador) { this.idAdministrador = idAdministrador; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreoElectronico() { return correo; }
    public void setCorreoElectronico(String correoElectronico) { this.correo = correoElectronico; }

    public String getCodigoEmpleado() { return codigoEmpleado; }
    public void setCodigoEmpleado(String codigoEmpleado) { this.codigoEmpleado = codigoEmpleado; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}