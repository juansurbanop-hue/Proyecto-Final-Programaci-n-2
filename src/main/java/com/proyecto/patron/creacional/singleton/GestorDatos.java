package com.proyecto.patron.creacional.singleton;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.incidencia.Incidencia;
import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.Recinto;
import com.proyecto.model.usuario.Usuario;

import java.io.*;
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

    private static final String ARCHIVO_TXT = "datos_plataforma.txt";

    private GestorDatos() {}

    public static synchronized GestorDatos getInstance() {
        if (instancia == null) {
            instancia = new GestorDatos();
        }
        return instancia;
    }

    public void guardarDatosTxt() {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ARCHIVO_TXT))) {
            for (Usuario u : usuarios) {
                writer.write("USUARIO|" +
                        u.getIdUsuario() + "|" +
                        u.getNombre() + "|" +
                        u.getCorreo() + "|" +
                        u.getTelefono() + "|" +
                        u.getMetodoDePago() + "|" +
                        u.getRol() + "|" +
                        u.getContrasena());
                writer.newLine();
            }
            System.out.println(" Todos los cambios se guardaron con éxito en '" + ARCHIVO_TXT + "'.");
        } catch (IOException e) {
            System.err.println(" No se pudieron guardar los datos: " + e.getMessage());
        }
    }

    public void cargarDatosTxt() {
        File archivo = new File(ARCHIVO_TXT);
        if (!archivo.exists()) {
            System.out.println(" No existe historial previo. Se inicializará la base de datos limpia.");
            return;
        }

        usuarios.clear();
        try (BufferedReader reader = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] partes = linea.split("\\|");
                if (partes.length > 0 && partes[0].equals("USUARIO")) {
                    if (partes.length >= 8) {
                        Usuario u = getUsuario(partes);
                        usuarios.add(u);
                    }
                }
            }
            System.out.println(" Estado restaurado con éxito. Se cargaron " + usuarios.size() + " usuarios desde el TXT.");
        } catch (IOException e) {
            System.err.println(" Fallo al leer el archivo de persistencia: " + e.getMessage());
        }
    }
    public void actualizarUsuario(Usuario usuarioActualizado) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getIdUsuario().equals(usuarioActualizado.getIdUsuario())) {
                usuarios.set(i, usuarioActualizado);
                return;
            }
        }
    }

    private static Usuario getUsuario(String[] partes) {
        String id = partes[1];
        String nombre = partes[2];
        String correo = partes[3];
        String telefono = partes[4];
        String metodoPago = partes[5];
        String rol = partes[6];
        String contrasena = partes[7];

        return new Usuario(id, nombre, correo, telefono, metodoPago, rol, contrasena);
    }

    public List<Evento> getEventos()      { return eventos; }
    public void agregarEvento(Evento e)   { eventos.add(e); }
    public void eliminarEvento(String id) {
        eventos.removeIf(e -> e.getIdEvento().equals(id));
    }
    public Optional<Evento> buscarEventoPorId(String id) {
        return eventos.stream().filter(e -> e.getIdEvento().equals(id)).findFirst();
    }

    public List<Compra> getCompras()    { return compras; }
    public void agregarCompra(Compra c) { compras.add(c); }

    public List<Usuario> getUsuarios()    { return usuarios; }
    public void agregarUsuario(Usuario u) { usuarios.add(u); }

    public Optional<Usuario> buscarUsuarioPorCorreo(String correo) {
        return usuarios.stream()
                .filter(u -> u.getCorreo().equalsIgnoreCase(correo))
                .findFirst();
    }

    public List<Recinto> getRecintos()      { return recintos; }
    public void agregarRecinto(Recinto r)   { recintos.add(r); }

    public Optional<Asiento> buscarAsientoPorId(String id) {
        return recintos.stream()
                .flatMap(r -> r.getConjuntoZonas().stream())
                .flatMap(z -> z.getConfiguracionAsientos().stream())
                .filter(a -> a.getIdAsiento().equals(id))
                .findFirst();
    }

    public List<Incidencia> getIncidencias()    { return incidencias; }
    public void agregarIncidencia(Incidencia i) { incidencias.add(i); }
}