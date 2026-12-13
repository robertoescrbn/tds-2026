package com.examen.noticias.model;

/** Una noticia: título, texto, sección y estado de lectura. */
public class Noticia {

    private final String titulo;
    private final String texto;
    private final Seccion seccion;
    private boolean leida;

    public Noticia(String titulo, String texto, Seccion seccion) {
        this.titulo = titulo;
        this.texto = texto;
        this.seccion = seccion;
        this.leida = false;
    }

    public String getTitulo() {
        return titulo;
    }

    public String getTexto() {
        return texto;
    }

    public Seccion getSeccion() {
        return seccion;
    }

    public boolean isLeida() {
        return leida;
    }

    public void setLeida(boolean leida) {
        this.leida = leida;
    }

    @Override
    public String toString() {
        return titulo + " [" + seccion + "]";
    }
}
