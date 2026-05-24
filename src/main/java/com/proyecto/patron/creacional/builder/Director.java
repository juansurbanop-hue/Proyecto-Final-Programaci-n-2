package com.proyecto.patron.creacional.builder;

import java.time.LocalDateTime;
import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.model.ubicacion.Recinto;

public class Director {

    public Compra construirCompraVIP(
            ICompraBuilder builder,
            String idCompra,
            Usuario usuario,
            Evento evento,
            Entrada entrada
    ) {
        builder.reset();
        builder.setIdCompra(idCompra);
        builder.setUsuario(usuario);
        builder.setEvento(evento);
        builder.agregarEntrada(entrada);
        builder.agregarServicio("VIP", 50000);
        builder.agregarServicio("Seguro", 10000);

        return builder.build();
    }

    public Compra construirCompraEstandar(
            ICompraBuilder builder,
            String idCompra,
            Usuario usuario,
            Evento evento,
            Entrada entrada
    ) {
        builder.reset();
        builder.setIdCompra(idCompra);
        builder.setUsuario(usuario);
        builder.setEvento(evento);
        builder.agregarEntrada(entrada);

        return builder.build();
    }

    public Evento construirEventoConcierto(
            IEventoBuilder builder,
            String idEvento,
            String nombre,
            String descripcion,
            Recinto recinto
    ) {
        builder.reset();
        builder.setIdEvento(idEvento);
        builder.setNombre(nombre);
        builder.setDescripcion(descripcion);
        builder.setRecinto(recinto);
        builder.setFecha(LocalDateTime.now().plusDays(15));

        return builder.build();
    }

    public Evento construirEventoConferencia(
            IEventoBuilder builder,
            String idEvento,
            String nombre,
            String descripcion,
            Recinto recinto
    ) {
        builder.reset();
        builder.setIdEvento(idEvento);
        builder.setNombre(nombre);
        builder.setDescripcion(descripcion);
        builder.setRecinto(recinto);
        builder.setFecha(LocalDateTime.now().plusDays(7));

        return builder.build();
    }
}