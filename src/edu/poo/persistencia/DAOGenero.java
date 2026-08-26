package edu.poo.persistencia;

import edu.poo.controlador.genero.ControladorGeneroImagen;
import edu.poo.interfaz.OperacionBD;
import edu.poo.modelo.Genero;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.dominio.Ruta;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import unimag.poo.persistencia.NioFile;

public class DAOGenero implements OperacionBD<Genero> {

    private NioFile miArchivo;
    private String nombrePersistencia;

    public DAOGenero() {

        nombrePersistencia = Ruta.RUTA_PERSISTENCIA + "\\"
                + Configuracion.PERSISTENCIA_NOMBRE1;

        try {
            miArchivo = new NioFile(nombrePersistencia);
        } catch (IOException ex) {
            Logger.getLogger(DAOGenero.class.getName()).log(Level.SEVERE, null, ex);
        }

    }

    @Override
    public List<Genero> SelectFrom() {
        boolean estadito;
        String nombrecito, cadena, npub, nocu;
        int codiguito, i, cuente, limite, desde;

        List<String> arregloDatos;
        List<Genero> arregloGeneros = new ArrayList<>();

        arregloDatos = miArchivo.obtenerDatos();
        limite = arregloDatos.size();
        for (i = 0; i < limite; i++) {
            cadena = arregloDatos.get(i);

            desde = 0;
            cuente = cadena.indexOf(
                    Configuracion.SEPARADOR_COLUMNAS, desde);
            codiguito = Integer.parseInt(
                    cadena.substring(desde, cuente).trim());

            desde = cuente + 1;
            cuente = cadena.indexOf(
                    Configuracion.SEPARADOR_COLUMNAS, desde);
            nombrecito = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            estadito = Boolean.parseBoolean(cadena.substring(desde, cuente).trim());

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            npub = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.length() - 1;
            nocu = cadena.substring(desde, cuente).trim();

            Genero objGenero = new Genero(codiguito, nombrecito, estadito, npub, nocu);
            arregloGeneros.add(objGenero);
        }
        return arregloGeneros;
    }

    public List<Genero> SelectFrom2() {
        boolean estadito;
        String nombrecito, cadena, npub, nocu;
        int codiguito, i, cuente, limite, desde;

        List<String> arregloDatos;
        List<Genero> arregloGeneros = new ArrayList<>();

        arregloDatos = miArchivo.obtenerDatos();
        limite = arregloDatos.size();
        for (i = 0; i < limite; i++) {
            cadena = arregloDatos.get(i);

            desde = 0;
            cuente = cadena.indexOf(
                    Configuracion.SEPARADOR_COLUMNAS, desde);
            codiguito = Integer.parseInt(
                    cadena.substring(desde, cuente).trim());

            desde = cuente + 1;
            cuente = cadena.indexOf(
                    Configuracion.SEPARADOR_COLUMNAS, desde);
            nombrecito = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            estadito = Boolean.parseBoolean(cadena.substring(desde, cuente).trim());

            desde = cuente + 1;
            cuente = cadena.indexOf(Configuracion.SEPARADOR_COLUMNAS, desde);
            npub = cadena.substring(desde, cuente).trim();

            desde = cuente + 1;
            cuente = cadena.length() - 1;
            nocu = cadena.substring(desde, cuente).trim();

            Genero objGenero = new Genero(codiguito, nombrecito, estadito, npub, nocu);
            if (estadito == true) {
                arregloGeneros.add(objGenero);
            }

        }
        return arregloGeneros;
    }

    @Override
    public boolean insertInto(Genero obj, String ruta1, String ruta2) {
        boolean correcto = false;
        String nocu = ControladorGeneroImagen.almacenarImagen(ruta1);
        String cadena = obj.getCodGenero()
                + Configuracion.SEPARADOR_COLUMNAS
                + obj.getNombreGenero()
                + Configuracion.SEPARADOR_COLUMNAS
                + obj.isEstadoGenero()
                + Configuracion.SEPARADOR_COLUMNAS
                + obj.getNombreImagenGenero()
                + Configuracion.SEPARADOR_COLUMNAS
                + obj.getNombreImagenGenero()
                + Configuracion.SEPARADOR_COLUMNAS
                + nocu;
        if (miArchivo.agregarRegistro(cadena)) {
            correcto = true;
        }
        return correcto;
    }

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
    public boolean updateSet(int indice, Genero obj, String ruta) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    @Override
    public Genero getOne(int indice) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
}
