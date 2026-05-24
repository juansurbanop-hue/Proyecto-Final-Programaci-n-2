package com.proyecto.patron.creacional.singleton;

import com.proyecto.model.usuario.Usuario;
import com.proyecto.model.usuario.Administrador;
import java.time.LocalDateTime;


public class UserSession {

    private static UserSession instancia;
    private Usuario usuarioActual;
    private LocalDateTime horaLogin;
    private LocalDateTime horaLogout;
    private boolean estaAutenticado;


    private UserSession() {
        this.estaAutenticado = false;
        System.out.println("[SINGLETON] UserSession inicializado");
    }


    public static synchronized UserSession obtenerInstancia() {
        if (instancia == null) {
            instancia = new UserSession();
        }
        return instancia;
    }


    public boolean login(Usuario usuario) {
        if (usuario == null) {
            System.out.println("[ERROR] Usuario nulo, no se puede iniciar sesión");
            return false;
        }

        this.usuarioActual = usuario;
        this.horaLogin = LocalDateTime.now();
        this.estaAutenticado = true;

        System.out.println("[LOGIN] Usuario: " + usuario.getNombreCompleto() +
                " | Hora: " + horaLogin);

        if (usuario instanceof Administrador) {
            System.out.println("[ADMIN] Se inició sesión como Administrador");
        }

        return true;
    }


    public void logout() {
        if (estaAutenticado) {
            this.horaLogout = LocalDateTime.now();
            System.out.println("[LOGOUT] Usuario: " + usuarioActual.getNombreCompleto() +
                    " | Hora: " + horaLogout);

            this.usuarioActual = null;
            this.estaAutenticado = false;
        } else {
            System.out.println("[AVISO] No hay sesión activa para cerrar");
        }
    }


    public Usuario obtenerUsuarioActual() {
        return usuarioActual;
    }


    public boolean estaAutenticado() {
        return estaAutenticado;
    }


    public boolean esAdministrador() {
        return estaAutenticado && usuarioActual instanceof Administrador;
    }


    public LocalDateTime obtenerHoraLogin() {
        return horaLogin;
    }


    public LocalDateTime obtenerHoraLogout() {
        return horaLogout;
    }

    public long obtenerTiempoSesionMinutos() {
        if (!estaAutenticado || horaLogin == null) {
            return 0;
        }

        LocalDateTime ahora = LocalDateTime.now();
        return java.time.temporal.ChronoUnit.MINUTES.between(horaLogin, ahora);
    }

    public String obtenerInformacionSesion() {
        StringBuilder sb = new StringBuilder();
        sb.append("\n--- INFORMACIÓN DE SESIÓN ---\n");

        if (estaAutenticado) {
            sb.append("Estado: Activo\n");
            sb.append("Usuario: ").append(usuarioActual.getNombreCompleto()).append("\n");
            sb.append("ID: ").append(usuarioActual.getIdUsuario()).append("\n");
            sb.append("Email: ").append(usuarioActual.getCorreoElectronico()).append("\n");
            sb.append("Tipo: ").append(esAdministrador() ? "Administrador" : "Usuario").append("\n");
            sb.append("Login: ").append(horaLogin).append("\n");
            sb.append("Tiempo activo: ").append(obtenerTiempoSesionMinutos()).append(" minutos\n");
        } else {
            sb.append("Estado: Sin sesión activa\n");
        }

        sb.append("--- FIN SESIÓN ---\n");
        return sb.toString();
    }

    public void reiniciar() {
        if (estaAutenticado) {
            logout();
        }
        usuarioActual = null;
        horaLogin = null;
        horaLogout = null;
        System.out.println("[REINICIO] Sesión reiniciada");
    }

    @Override
    public String toString() {
        return "UserSession{" +
                "autenticado=" + estaAutenticado +
                ", usuario=" + (usuarioActual != null ? usuarioActual.getNombreCompleto() : "ninguno") +
                ", horaLogin=" + horaLogin +
                '}';
    }
}