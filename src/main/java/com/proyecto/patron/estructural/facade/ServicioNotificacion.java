package com.proyecto.patron.estructural.facade;

import com.proyecto.model.usuario.Usuario;

public class ServicioNotificacion {
    private Usuario usuario;
    private String canal;

    public ServicioNotificacion() {}

    public void notificarConfirmacion(Usuario u) {
        if (u == null) return;
        System.out.println("[Notificacion] Compra confirmada para: "
                + u.getNombre());
    }

    public void notificarCancelacion(Usuario u) {
        if (u == null) return;
        System.out.println("[Notificacion] Compra cancelada para: "
                + u.getNombre());
    }

    public void notificarError(Usuario u) {
        if (u == null) return;
        System.out.println("[Notificacion] Error en compra para: "
                + u.getNombre());
    }
}
