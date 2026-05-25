package com.proyecto.patron.creacional.singleton;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.incidencia.Incidencia;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.model.usuario.Usuario;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class GestorDatos {
    private static GestorDatos instancia;

    private final List<Evento>     eventos     = new ArrayList<>();
    private final List<Compra>     compras     = new ArrayList<>();
    private final List<Usuario>    usuarios    = new ArrayList<>();
    private final List<Recinto>    recintos    = new ArrayList<>();
    private final List<Incidencia> incidencias = new ArrayList<>();

    private GestorDatos() {}

    public static synchronized GestorDatos getInstance() {
        if (instancia == null) {
            instancia = new GestorDatos();
        }
        return instancia;
    }

    // ── Eventos ─────────────────────────────────────────────
    public List<Evento> getEventos()      { return eventos; }
    public void agregarEvento(Evento e)   { eventos.add(e); }
    public void eliminarEvento(String id) {
        eventos.removeIf(e -> e.getIdEvento().equals(id));
    }
    public Optional<Evento> buscarEventoPorId(String id) {
        return eventos.stream()
                .filter(e -> e.getIdEvento().equals(id))
                .findFirst();
    }

    // ── Compras ─────────────────────────────────────────────
    public List<Compra> getCompras()    { return compras; }
    public void agregarCompra(Compra c) { compras.add(c); }

    // ── Usuarios ────────────────────────────────────────────
    public List<Usuario> getUsuarios()    { return usuarios; }
    public void agregarUsuario(Usuario u) { usuarios.add(u); }

    // ── Recintos ────────────────────────────────────────────
    public List<Recinto> getRecintos()      { return recintos; }
    public void agregarRecinto(Recinto r)   { recintos.add(r); }

    // ── Asientos ────────────────────────────────────────────
    public Optional<Asiento> buscarAsientoPorId(String id) {
        return recintos.stream()
                .flatMap(r -> r.getConjuntoZonas().stream())
                .flatMap(z -> z.getConfiguracionAsientos().stream())
                .filter(a -> a.getIdAsiento().equals(id))
                .findFirst();
    }

    // ── Incidencias ─────────────────────────────────────────
    public List<Incidencia> getIncidencias()    { return incidencias; }
    public void agregarIncidencia(Incidencia i) { incidencias.add(i); }
}
