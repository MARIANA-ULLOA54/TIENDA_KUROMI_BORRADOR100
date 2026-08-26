/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package edu.poo.vista.cancion;

import edu.poo.controlador.cancion.ControladorCancionListar;
import edu.poo.modelo.Cancion;
import edu.poo.recurso.dominio.Configuracion;
import edu.poo.recurso.utilidad.Fondo;
import edu.poo.recurso.utilidad.Marco;
import javafx.beans.property.SimpleStringProperty;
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

public class VistaCancionListar extends SubScene {

    private final VBox miColumna;
    private final StackPane miFormulario;

    private final static String centrar = "-fx-alignment: CENTER";
    private final static String izquierda = "-fx-alignment: CENTER-LEFT";

    private final double anchoMarco;
    private final double altoMarco;

    public VistaCancionListar(double anchoFrm, double altoFrm) {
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
        Text titulo = new Text("Listado de canciones");
        titulo.setFill(Color.web("#E6E6E6"));
        titulo.setFont(Font.font("verdana", FontWeight.BOLD, 25));

        TableView<Cancion> miTabla = new TableView<>();

        TableColumn<Cancion, Integer> columnaCod = new TableColumn<>("Código");
        columnaCod.setCellValueFactory(new PropertyValueFactory<>("codCancion"));
        columnaCod.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.15));
        columnaCod.setStyle(centrar);

        TableColumn<Cancion, String> columnaNombre = new TableColumn<>("Nombre de la cancion");
        columnaNombre.setCellValueFactory(new PropertyValueFactory<>("NombreCancion"));
        columnaNombre.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.2));
        columnaNombre.setStyle(izquierda);

        TableColumn<Cancion, String> columnaGenero = new TableColumn<>("Genero musical");
        columnaGenero.setCellValueFactory(
                (TableColumn.CellDataFeatures<Cancion, String> dato) -> {
                    String cadena = dato.getValue().getGeneroCancion().getNombreGenero()
                    + "(" + dato.getValue().getGeneroCancion().getCodGenero()
                    + ")" + dato.getValue().getGeneroCancion().isEstadoGenero();
                    return new SimpleStringProperty(
                            String.valueOf(cadena));
                }
        );
        columnaGenero.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.3));
        columnaGenero.setStyle(izquierda);

        TableColumn<Cancion, Integer> columnaCantante = new TableColumn<>("Nombre del cantante");
        columnaCantante.setCellValueFactory(new PropertyValueFactory<>("NombreCantante"));
        columnaCantante.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.2));
        columnaCantante.setStyle(izquierda);

        TableColumn<Cancion, String> columnaNomImagen1 = new TableColumn<>("Imagen cantante");
        columnaNomImagen1.setCellValueFactory(new PropertyValueFactory<>("nombreImagenCantante"));
        columnaNomImagen1.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.3));
        columnaNomImagen1.setStyle(izquierda);

        TableColumn<Cancion, String> columnaNomImagen2 = new TableColumn<>("Imagen para el album");
        columnaNomImagen2.setCellValueFactory(new PropertyValueFactory<>("nombreImagenAlbum"));
        columnaNomImagen2.prefWidthProperty().bind(miTabla.widthProperty().multiply(0.3));
        columnaNomImagen2.setStyle(izquierda);


        miTabla.getColumns().add(columnaCod);
        miTabla.getColumns().add(columnaNombre);
        miTabla.getColumns().add(columnaGenero);
        miTabla.getColumns().add(columnaCantante);
        miTabla.getColumns().add(columnaNomImagen1);
        miTabla.getColumns().add(columnaNomImagen2);

        miTabla.setMaxWidth(anchoMarco);
        miTabla.setMaxHeight(altoMarco);

        ObservableList<Cancion> datos = ControladorCancionListar.cargarInfo();
        miTabla.setItems(datos);
        miTabla.refresh();

        miColumna.setSpacing(15);
        miColumna.setAlignment(Pos.CENTER);
        miColumna.setPadding(new Insets(20, 0, 0, 0));
        miColumna.getChildren().addAll(titulo, miTabla);

        miFormulario.getChildren().add(miColumna);
    }
}
