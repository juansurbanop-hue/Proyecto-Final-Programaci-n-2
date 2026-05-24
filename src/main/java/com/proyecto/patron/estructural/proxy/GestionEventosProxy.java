package com.proyecto.patron.estructural.proxy;

import com.proyecto.model.evento.Evento;
import com.proyecto.patron.creacional.singleton.UserSession;

import java.util.Map;

public class GestionEventosProxy implements IGestionEventos {

    private final GestionEventosReal gestionReal;
    private final UserSession sesion;

    public GestionEventosProxy() {
        this.gestionReal = new GestionEventosReal();
        this.sesion      = UserSession.getInstance();
    }

    // ── Verificación de permisos ─────────────────────────────
    private boolean verificarPermiso() {
        if (!sesion.isActiva()) {
            System.out.println("[Proxy] ❌ No hay sesión activa.");
            return false;
        }
        if (!"ADMIN".equalsIgnoreCase(sesion.getRol())) {
            System.out.println("[Proxy] ❌ Permiso denegado. Se requiere rol ADMIN.");
            return false;
        }
        return true;
    }

    @Override
    public Evento crearEvento(Map<String, String> datos) {
        if (!verificarPermiso()) return null;
        System.out.println("[Proxy] ✅ Permiso concedido — creando evento");
        return gestionReal.crearEvento(datos);
    }

    @Override
    public boolean actualizarEvento(String id, Map<String, String> datos) {
        if (!verificarPermiso()) return false;
        System.out.println("[Proxy] ✅ Permiso concedido — actualizando evento");
        return gestionReal.actualizarEvento(id, datos);
    }

    @Override
    public boolean eliminarEvento(String id) {
        if (!verificarPermiso()) return false;
        System.out.println("[Proxy] ✅ Permiso concedido — eliminando evento");
        return gestionReal.eliminarEvento(id);
    }

    @Override
    public boolean publicarEvento(String id) {
        if (!verificarPermiso()) return false;
        System.out.println("[Proxy] ✅ Permiso concedido — publicando evento");
        return gestionReal.publicarEvento(id);
    }

    @Override
    public boolean cancelarEvento(String id) {
        if (!verificarPermiso()) return false;
        System.out.println("[Proxy] ✅ Permiso concedido — cancelando evento");
        return gestionReal.cancelarEvento(id);
    }

    @Override
    public boolean liberarAsiento(String id) {
        if (!verificarPermiso()) return false;
        System.out.println("[Proxy] ✅ Permiso concedido — liberando asiento");
        return gestionReal.liberarAsiento(id);
    }
}
