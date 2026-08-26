package edu.poo.vista;

import edu.poo.recurso.dominio.Ruta;
import edu.poo.recurso.dominio.Configuracion;

import javafx.scene.Scene;
import javafx.stage.Stage;
import javafx.geometry.Pos;
import javafx.stage.Modality;
import javafx.scene.text.Font;
import javafx.geometry.Insets;
import javafx.stage.StageStyle;
import javafx.scene.image.Image;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.text.FontWeight;
import javafx.scene.image.ImageView;

public class VistaAcerca {

    public final static String  LBL_TEXTO = "#2E2E2E";
    public final static String  ACERCA_FOTO = "FotoMia.jpg";
    public final static String  ACERCA_CODIGO = "CODIGO ESTUDIANTIL: 2024214022";
    public final static String  ACERCA_TEXTO = "Mariana José Correa Ulloa ";
    
    public static void mostrar(double anchoPanel, double altoPanel){
        Stage nuevoEscenario = new Stage();
        String ruta = Ruta.RUTA_IMAGENES + ACERCA_FOTO;
        
        VBox miPanel = new VBox(6);
        miPanel.setAlignment(Pos.CENTER);
        miPanel.setPadding(new Insets(10, 0, 0, 0));
        miPanel.setStyle(Configuracion.CABECERA_COLOR_FONDO);
        
        Image miImagen = new Image(ruta);
        ImageView foto = new ImageView(miImagen);
        foto.setFitWidth(200);
        foto.setPreserveRatio(true);
        
        Font fuente = Font.font("Verdana", FontWeight.BOLD, 13);
        Label lblCorreo = new Label(ACERCA_TEXTO);
        lblCorreo.setTextFill(Color.web(LBL_TEXTO));
        lblCorreo.setFont(fuente);
        
        Label lblTexto = new Label(ACERCA_CODIGO);
        lblTexto.setTextFill(Color.web(LBL_TEXTO));
        lblTexto.setFont(fuente);
        lblTexto.setTextFill(Color.web("#3a0142"));
        
        Button btnCerrar = new Button("Aceptar");
        btnCerrar.setPrefWidth(160);
        btnCerrar.setTextFill(Color.web("#6C3483"));
        btnCerrar.setOnAction(event -> nuevoEscenario.close());
        
        miPanel.getChildren().addAll(foto, lblCorreo, lblTexto, btnCerrar);
        
        Scene nuevaEscena = new Scene(miPanel, anchoPanel, altoPanel);
        nuevoEscenario.setScene(nuevaEscena);
        nuevoEscenario.initStyle(StageStyle.UTILITY);
        nuevoEscenario.initModality(Modality.APPLICATION_MODAL);
        nuevoEscenario.setTitle("Acerca de ...");
        nuevoEscenario.show();

    }
}
