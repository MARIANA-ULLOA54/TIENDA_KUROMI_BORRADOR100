
package edu.poo.recurso.utilidad;

import edu.poo.recurso.dominio.Ruta;
import edu.poo.controlador.varios.ControladorSalida;

import java.io.InputStream;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;


public class Icono {
    
    public static ImageView obtenerIcono(String nombreIcono, int alto){
        String iconoSalirRuta = Ruta.RUTA_IMAGENES + nombreIcono;
        InputStream iconoSalirStream = ControladorSalida.class
                .getResourceAsStream(iconoSalirRuta);
        
        Image icono = new Image(iconoSalirStream);
        ImageView miIcono = new ImageView(icono);
        
        miIcono.setFitHeight(alto);
        miIcono.setPreserveRatio(true);
        miIcono.setSmooth(true);
        return miIcono;
                
    }
}
