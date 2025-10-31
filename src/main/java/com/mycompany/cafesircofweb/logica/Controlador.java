package com.mycompany.cafesircofweb.logica;

import com.mycompany.cafesircofweb.persistencia.ControladorPersistencia;
import java.util.List;

public class Controlador {

    ControladorPersistencia control = new ControladorPersistencia();

    public void create(Cafe cafe) {

        control.create(cafe);

    }

    public List<Cafe> traerPedido() {

        return control.traerPedido();

    }

}
