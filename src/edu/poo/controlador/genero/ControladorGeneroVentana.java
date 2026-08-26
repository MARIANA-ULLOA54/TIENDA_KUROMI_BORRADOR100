package edu.poo.controlador.genero;

import edu.poo.controlador.varios.ControladorEfecto;
import edu.poo.vista.genero.VistaGeneroCrear;
import edu.poo.vista.genero.VistaGeneroListar;

import javafx.scene.layout.StackPane;

public class ControladorGeneroVentana extends ControladorEfecto {

    public static StackPane crear(double anchoFrm, double altoFrm) {
        VistaGeneroCrear ventana1 = new VistaGeneroCrear(anchoFrm, altoFrm);
        StackPane contenedor = ventana1.getMiFormualario();
        aplicarEfecto(contenedor, anchoFrm, altoFrm);

        return contenedor;
    }

    public static StackPane listar(double anchoFrm, double altoFrm) {
        VistaGeneroListar ventana = new VistaGeneroListar(anchoFrm, altoFrm);
        StackPane contenedor = ventana.getMiFormulario();
        aplicarEfecto(contenedor, anchoFrm, altoFrm);

        return contenedor;
    }
}
