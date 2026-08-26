package edu.poo.persistencia;

import edu.poo.controlador.cancion.ControladorCancionImagen1;
import edu.poo.controlador.cancion.ControladorCancionImagen2;
import edu.poo.interfaz.OperacionBD;
import edu.poo.modelo.Genero;
import edu.poo.modelo.Cancion;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.dominio.Ruta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import unimag.poo.persistencia.NioFile;

/**
 *
 * @author MATEO
 */
public class DAOCancion implements OperacionBD<Cancion> {

    private NioFile miArchivo;
    private String nombrePersistencia;

    public DAOCancion() {
        nombrePersistencia = Ruta.RUTA_PERSISTENCIA + "\\"
                + Configuracion.PERSISTENCIA_NOMBRE2;

        try {
            miArchivo = new NioFile(nombrePersistencia);
        } catch (IOException ex) {
            Logger.getLogger(DAOGenero.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @Override
    public List<Cancion> SelectFrom() {
 DAOGenero miDaoGeneros = new DAOGenero();
        List<Genero> arregloGeneros = miDaoGeneros.SelectFrom();

        String nombreCancion, nombreCantante,nombreGenero, cadena, npub1, nocu1, npub2, nocu2;
        int codigoCancion, cuente, i, limite, desde, codGenero;

        List<String> arregloDatos;
        List<Cancion> arregloCancion = new ArrayList<>();

        arregloDatos = miArchivo.obtenerDatos();
        limite = arregloDatos.size();

        for (i = 0; i < limite; i++) {
            cadena = arregloDatos.get(i);

            desde = 0;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            codigoCancion = Integer.parseInt(cadena.substring(desde, cuente).trim());

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            nombreCancion= cadena.substring(desde, cuente).trim();
            
            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            codGenero = Integer.parseInt(cadena.substring(desde, cuente).trim());

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            nombreGenero = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            nombreCantante = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            npub1 = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            nocu1 = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            npub2 = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.length() - 1;
            nocu2 = cadena.substring(desde, cuente).trim();

            Cancion objCancion = new Cancion();
            for (Genero objGenero : arregloGeneros) {
                if(codGenero == objGenero.getCodGenero()){
                    objCancion = new Cancion(codigoCancion, nombreCancion, objGenero, nombreCantante, nombreCantante, nombreCantante, nombreGenero, nombreGenero);
                }
            }

            arregloCancion.add(objCancion);
        }
        return arregloCancion;
    }

    @Override
    public boolean insertInto(Cancion obj, String ruta1, String ruta2) {
        boolean correcto = false;
        String nocu1 = ControladorCancionImagen1.almacenarImagen(ruta1);
        String nocu2 = ControladorCancionImagen2.almacenarImagen(ruta1);

        String cadena = obj.getCodCancion()+ Configuracion.SEPARADOR_COLUMNAS
                + obj.getNombreCancion()+ Configuracion.SEPARADOR_COLUMNAS
                + obj.getGeneroCancion() + Configuracion.SEPARADOR_COLUMNAS
                + obj.getGeneroCancion().getCodGenero()+ Configuracion.SEPARADOR_COLUMNAS
                + obj.getNombreCantante() + Configuracion.SEPARADOR_COLUMNAS
                + obj.getNombreImagenCantante()+ Configuracion.SEPARADOR_COLUMNAS
                + nocu1
                + obj.getNombreImagenAlbum()+ Configuracion.SEPARADOR_COLUMNAS
                + nocu2;
                

        if (miArchivo.agregarRegistro(cadena)) {
            correcto = true;
        }

        return correcto;    }

    @Override
    public int getSerial() {
 int id = 0;
        try {

            id = miArchivo.ultimoCodigo() + 1;
        } catch (IOException ex) {
            Logger.getLogger(DAOGenero.class.getName()).log(Level.SEVERE, null, ex);
        }
        return id;
    }

    @Override
    public int numRows() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean deleteFrom(int indice) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public boolean updateSet(int indice, Cancion obj, String ruta) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Cancion getOne(int indice) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

}
