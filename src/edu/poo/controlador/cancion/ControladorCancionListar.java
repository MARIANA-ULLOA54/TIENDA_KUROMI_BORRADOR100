/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.poo.controlador.cancion;


import edu.poo.modelo.Cancion;
import edu.poo.persistencia.DAOCancion;
import java.util.List;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class ControladorCancionListar {

    public static ObservableList<Cancion> cargarInfo() {
        DAOCancion miDao = new DAOCancion();
        List<Cancion> arreglo = miDao.SelectFrom();
        
        ObservableList<Cancion> infoTabla
                = FXCollections.observableArrayList(arreglo);
        return infoTabla;
    }
    
}
