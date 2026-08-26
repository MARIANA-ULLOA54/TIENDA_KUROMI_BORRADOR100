package edu.poo.modelo;

public class Cancion {

    private int codCancion;
    private String nombreCancion;
    private Genero generoCancion;
    private String nombreCantante;
    private String nombreImagenCantante;
    private String nombreImagenOcultoCantante;
    private String nombreImagenAlbum;
    private String nombreImagenOcultoAlbum;

    public Cancion() {
    }

    public Cancion(int codCancion, String nombreCancion, Genero generoCancion, String nombreCantante, String nombreImagenCantante, String nombreImagenOcultoCantante, String nombreImagenAlbum, String nombreImagenOcultoAlbum) {
        this.codCancion = codCancion;
        this.nombreCancion = nombreCancion;
        this.generoCancion = generoCancion;
        this.nombreCantante = nombreCantante;
        this.nombreImagenCantante = nombreImagenCantante;
        this.nombreImagenOcultoCantante = nombreImagenOcultoCantante;
        this.nombreImagenAlbum = nombreImagenAlbum;
        this.nombreImagenOcultoAlbum = nombreImagenOcultoAlbum;
    }

    public int getCodCancion() {
        return codCancion;
    }

    public String getNombreCancion() {
        return nombreCancion;
    }

    public Genero getGeneroCancion() {
        return generoCancion;
    }

    public String getNombreCantante() {
        return nombreCantante;
    }

    public String getNombreImagenCantante() {
        return nombreImagenCantante;
    }

    public String getNombreImagenOcultoCantante() {
        return nombreImagenOcultoCantante;
    }

    public String getNombreImagenAlbum() {
        return nombreImagenAlbum;
    }

    public String getNombreImagenOcultoAlbum() {
        return nombreImagenOcultoAlbum;
    }

    public void setCodCancion(int codCancion) {
        this.codCancion = codCancion;
    }

    public void setNombreCancion(String nombreCancion) {
        this.nombreCancion = nombreCancion;
    }

    public void setGeneroCancion(Genero generoCancion) {
        this.generoCancion = generoCancion;
    }

    public void setNombreCantante(String nombreCantante) {
        this.nombreCantante = nombreCantante;
    }

    public void setNombreImagenCantante(String nombreImagenCantante) {
        this.nombreImagenCantante = nombreImagenCantante;
    }

    public void setNombreImagenOcultoCantante(String nombreImagenOcultoCantante) {
        this.nombreImagenOcultoCantante = nombreImagenOcultoCantante;
    }

    public void setNombreImagenAlbum(String nombreImagenAlbum) {
        this.nombreImagenAlbum = nombreImagenAlbum;
    }

    public void setNombreImagenOcultoAlbum(String nombreImagenOcultoAlbum) {
        this.nombreImagenOcultoAlbum = nombreImagenOcultoAlbum;
    }

    @Override
    public String toString() {
        return "Cancion{" + "codCancion=" + codCancion + ", nombreCancion=" + nombreCancion + ", generoCancion=" + generoCancion + ", nombreCantante=" + nombreCantante + ", nombreImagenCantante=" + nombreImagenCantante + ", nombreImagenOcultoCantante=" + nombreImagenOcultoCantante + ", nombreImagenAlbum=" + nombreImagenAlbum + ", nombreImagenOcultoAlbum=" + nombreImagenOcultoAlbum + '}';
    }


}
