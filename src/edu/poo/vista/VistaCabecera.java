package edu.poo.vista;

import javafx.stage.Stage;
import edu.poo.recurso.dominio.Contenedor;
import edu.poo.recurso.dominio.Ruta;
import edu.poo.recurso.utilidad.Icono;
import javafx.event.ActionEvent;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Cursor;
import javafx.scene.SubScene;
import javafx.scene.control.Button;
import javafx.scene.control.MenuButton;
import javafx.scene.control.MenuItem;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Pane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.Region;

import edu.poo.recurso.dominio.Configuracion;
import edu.poo.controlador.varios.ControladorSalida;
import edu.poo.controlador.genero.ControladorGeneroVentana;
import edu.poo.controlador.cancion.ControladorCancionVentana;

public class VistaCabecera extends SubScene {

    private final int menuAncho = 160;
    private final int menuAlto = 35;
    private final int espacioX = 15;

    private Pane miPanelCuerpo;
    private final Stage miEscenario;
    private final HBox miPanelCabecera;
    private final BorderPane miPanelPrincipal;

    public VistaCabecera(Stage esce,BorderPane prin,Pane pane, double anchoPanel,double altoCabecera) {
        //Inicio constructor
        super(new HBox(), anchoPanel, altoCabecera);
        miPanelCabecera = (HBox) this.getRoot();
        miPanelCabecera.setAlignment(Pos.CENTER_LEFT);

        miPanelPrincipal = prin;
        miPanelCuerpo = pane;
        miEscenario = esce;

        miPanelCabecera.setSpacing(espacioX);
        miPanelCabecera.setPadding(new Insets(0, 30, 0, 30));
        miPanelCabecera.setPrefHeight(Contenedor.ALTO_CABECERA.getValor());
        miPanelCabecera.setStyle(Configuracion.CABECERA_COLOR_FONDO);

        crearOpciones();

    }

    public HBox getMiPanelCabecera() {
        return miPanelCabecera;
    }

    private void crearOpciones() {
        menuGeneros();
        menuCanciones();
        btnSalir();

        btnAcerca(400, 350);
    }

    private void agregarMenu(MenuButton menu) {
        menu.setCursor(Cursor.HAND);
        menu.setPrefWidth(menuAncho);

        miPanelCabecera.getChildren().add(menu);
    }

    private void menuGeneros() {
        MenuItem opcion1 = new MenuItem("Crear generos musicales");
        MenuItem opcion2 = new MenuItem("Lista generos musicales");
        MenuItem opcion3 = new MenuItem("Administar generos musicales");

        opcion1.setOnAction((ActionEvent event) -> {
            miPanelCuerpo = ControladorGeneroVentana.crear(Configuracion.ANCHO_APP, Contenedor.ALTO_CUERPO.getValor());
            miPanelPrincipal.setCenter(null);
            miPanelPrincipal.setCenter(miPanelCuerpo);
        });

        opcion2.setOnAction((ActionEvent event) -> {
            miPanelCuerpo = ControladorGeneroVentana.listar(Configuracion.ANCHO_APP, Contenedor.ALTO_CUERPO.getValor());
            miPanelPrincipal.setCenter(null);
            miPanelPrincipal.setCenter(miPanelCuerpo);
        });

        MenuButton menuButton = new MenuButton("Generos musicales");
        menuButton.setPrefWidth(menuAncho);
        menuButton.setPrefWidth(menuAlto);
        menuButton.setGraphic(Icono.obtenerIcono("iconoCategorias.png", 25));
        menuButton.getItems().addAll(opcion1, opcion2, opcion3);

        agregarMenu(menuButton);
    }

    private void menuCanciones() {
        MenuItem opcion1 = new MenuItem("Crear canciones");
        MenuItem opcion2 = new MenuItem("Lista canciones");
        MenuItem opcion3 = new MenuItem("Administrar canciones");

        opcion1.setOnAction((ActionEvent event) -> {
            miPanelCuerpo = ControladorCancionVentana.crear(
                    Configuracion.ANCHO_APP,
                    Contenedor.ALTO_CUERPO.getValor()
            );
            miPanelPrincipal.setCenter(null);
            miPanelPrincipal.setCenter(miPanelCuerpo);
        });

        // Acción para "Listar productos"
        opcion2.setOnAction((ActionEvent event) -> {
            miPanelCuerpo = ControladorCancionVentana.listar(
                    Configuracion.ANCHO_APP,
                    Contenedor.ALTO_CUERPO.getValor()
            );
            miPanelPrincipal.setCenter(null);
            miPanelPrincipal.setCenter(miPanelCuerpo);
        });

        MenuButton menuButton = new MenuButton("Canciones");
        menuButton.setPrefWidth(menuAncho);
        menuButton.setPrefWidth(menuAlto);
        menuButton.setGraphic(Icono.obtenerIcono("iconoCategorias.png", 25));
        menuButton.getItems().addAll(opcion1, opcion2, opcion3);

        agregarMenu(menuButton);
    }


    private void btnSalir() {
        Button btnSalir = new Button("Salir");
        btnSalir.setCursor(Cursor.HAND);
        btnSalir.setPrefWidth(menuAncho);
        btnSalir.setPrefHeight(menuAlto);

        btnSalir.setOnAction((ActionEvent event) -> {
            event.consume();
            ControladorSalida.verificar(miEscenario);
        });

        miPanelCabecera.getChildren().add(btnSalir);
    }

    private void btnAcerca(double anchoFlotante, double altoFlotante) {
        Button botonAyuda = new Button("?");
        botonAyuda.setOnAction((ActionEvent event) -> {
            VistaAcerca.mostrar(anchoFlotante, altoFlotante);
        });

        botonAyuda.setPrefWidth(30);
        botonAyuda.setId("btn-ayuda");
        botonAyuda.setCursor(Cursor.HAND);
        botonAyuda.getStylesheets().
                add(getClass().getResource(Ruta.RUTA_ESTILO_BTN_ACERCA).toExternalForm());

        Region espacio = new Region();
        HBox.setHgrow(espacio, Priority.ALWAYS);

        miPanelCabecera.getChildren().add(espacio);
        miPanelCabecera.getChildren().add(botonAyuda);
    }

}
