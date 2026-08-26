package edu.poo.vista.cancion;

import edu.poo.controlador.genero.ControladorGeneroListar;
import edu.poo.controlador.cancion.ControladorCancionGrabar;
import edu.poo.controlador.cancion.ControladorCancionImagen1;
import edu.poo.controlador.cancion.ControladorCancionImagen2;
import edu.poo.modelo.Genero;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.dominio.Ruta;
import edu.poo.recurso.utilidad.Fondo;
import edu.poo.recurso.utilidad.Formulario;
import edu.poo.recurso.utilidad.Marco;
import edu.poo.recurso.utilidad.Mensaje;
import java.io.File;
import java.util.List;
import javafx.event.ActionEvent;
import javafx.geometry.Pos;
import javafx.scene.SubScene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.Background;
import javafx.scene.layout.ColumnConstraints;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.stage.FileChooser;
import javafx.util.StringConverter;

public class VistaCancionCrear extends SubScene {

    private final GridPane miGrilla;
    private final StackPane miFormulario;

    private TextField cajaNombre;
    private TextField cajaCantante;
    private ComboBox<Genero> comboGenero;
    private String rutaImagenSeleccionada;
    private TextField cajaImagenCantante; // Declarar aquí
    private TextField cajaImagenAlbum;

    private final double anchoMarco;
    private final double altoMarco;

    public VistaCancionCrear(double anchoFormulario, double altoFormulario) {
        super(new StackPane(), anchoFormulario, altoFormulario);

        Background fondo = Fondo.asignarAleatorio(Configuracion.FONDOS);

        miFormulario = (StackPane) getRoot();
        miFormulario.setBackground(fondo);
        miFormulario.setAlignment(Pos.TOP_CENTER);

        anchoMarco = anchoFormulario - (anchoFormulario * 0.3);
        altoMarco = altoFormulario - (altoFormulario * 0.2);
        miGrilla = new GridPane();

        crearMarco();
        crearFormulario();
    }

    public StackPane getMiFormualario() {
        return miFormulario;
    }

    private void crearMarco() {
        Rectangle marco = Marco.crear(anchoMarco, altoMarco,
                Configuracion.DEGRADE_ARREGLO, Configuracion.DEGRADE_BORDE);
        StackPane.setAlignment(marco, Pos.CENTER);

        miFormulario.getChildren().add(marco);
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

        // Título en la fila 0, abarcando 2 columnas
        Text titulo = new Text("Formulario canciones");
        titulo.setFill(Color.web("#E6E6E6"));
        titulo.setFont(Font.font("Verdana", FontWeight.BOLD, 25));
        miGrilla.add(titulo, 0, 0, 2, 1); // empieza en columna 0, fila 0, ocupa 2 columnas

        // Fila 1: Nombre de la cancion
        Label lblNombreCancion = new Label("Nombre de la cancion:");
        lblNombreCancion.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblNombreCancion, 0, 1);
        cajaNombre = new TextField();
        Formulario.maximoCaracteres(cajaNombre, 50);
        cajaNombre.setMaxWidth(columna2);
        miGrilla.add(cajaNombre, 1, 1);

        // Fila 2: Genero musical
        Label lblGeneroMus = new Label("Genero musical:");
        lblGeneroMus.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblGeneroMus, 0, 2);
        comboGenero = new ComboBox<>();
        comboGenero.setMaxWidth(columna2);
        miGrilla.add(comboGenero, 1, 2);

        cargarCombo();
        comboGenero.setMaxWidth(columna2);
        miGrilla.add(comboGenero, 1, 2);

        // Fila 3: Nombre del cantante
        Label lblCantante = new Label("Nombre del cantante:");
        lblCantante.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblCantante, 0, 3);
        cajaCantante = new TextField();
        miGrilla.add(cajaCantante, 1, 3);

        // Fila 4: Imagen del cantante;
        Label lblImagen = new Label("Imagen del cantante:");
        lblImagen.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblImagen, 0, 4);

        cajaImagenCantante = new TextField();
        cajaImagenCantante.setDisable(true);
        cajaImagenCantante.setMaxWidth(columna2);

        Button btnSeleccionarCantante = new Button("+");
        FileChooser objSeleccionar = crearSelectorImagen();
        btnSeleccionarCantante.setOnAction((t) -> {
            rutaImagenSeleccionada = ControladorCancionImagen1.seleccionar(null, cajaImagenCantante, objSeleccionar);
        });

        HBox panelImagenCantante = new HBox(2);
        panelImagenCantante.setAlignment(Pos.BOTTOM_RIGHT);
        HBox.setHgrow(cajaImagenCantante, Priority.ALWAYS);
        panelImagenCantante.getChildren().addAll(cajaImagenCantante, btnSeleccionarCantante);

        miGrilla.add(panelImagenCantante, 1, 4);

        // Fila 5: Imagen para el album;
        Label lblImagen2 = new Label("Imagen para el album:");
        lblImagen2.setFont(Font.font("Verdana", FontWeight.BOLD, lblTamanio));
        miGrilla.add(lblImagen2, 0, 5);

        cajaImagenAlbum = new TextField();
        cajaImagenAlbum.setDisable(true);
        cajaImagenAlbum.setMaxWidth(columna2);

        Button btnSeleccionarAlbum = new Button("+");
        btnSeleccionarAlbum.setOnAction((ActionEvent t) -> {
            rutaImagenSeleccionada = ControladorCancionImagen2.seleccionar(null, cajaImagenAlbum, objSeleccionar);
        });

        HBox panelImagenAlbum = new HBox(2);
        panelImagenAlbum.setAlignment(Pos.BOTTOM_RIGHT);
        HBox.setHgrow(cajaImagenAlbum, Priority.ALWAYS);
        panelImagenAlbum.getChildren().addAll(cajaImagenAlbum, btnSeleccionarAlbum); // Usar el botón correcto

        miGrilla.add(panelImagenAlbum, 1, 5);

        //**************************************************************************************************************
        Button btnGrabar = new Button("Crear cancion");
        btnGrabar.setMaxWidth(columna2);
        btnGrabar.setTextFill(Color.web("#6C3483"));
        btnGrabar.setFont(Font.font("Vertana", FontWeight.BOLD, 14));
        btnGrabar.setOnAction((e) -> {
            if (formularioDiligenciado()) {
                String nombreCancion = cajaNombre.getText();
                Genero generoMusica = comboGenero.getSelectionModel().getSelectedItem();
                String nombreCantante = cajaCantante.getText();
                String ImagenCantante = cajaImagenCantante.getText();
                String ImagenAlbum = cajaImagenAlbum.getText();

                if (ControladorCancionGrabar.grabar(nombreCancion, generoMusica, nombreCantante, ImagenCantante, rutaImagenSeleccionada, ImagenAlbum, rutaImagenSeleccionada)) {
                    cajaNombre.setText("");
                    comboGenero.getSelectionModel().select(0);
                    cajaCantante.setText("");
                    cajaImagenCantante.setText("");
                    cajaImagenAlbum.setText("");
                    cajaNombre.requestFocus();
                    cajaImagenCantante.setText("");

                    Mensaje.modal(Alert.AlertType.INFORMATION, null, "ÉXITO", "Listo, grabado");
                } else {
                    Mensaje.modal(Alert.AlertType.ERROR, null, "ERROR", "Ha habido un error... ");
                }
            }
        });

        miGrilla.add(btnGrabar, 1, 6);
        miFormulario.getChildren().add(miGrilla);
    }

    private void cargarCombo() {
        comboGenero = new ComboBox<>();
        Genero primeraOpcion = new Genero(0, "", true, "", "");
        primeraOpcion.setNombreGenero("Seleccione un género");
        comboGenero.getItems().add(primeraOpcion);
        List<Genero> arreglo = ControladorGeneroListar.arregloGeneros();

        for (Genero obj : arreglo) {
            comboGenero.getItems().add(obj);

        }

        comboGenero.getSelectionModel().select(0);

        comboGenero.setConverter(new StringConverter<Genero>() {
            @Override
            public String toString(Genero obj) {
                return obj.getNombreGenero();
            }

            @Override
            public Genero fromString(String elString) {
                throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
            }
        });

    }

    private boolean formularioDiligenciado() {
        boolean correcto = true; // Inicializar a true, cambiar a false si falla alguna validación

        String nombre = cajaNombre.getText().trim();
        int indiceSeleccionado = comboGenero.getSelectionModel().getSelectedIndex();
        String cantante = cajaCantante.getText().trim();
        String imagenCantante = (cajaImagenCantante != null) ? cajaImagenCantante.getText().trim() : "";
        String imagenAlbum = (cajaImagenAlbum != null) ? cajaImagenAlbum.getText().trim() : "";

        if (nombre.isBlank()) {
            cajaNombre.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "El nombre  es obligatorio.");
            correcto = false;
        } else if (indiceSeleccionado == 0) {
            comboGenero.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "Debe seleccionar un estado.");
            correcto = false;
        } else if (cantante.isBlank()) {
            cajaCantante.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "El nombre del cantante es obligatorio.");
            correcto = false;
        } else if (imagenCantante.isBlank()) {
            cajaImagenCantante.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "La imagen del cantante es obligatoria.");
            correcto = false;
        } else if (imagenAlbum.isBlank()) {
            cajaImagenAlbum.requestFocus();
            Mensaje.modal(Alert.AlertType.WARNING, null, "Advertencia", "La imagen del álbum es obligatoria.");
            correcto = false;
        }
        return correcto;
    }
}
