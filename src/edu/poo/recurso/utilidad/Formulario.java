package edu.poo.recurso.utilidad;

import javafx.scene.control.TextField;

public class Formulario {

    public static void maximoCaracteres(TextField caja,
            int valorMaximo) {
        caja.textProperty().addListener((vo) -> {
            if (caja.getText().length() > valorMaximo) {
                String cadena = caja.getText()
                        .substring(0, valorMaximo);
                caja.setText(cadena);
            }
        });
    }

    public static void soloNumeros(TextField caja) {
        caja.textProperty().addListener((vo, antiguo, nuevo) -> {
            try {
                Integer.valueOf(nuevo);
            } catch (NumberFormatException e) {
                if (caja.getText().length() > 0) {
                    String cadena = caja.getText()
                            .substring(0, caja.getText().length() - 1);
                    caja.setText(cadena);
                }
            }
        });
    }
}
