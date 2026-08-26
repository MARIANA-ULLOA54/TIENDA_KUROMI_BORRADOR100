package edu.poo.vista.genero;

import edu.poo.controlador.genero.ControladorGeneroListar;
import edu.poo.modelo.Cancion;
import edu.poo.modelo.Genero;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.utilidad.Fondo;
import edu.poo.recurso.utilidad.Marco;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.SubScene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.Background;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;

public class VistaGeneroListar extends SubScene {

    private final VBox miColumna;
    private final StackPane miFormulario;

    private final static String centrar = "-fx-alignment: CENTER";
    private final static String izquierda = "-fx-alignment: CENTER-LEFT";

    private final double anchoMarco;
    private final double altoMarco;

    public VistaGeneroListar(double anchoFrm, double altoFrm) {
        super(new StackPane(), anchoFrm, altoFrm);

        Background miFondo = Fondo.asignarAleatorio(Configuracion.FONDOS);
        miFormulario = (StackPane) getRoot();
        miFormulario.setBackground(miFondo);
        miFormulario.setAlignment(Pos.CENTER);

        anchoMarco = anchoFrm - (anchoFrm * 0.3);
        altoMarco = altoFrm - (altoFrm * 0.2);

        miColumna = new VBox();

        construirMarquito();
        construirTablita();
    }

    public StackPane getMiFormulario() {
        return miFormulario;
    }

    private void construirMarquito() {
        Rectangle marco = Marco.crear(anchoMarco, altoMarco,
                Configuracion.DEGRADE_ARREGLO,
                Configuracion.DEGRADE_BORDE);
        miFormulario.getChildren().add(marco);
    }

    private void construirTablita() {
        Text titulo = new Text("Listado de categorías");
        titulo.setFill(Color.web("#E6E6E6"));
        titulo.setFont(Font.font("verdana", FontWeight.BOLD, 25));

        TableView<Genero> miTabla = new TableView<>();

        TableColumn<Genero, Integer> columnaCod = new TableColumn<>("Codigo");
        columnaCod.setCellValueFactory(new PropertyValueFactory<>("codGenero"));
        columnaCod.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.25));
        columnaCod.setStyle(centrar);

        TableColumn<Genero, String> columnaNom = new TableColumn<>("Nombre del genero");
        columnaNom.setCellValueFactory(new PropertyValueFactory<>("nombreGenero"));
        columnaNom.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.40));
        columnaNom.setStyle(izquierda);

        TableColumn<Genero, String> columnaEstado = new TableColumn<>("Estado");
        columnaEstado.setCellValueFactory(new PropertyValueFactory<>("estadoGenero"));
        columnaEstado.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.35));
        columnaEstado.setStyle(izquierda);

        TableColumn<Genero, String> columnaNomImagen = new TableColumn<>("Imagen");
        columnaNomImagen.setCellValueFactory(new PropertyValueFactory<>("nombreImagenGenero"));
        columnaNomImagen.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.3));
        columnaNomImagen.setStyle(izquierda);


        miTabla.getColumns().add(columnaCod);
        miTabla.getColumns().add(columnaNom);
        miTabla.getColumns().add(columnaEstado);
        miTabla.getColumns().add(columnaNomImagen);

        miTabla.setMaxWidth(anchoMarco);
        miTabla.setMaxHeight(altoMarco);

        ObservableList<Genero> datos
                = ControladorGeneroListar.
                        cargarInfo();
        miTabla.setItems(datos);
        miTabla.refresh();

        miColumna.setSpacing(15);
        miColumna.setAlignment(Pos.CENTER);
        miColumna.setPadding(new Insets(20, 0, 0, 0));
        miColumna.getChildren().addAll(titulo, miTabla);

        miFormulario.getChildren().add(miColumna);
    }

}
