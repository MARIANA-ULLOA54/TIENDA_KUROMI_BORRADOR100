package edu.poo.controlador.cancion;

import edu.poo.vista.cancion.VistaCancionCrear;
import edu.poo.vista.cancion.VistaCancionListar;
import edu.poo.controlador.varios.ControladorEfecto;

import javafx.scene.layout.StackPane;

public class ControladorCancionVentana extends ControladorEfecto {

    public static StackPane crear(double anchoFrm, double altoFrm) {
        VistaCancionCrear ventana1 = new VistaCancionCrear(anchoFrm, altoFrm);
        StackPane contenedor = ventana1.getMiFormualario();
        aplicarEfecto(contenedor, anchoFrm, altoFrm);

        return contenedor;
    }

    public static StackPane listar(double anchoFrm, double altoFrm) {
        VistaCancionListar ventana = new VistaCancionListar(anchoFrm, altoFrm);
        StackPane contenedor = ventana.getMiFormulario();
        aplicarEfecto(contenedor, anchoFrm, altoFrm);

        return contenedor;
    }
}
