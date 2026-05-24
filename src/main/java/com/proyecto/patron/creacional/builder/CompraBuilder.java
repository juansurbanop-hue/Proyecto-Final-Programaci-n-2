package com.proyecto.patron.creacional.builder;

import com.proyecto.model.compra.Compra;
import com.proyecto.model.entrada.Entrada;
import com.proyecto.model.evento.Evento;
import com.proyecto.model.usuario.Usuario;
import com.proyecto.patron.comportamental.state.compra.CompraCreadaState;
import com.proyecto.patron.comportamental.state.compra.IEstadoCompra;
import java.util.ArrayList;


public class CompraBuilder implements ICompraBuilder {

    private Compra compra;

    public CompraBuilder() {
        reset();
    }

    @Override
    public void reset() {
        compra = new Compra();
        compra.setEstado(new CompraCreadaState());
        compra.setEntradas(new ArrayList<>());
        compra.setTotal(0);
    }

    @Override
    public void setIdCompra(String idCompra) {
        compra.setIdCompra(idCompra);
    }

    @Override
    public void setUsuario(Usuario usuario) {
        compra.setUsuario(usuario);
    }

    @Override
    public void setEvento(Evento evento) {
        compra.setEvento(evento);
    }

    @Override
    public void setEstado(IEstadoCompra estado) {
        compra.setEstado(estado);
    }

    @Override
    public void agregarEntrada(Entrada entrada) {
        if (entrada != null) {
            compra.addEntrada(entrada);
        }
    }

    @Override
    public void agregarServicio(String servicio, double costo) {
        compra.setTotal(compra.getTotal() + costo);
    }

    @Override
    public Compra build() {
        Compra compraFinal = compra;
        reset();
        return compraFinal;
    }
}