package edu.poo.recurso.dominio;

public enum Contenedor {
    ALTO_CABECERA(Configuracion.ALTO_APP
            * Configuracion.CABECERA_ALTO_PORCENTAJE),
    ALTO_CUERPO(Configuracion.ALTO_APP
            - (Configuracion.ALTO_APP
            * Configuracion.CABECERA_ALTO_PORCENTAJE));

    public static Object getChildren() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private final double valor;

    private Contenedor(double elValor) {
        this.valor = elValor;
    }

    public double getValor() {
        return valor;
    }
}