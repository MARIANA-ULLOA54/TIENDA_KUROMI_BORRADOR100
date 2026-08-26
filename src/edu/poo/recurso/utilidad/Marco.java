package edu.poo.recurso.utilidad;

import javafx.scene.paint.Stop;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.LinearGradient;

public class Marco {

    public static Rectangle crear(double ancho, double alto,
            Stop[] arrColores, String colorBorde) {

        Rectangle marquito = new Rectangle(ancho, alto);
        marquito.setArcWidth(30);
        marquito.setArcHeight(30);
        marquito.setFill(new LinearGradient(0, 0, 0, 1, true,
                CycleMethod.NO_CYCLE, arrColores));
        marquito.setStroke(Color.web(colorBorde));
        return marquito;
    }
}
