package edu.poo.modelo;

public class Genero {

    private int codGenero;
    private String nombreGenero;
    private boolean estadoGenero;
    private String nombreImagenGenero;
    private String nombreImagenOcultoGenero;

    public Genero() {
    }

    public Genero(int codGenero, String nombreGenero, boolean estadoGenero, String nombreImagenGenero, String nombreImagenOcultoGenero) {
        this.codGenero = codGenero;
        this.nombreGenero = nombreGenero;
        this.estadoGenero = estadoGenero;
        this.nombreImagenGenero = nombreImagenGenero;
        this.nombreImagenOcultoGenero = nombreImagenOcultoGenero;
    }

    public int getCodGenero() {
        return codGenero;
    }

    public String getNombreGenero() {
        return nombreGenero;
    }

    public boolean isEstadoGenero() {
        return estadoGenero;
    }

    public String getNombreImagenGenero() {
        return nombreImagenGenero;
    }

    public String getNombreImagenOcultoGenero() {
        return nombreImagenOcultoGenero;
    }

    public void setCodGenero(int codGenero) {
        this.codGenero = codGenero;
    }

    public void setNombreGenero(String nombreGenero) {
        this.nombreGenero = nombreGenero;
    }

    public void setEstadoGenero(boolean estadoGenero) {
        this.estadoGenero = estadoGenero;
    }

    public void setNombreImagenGenero(String nombreImagenGenero) {
        this.nombreImagenGenero = nombreImagenGenero;
    }

    public void setNombreImagenOcultoGenero(String nombreImagenOcultoGenero) {
        this.nombreImagenOcultoGenero = nombreImagenOcultoGenero;
    }

    @Override
    public String toString() {
        return "Genero{" + "codGenero=" + codGenero + ", nombreGenero=" + nombreGenero + ", estadoGenero=" + estadoGenero + ", nombreImagenGenero=" + nombreImagenGenero + ", nombreImagenOcultoGenero=" + nombreImagenOcultoGenero + '}';
    }


}
