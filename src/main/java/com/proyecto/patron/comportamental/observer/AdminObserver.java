package com.proyecto.patron.comportamental.observer;

import com.proyecto.model.usuario.Administrador;

public class AdminObserver implements IObservadorEvento {

    private Administrador administrador;

    public AdminObserver(Administrador administrador) {
        this.administrador = administrador;
    }

    @Override
    public void notificarEventoPublicado(String idEvento, String nombreEvento) {
        System.out.println("[ADMIN NOTIFICACIÓN] " + administrador.getNombreCompleto() +
                " - Evento publicado: " + nombreEvento + " (" + idEvento + ")");
        System.out.println("   Email enviado a: " + administrador.getCorreoElectronico());
        registrarLogAdministrativo("EVENTO_PUBLICADO", idEvento, nombreEvento);
    }

    @Override
    public void notificarEventoPausado(String idEvento, String nombreEvento) {
        System.out.println("[ADMIN NOTIFICACIÓN] " + administrador.getNombreCompleto() +
                " - Evento pausado: " + nombreEvento + " (" + idEvento + ")");
        System.out.println("   Email enviado a: " + administrador.getCorreoElectronico());
        registrarLogAdministrativo("EVENTO_PAUSADO", idEvento, nombreEvento);
    }

    @Override
    public void notificarEventoCancelado(String idEvento, String nombreEvento, String razon) {
        System.out.println("[ADMIN NOTIFICACIÓN - CRÍTICA] " + administrador.getNombreCompleto() +
                " - Evento cancelado: " + nombreEvento + " (" + idEvento + ")");
        System.out.println("   Razón: " + razon);
        System.out.println("   Email enviado a: " + administrador.getCorreoElectronico());
        registrarLogAdministrativo("EVENTO_CANCELADO", idEvento, nombreEvento + " - Razón: " + razon);
    }

    @Override
    public void notificarEventoFinalizado(String idEvento, String nombreEvento) {
        System.out.println("[ADMIN NOTIFICACIÓN] " + administrador.getNombreCompleto() +
                " - Evento finalizado: " + nombreEvento + " (" + idEvento + ")");
        System.out.println("   Email enviado a: " + administrador.getCorreoElectronico());
        registrarLogAdministrativo("EVENTO_FINALIZADO", idEvento, nombreEvento);
    }

    private void registrarLogAdministrativo(String tipoEvento, String idEvento, String detalles) {
        System.out.println("   [LOG ADMINISTRATIVO] Tipo: " + tipoEvento +
                " | Evento: " + idEvento + " | Detalles: " + detalles +
                " | Admin: " + administrador.getCodigoEmpleado());
    }

    public Administrador getAdministrador() {
        return administrador;
    }
}