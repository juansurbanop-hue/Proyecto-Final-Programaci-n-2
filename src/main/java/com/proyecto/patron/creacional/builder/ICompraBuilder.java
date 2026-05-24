package com.proyecto.patron.creacional.builder;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.comportamental.state.compra.IEstadoCompra;

public interface ICompraBuilder {

    void reset();

    void setIdCompra(String idCompra);

    void setUsuario(Usuario usuario);

    void setEvento(Evento evento);

    void setEstado(IEstadoCompra estado);

    void agregarEntrada(Entrada entrada);

    void agregarServicio(String servicio, double costo);

    Compra build();
}