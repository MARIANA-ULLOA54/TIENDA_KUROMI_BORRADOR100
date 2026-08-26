package edu.poo.controlador.genero;

import edu.poo.modelo.Genero;
import edu.poo.persistencia.DAOGenero;

public class ControladorGeneroGrabar {

    public static boolean grabar(String nom, Boolean est, String imag, String ruta1) {
        boolean correcto = false;
        DAOGenero miDAO = new DAOGenero();
        int codiguito = miDAO.getSerial();

        Genero miObj = new Genero(codiguito, nom, est, imag, ruta1);
        if (miDAO.insertInto(miObj, ruta1, "")) {
            correcto = true;
        }
        return correcto;
    }
}
