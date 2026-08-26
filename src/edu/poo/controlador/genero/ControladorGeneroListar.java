package edu.poo.controlador.genero;

import edu.poo.modelo.Genero;
import edu.poo.persistencia.DAOGenero;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ControladorGeneroListar {

    public static ObservableList<Genero> cargarInfo() {
        DAOGenero miDao = new DAOGenero();
        List<Genero> arreglo = miDao.SelectFrom();

        ObservableList<Genero> infoTabla
                = FXCollections.observableArrayList(arreglo);
        return infoTabla;
    }

    public static List<Genero> arregloGeneros() {
        DAOGenero miDao = new DAOGenero();
        List<Genero> arreglo = miDao.SelectFrom2();
        return arreglo;
    }
}
