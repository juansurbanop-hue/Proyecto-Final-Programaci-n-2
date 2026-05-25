package com.proyecto.patron.comportamental.observer;

public interface IObservadorEvento {

    void notificarEventoPublicado(String idEvento, String nombreEvento);

    void notificarEventoPausado(String idEvento, String nombreEvento);

    void notificarEventoCancelado(String idEvento, String nombreEvento, String razon);

    void notificarEventoFinalizado(String idEvento, String nombreEvento);
}
