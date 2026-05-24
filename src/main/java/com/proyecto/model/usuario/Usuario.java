package com.proyecto.model.usuario;

public class Usuario {
    private String idUsuario;
    private String nombre;
    private String correo;
    private String telefono;
    private String metodoDePago;
    private String rol;
    private String contrasena;

    public Usuario() {}

    public Usuario(String idUsuario, String nombre, String correo, String telefono, String metodoDePago, String rol, String contrasena) {
        this.idUsuario = idUsuario;
        this.nombre = nombre;
        this.correo = correo;
        this.telefono = telefono;
        this.metodoDePago = metodoDePago;
        this.rol = rol;
        this.contrasena = contrasena;
    }

    public void registrarse() {}
    public void iniciarSesion() {}
    public void gestionarPerfil() {}
    public void gestionarMetodoPago() {}
    public void explorarEventos() {}
    public void consultarDetalleEvento() {}
    public void seleccionarEntrada() {}
    public void crearCompra() {}
    public void modificarCompra() {}
    public void cancelarCompra() {}
    public void pagar() {}
    public void consultarComprobante() {}
    public void verEstadoCompra() {}
    public void agregarServicioAdicional() {}
    public void historialCompras() {}
    public void descargarReporte() {}
    public void cerrarSesion() {}

    public String getIdUsuario() { return idUsuario; }
    public void setIdUsuario(String idUsuario) { this.idUsuario = idUsuario; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getTelefono() { return telefono; }
    public void setTelefono(String telefono) { this.telefono = telefono; }

    public String getMetodoDePago() { return metodoDePago; }
    public void setMetodoDePago(String metodoDePago) { this.metodoDePago = metodoDePago; }

    public String getRol() { return rol; }
    public void setRol(String rol) { this.rol = rol; }

    public String getContrasena() { return contrasena; }
    public void setContrasena(String contrasena) { this.contrasena = contrasena; }
}