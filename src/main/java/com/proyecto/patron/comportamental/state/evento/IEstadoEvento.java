package com.proyecto.patron.comportamental.state.evento;

import com.proyecto.model.evento.Evento;

public interface IEstadoEvento {


    void publicar(Evento evento);


    void pausar(Evento evento);


    void cancelar(Evento evento, String razon);


    void finalizar(Evento evento);


    void borrar(Evento evento);

    String getDescripcion();
}