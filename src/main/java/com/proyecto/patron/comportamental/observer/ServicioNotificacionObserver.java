package com.proyecto.patron.comportamental.observer;

public class ServicioNotificacionObserver implements IObservadorEvento {

    private String nombreServicio;
    private int totalNotificacionesEnviadas;

    public ServicioNotificacionObserver(String nombreServicio) {
        this.nombreServicio = nombreServicio;
        this.totalNotificacionesEnviadas = 0;
    }

    @Override
    public void notificarEventoPublicado(String idEvento, String nombreEvento) {
        totalNotificacionesEnviadas++;
        System.out.println("[SERVICIO NOTIFICACIÓN: " + nombreServicio + "] " +
                "Evento publicado registrado");
        registrarEnBaseDatos("EVENTO_PUBLICADO", idEvento, nombreEvento);
        enviarNotificacionMulticanal(idEvento, "PUBLICADO", nombreEvento);
    }

    @Override
    public void notificarEventoPausado(String idEvento, String nombreEvento) {
        totalNotificacionesEnviadas++;
        System.out.println("[SERVICIO NOTIFICACIÓN: " + nombreServicio + "] " +
                "Evento pausado registrado");
        registrarEnBaseDatos("EVENTO_PAUSADO", idEvento, nombreEvento);
        enviarNotificacionMulticanal(idEvento, "PAUSADO", nombreEvento);
    }

    @Override
    public void notificarEventoCancelado(String idEvento, String nombreEvento, String razon) {
        totalNotificacionesEnviadas++;
        System.out.println("[SERVICIO NOTIFICACIÓN: " + nombreServicio + "] " +
                "ALERTA: Evento cancelado");
        registrarEnBaseDatos("EVENTO_CANCELADO", idEvento, nombreEvento + " - Razón: " + razon);
        enviarNotificacionMulticanal(idEvento, "CANCELADO", nombreEvento);
        enviarAlertaCritica(idEvento, nombreEvento, razon);
    }

    @Override
    public void notificarEventoFinalizado(String idEvento, String nombreEvento) {
        totalNotificacionesEnviadas++;
        System.out.println("[SERVICIO NOTIFICACIÓN: " + nombreServicio + "] " +
                "Evento finalizado registrado");
        registrarEnBaseDatos("EVENTO_FINALIZADO", idEvento, nombreEvento);
        enviarNotificacionMulticanal(idEvento, "FINALIZADO", nombreEvento);
    }

    private void registrarEnBaseDatos(String tipoEvento, String idEvento, String detalles) {
        System.out.println("   [DB NOTIFICACIONES] INSERT: tipo='" + tipoEvento +
                "', evento_id='" + idEvento + "', detalles='" + detalles +
                "', timestamp=" + System.currentTimeMillis());
    }

    private void enviarNotificacionMulticanal(String idEvento, String estado, String nombreEvento) {
        System.out.println("   [MULTICANAL] Email ✓ | SMS ✓ | Push Notification ✓ | Webhook ✓");
        System.out.println("   [EVENTO] ID: " + idEvento + " | Estado: " + estado +
                " | Nombre: " + nombreEvento);
    }

    private void enviarAlertaCritica(String idEvento, String nombreEvento, String razon) {
        System.out.println("   [ALERTA CRÍTICA - ENVIADA A TODOS LOS CANALES]");
        System.out.println("   Evento: " + nombreEvento + " (" + idEvento + ")");
        System.out.println("   Razón: " + razon);
        System.out.println("   Se notificará a todos los usuarios con entradas compradas");
    }

    public String getNombreServicio() {
        return nombreServicio;
    }

    public int getTotalNotificacionesEnviadas() {
        return totalNotificacionesEnviadas;
    }
}