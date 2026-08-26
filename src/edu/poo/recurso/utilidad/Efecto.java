package edu.poo.recurso.utilidad;

import javafx.util.Duration;
import javafx.scene.layout.Pane;
import javafx.animation.FadeTransition;
import javafx.animation.ScaleTransition;
import javafx.animation.RotateTransition;
import javafx.animation.TranslateTransition;

public class Efecto {

    public static void transicionX(Pane contenedor, double segundos) {
        TranslateTransition cambio = new TranslateTransition();
        cambio.setDuration(Duration.seconds(segundos));
        cambio.setNode(contenedor);
        cambio.setToX(0);
        cambio.play();
    }

    public static void transicionY(Pane contenedor, double segundos) {
        TranslateTransition cambio = new TranslateTransition();
        cambio.setDuration(Duration.seconds(segundos));
        cambio.setNode(contenedor);
        cambio.setToY(0);
        cambio.play();
    }

    public static void crecer(Pane contenedor, double segundos) {
        ScaleTransition cambio = new ScaleTransition();
        cambio.setDuration(Duration.seconds(segundos));
        cambio.setNode(contenedor);
        cambio.setFromX(0.1);
        cambio.setFromY(0.1);
        cambio.setToX(1);
        cambio.setToY(1);
        cambio.play();
    }

    public static void rotar(Pane contenedor, double segundos) {
        RotateTransition cambio = new RotateTransition();
        cambio.setDuration(Duration.seconds(segundos));
        cambio.setNode(contenedor);
        cambio.setFromAngle(0);
        cambio.setToAngle(360);
        cambio.setCycleCount(1);
        cambio.play();
    }

    public static void desvanecer(Pane contenedor, double segundos) {
        FadeTransition cambio = new FadeTransition();
        cambio.setDuration(Duration.seconds(segundos));
        cambio.setNode(contenedor);
        cambio.setFromValue(0);
        cambio.setToValue(1);
        cambio.play();
    }

    public static void rebote(Pane contenedor, double segundos) {
        TranslateTransition cambio = new TranslateTransition();
        cambio.setDuration(Duration.seconds(segundos));
        cambio.setNode(contenedor);
        cambio.setByY(-150);
        cambio.setCycleCount(4);
        cambio.setAutoReverse(true);
        cambio.play();
    }

    public static void PULMONES_SANOS(Pane contenedor, double segundos) {
        ScaleTransition cambio = new ScaleTransition(Duration.seconds(segundos), contenedor);
        cambio.setFromX(1.0);
        cambio.setFromY(1.0);
        cambio.setToX(0.8);
        cambio.setToY(0.8);
        cambio.setCycleCount(4);
        cambio.setAutoReverse(true);
        cambio.play();
    }

}
