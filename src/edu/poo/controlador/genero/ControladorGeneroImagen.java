
package edu.poo.controlador.genero;

import edu.poo.controlador.cancion.ControladorCancionImagen1;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.dominio.Ruta;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

public class ControladorGeneroImagen {
    public static boolean esImagen(Path archivo) {
        boolean correcto = false;
        try {

            String tipo = Files.probeContentType(archivo);
            if (tipo.equals("image/png") || tipo.equals("image/jpeg")) {
                correcto = true;
            }

        } catch (IOException ex) {
            Logger.getLogger(ControladorCancionImagen1.class.getName()).log(Level.SEVERE, null, ex);
        }
        return correcto;
    }

    public static String generaUUID() {

        UUID identificador = UUID.randomUUID();
        String texto = identificador.toString();
        return texto;

    }

    public static String seleccionar(Stage miEscenario, TextField caja, FileChooser objSeleccionar) {

        String rutaCompleta = "";
        File archivoSeleccionado = objSeleccionar.showOpenDialog(miEscenario);
        if (archivoSeleccionado != null) {
            rutaCompleta = archivoSeleccionado.getAbsolutePath();

            Path archivoOrigen = Paths.get(rutaCompleta);

            if (esImagen(archivoOrigen)) {
                caja.setText(archivoOrigen.getFileName().toString());
            } else {
                rutaCompleta = "";
                caja.setText("Ey, solo imagenes");
            }
        }

        return rutaCompleta;
    }

    public static String almacenarImagen(String ruta) {
        String nocu = "";
        String texto;

        try {
            Path archivoOrigen = Paths.get(ruta);
            nocu = generaUUID() + "_" + archivoOrigen.getFileName();
            texto = Ruta.RUTA_FOTOS + Configuracion.SEPARADOR_CARPETA + nocu;
            Path verificar = Paths.get(Ruta.RUTA_FOTOS);
            if (!Files.isDirectory(verificar)) {
                Files.createDirectories(verificar);
            }
            Path archivoFinal = Paths.get(texto);
            Files.copy(archivoOrigen, archivoFinal);

            }catch (IOException ex) {
                Logger.getLogger(ControladorCancionImagen1.class.getName()).log(Level.SEVERE, null, ex);
            }
       
        return nocu;
    }
}
