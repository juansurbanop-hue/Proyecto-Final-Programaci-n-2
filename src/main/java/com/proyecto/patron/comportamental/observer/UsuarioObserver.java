package com.proyecto.patron.comportamental.observer;

import com.proyecto.model.usuario.Usuario;

public class UsuarioObserver implements IObservadorEvento {

    private Usuario usuario;

    public UsuarioObserver(Usuario usuario) {
        this.usuario = usuario;
    }

    @Override
    public void notificarEventoPublicado(String idEvento, String nombreEvento) {
        System.out.println("[NOTIFICACIÓN USUARIO] " + usuario.getNombreCompleto() +
                " - El evento que te interesa está disponible: " + nombreEvento);
        System.out.println("   Email: " + usuario.getCorreoElectronico());
        enviarCorreoUsuario("Evento Publicado", "El evento " + nombreEvento + " ya está disponible para compra");
    }

    @Override
    public void notificarEventoPausado(String idEvento, String nombreEvento) {
        System.out.println("[NOTIFICACIÓN USUARIO - IMPORTANTE] " + usuario.getNombreCompleto() +
                " - El evento ha sido pausado: " + nombreEvento);
        System.out.println("   Email: " + usuario.getCorreoElectronico());
        enviarCorreoUsuario("Evento Pausado", "El evento " + nombreEvento + " ha sido temporalmente pausado");
    }

    @Override
    public void notificarEventoCancelado(String idEvento, String nombreEvento, String razon) {
        System.out.println("[NOTIFICACIÓN USUARIO - CRÍTICA] " + usuario.getNombreCompleto() +
                " - El evento ha sido CANCELADO: " + nombreEvento);
        System.out.println("   Razón: " + razon);
        System.out.println("   Email: " + usuario.getCorreoElectronico());
        System.out.println("   ACCIÓN: Se procesará el reembolso a tu cuenta");
        enviarCorreoUsuario("Evento Cancelado",
                "Lamentamos informarte que el evento " + nombreEvento +
                        " ha sido cancelado. Razón: " + razon + ". Se procesará un reembolso completo.");
    }

    @Override
    public void notificarEventoFinalizado(String idEvento, String nombreEvento) {
        System.out.println("[NOTIFICACIÓN USUARIO] " + usuario.getNombreCompleto() +
                " - El evento ha terminado: " + nombreEvento);
        System.out.println("   Email: " + usuario.getCorreoElectronico());
        enviarCorreoUsuario("Evento Finalizado",
                "Gracias por asistir a " + nombreEvento + ". ¡Esperamos haberte visto allí!");
    }

    private void enviarCorreoUsuario(String asunto, String cuerpo) {
        System.out.println("   [EMAIL ENVIADO] Para: " + usuario.getCorreoElectronico() +
                " | Asunto: " + asunto);
        System.out.println("   [EMAIL CUERPO] " + cuerpo);
    }

    public Usuario getUsuario() {
        return usuario;
    }
}