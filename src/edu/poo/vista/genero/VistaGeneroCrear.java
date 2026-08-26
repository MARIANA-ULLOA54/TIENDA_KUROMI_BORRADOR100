package edu.poo.vista.genero;

import edu.poo.controlador.cancion.ControladorCancionImagen1;
import edu.poo.controlador.genero.ControladorGeneroGrabar;
import edu.poo.recurso.utilidad.Fondo;
import edu.poo.recurso.utilidad.Marco;
import edu.poo.recurso.utilidad.Mensaje;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.dominio.Ruta;
import edu.poo.recurso.utilidad.Formulario;
import java.io.File;

import javafx.geometry.Pos;
import javafx.scene.SubScene;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.paint.Color;
import javafx.scene.control.Label;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.ComboBox;
import javafx.scene.layout.StackPane;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.text.FontWeight;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.stage.FileChooser;

public class VistaGeneroCrear extends SubScene {

    private final GridPane miGrilla;
    private final StackPane miFormualario;
    private String rutaImagenSeleccionada;

    private TextField cajaImagen;
    private TextField cajaNombre;
    private ComboBox<String> comboEstado;

    private final double anchoMarco;
    private final double altoMarco;

    public VistaGeneroCrear(double anchoFormulario, double altoFormulario) {
        super(new StackPane(), anchoFormulario, altoFormulario);

        Background fondo = Fondo.asignarAleatorio(Configuracion.FONDOS);

        miFormualario = (StackPane) getRoot();
        miFormualario.setBackground(fondo);
        miFormualario.setAlignment(Pos.TOP_CENTER);

        anchoMarco = anchoFormulario - (anchoFormulario * 0.3);
        altoMarco = altoFormulario - (altoFormulario * 0.2);
        miGrilla = new GridPane();

        crearMarco();
        crearFormulario();
    }

    public StackPane getMiFormualario() {
        return miFormualario;
    }

    private void crearMarco() {
        Rectangle marco = Marco.crear(anchoMarco, altoMarco,
                Configuracion.DEGRADE_ARREGLO, Configuracion.DEGRADE_BORDE);
        StackPane.setAlignment(marco, Pos.CENTER);
        miFormualario.getChildren().add(marco);
    }

    private FileChooser crearSelectorImagen() {
        File rutaInicial = new File(Ruta.RUTA_USUARIO);
        if (!rutaInicial.exists()) {
            rutaInicial = new File(Ruta.RUTA_PROYECTO);
        }
        FileChooser objSeleccionar = new FileChooser();
        objSeleccionar.setTitle("Agarrala");
        objSeleccionar.setInitialDirectory(rutaInicial);

        objSeleccionar.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("Imagenes", "*png"),
                new FileChooser.ExtensionFilter("Fotos", "jpg")
        );

        return objSeleccionar;
    }

    private void crearFormulario() {
        int lblTamanio = 10;
        miGrilla.setAlignment(Pos.CENTER);
        miGrilla.setHgap(10);
        miGrilla.setVgap(10);

        int anchoGrilla = (int) (anchoMarco - (anchoMarco * 0.2));
        double columna1 = anchoGrilla * 0.40;
        double columna2 = anchoGrilla * 0.60;

        miGrilla.getColumnConstraints().add(new ColumnConstraints(columna1));
        miGrilla.getColumnConstraints().add(new ColumnConstraints(columna2));

        // Titulo de la grilla
        Text titulo = new Text("Formulario generos musicales");
        titulo.setFill(Color.web("#E6E6E6"));
        titulo.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        // Recordar -> miGrilla.add(objeto, columna, fila, colSpan, rowSpan):
        miGrilla.add(titulo, 0, 0, 2, 1);

        Label lblNombreCatego = new Label("Nombre del genero musical: ");
        lblNombreCatego.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblNombreCatego, 0, 2);
        cajaNombre = new TextField();
        Formulario.maximoCaracteres(cajaNombre, 20);
        cajaNombre.setMaxWidth(columna2);
        miGrilla.add(cajaNombre, 1, 2);

        Label lblComboEstadoCargo = new Label("Estado genero: ");
        lblComboEstadoCargo.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblComboEstadoCargo, 0, 3);
        comboEstado = new ComboBox<>();
        comboEstado.setMaxWidth(columna2);
        comboEstado.getItems().addAll("Seleccione el estado", "Activo", "Inactivo");
        comboEstado.setValue("Seleccione el estado");
        comboEstado.getSelectionModel().select(0);
        miGrilla.add(comboEstado, 1, 3);

        Label lblImagen = new Label("Imagen genero musical:");
       
        lblImagen.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblImagen, 0, 4);

        cajaImagen = new TextField();
        cajaImagen.setDisable(true);
        cajaImagen.setMaxWidth(columna2);

        Button btnSeleccionar = new Button("+");
        FileChooser objSeleccionar = crearSelectorImagen();
        btnSeleccionar.setOnAction((t) -> {

            rutaImagenSeleccionada = ControladorCancionImagen1.seleccionar(null, cajaImagen, objSeleccionar);
        });

        HBox.setHgrow(cajaImagen, Priority.ALWAYS);
        HBox panelImagen = new HBox(2);
        panelImagen.setAlignment(Pos.BOTTOM_RIGHT);
        panelImagen.getChildren().addAll(cajaImagen, btnSeleccionar);

        miGrilla.add(panelImagen, 1, 4);

        //Quinta fila de la grilla
        Button btnGrabar = new Button("Crear genero:");
        btnGrabar.setMaxWidth(columna2);
        btnGrabar.setTextFill(Color.web("#6C3483"));
        btnGrabar.setFont(Font.font("Vertana", FontWeight.BOLD, 14));
        btnGrabar.setOnAction((e) -> {
            if (formularioDiligenciado()) {
                String nombre = cajaNombre.getText();
                //boolean estado = Boolean.getBoolean(comboEstado.getValue()); //CORREGIR
                boolean estado = comboEstado.getValue().equalsIgnoreCase("Activo");
                String nomImagen = cajaImagen.getText();

                if (ControladorGeneroGrabar.grabar(nombre, estado, nomImagen, rutaImagenSeleccionada)) {
                    cajaNombre.setText("");
                    comboEstado.setValue("Seleccione el estado");
                    cajaNombre.requestFocus();
                    Mensaje.modal(Alert.AlertType.INFORMATION, null, "EXITO", "Listo, grabado");

                } else {
                    Mensaje.modal(Alert.AlertType.ERROR, null, "ERROR", "Fatal error upps");
                } 
            }

        });

        miGrilla.add(btnGrabar, 1, 5);

        miFormualario.getChildren().add(miGrilla);
    }

    private boolean formularioDiligenciado() {
        boolean correcto = true;
        String nombre = cajaNombre.getText();
        int indiceSeleccionado = comboEstado.getSelectionModel().getSelectedIndex();
        String ImagenGenero= cajaImagen.getText();

        if (nombre.isBlank()) {
            cajaNombre.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "El nombre  es obligatorio.");
            correcto = false;
        } else if (indiceSeleccionado == 0) {
            comboEstado.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "Debe seleccionar un estado.");
            correcto = false;
        } else if (ImagenGenero.isBlank()) {
            cajaImagen.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "La imagen del genero es obligatoria.");
            correcto = false;
        }
        return correcto;
    }
}
