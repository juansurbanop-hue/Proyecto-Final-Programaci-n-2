package com.proyecto.patron.estructural.facade;

import com.proyecto.model.ubicacion.Asiento;
import com.proyecto.model.ubicacion.Zona;

public class GestorAsientos {

    private Asiento asiento;
    private Zona zona;

    public GestorAsientos() {}

    public boolean reservarAsiento(Asiento a) {
        if (a == null) return false;
        return a.reservarAsiento();
    }

    public boolean liberarAsiento(Asiento a) {
        if (a == null) return false;
        a.liberarAsiento();
        return true;
    }
}