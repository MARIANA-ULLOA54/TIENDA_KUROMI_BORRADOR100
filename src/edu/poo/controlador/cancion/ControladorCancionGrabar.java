package edu.poo.controlador.cancion;

import edu.poo.modelo.Genero;
import edu.poo.modelo.Cancion;
import edu.poo.persistencia.DAOCancion;

public class ControladorCancionGrabar {

    public static boolean grabar(String nombreCancion, Genero generoMusica,
            String nombreCantante, String imag1, String ruta1, String imag2, String ruta2) {
        boolean correcto = false;
        DAOCancion miDAO = new DAOCancion();
        int codiguito = miDAO.getSerial();

        Cancion miObj = new Cancion(codiguito, nombreCancion, generoMusica, nombreCantante, imag1, ruta1, imag2, ruta2);
        if (miDAO.insertInto(miObj, ruta1, ruta2)) {
            correcto = true;
        }
        return correcto;
    }
}
