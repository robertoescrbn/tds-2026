package com.examen.noticias.model;

/** Secciones en las que se clasifica una noticia. */
public enum Seccion {
    DEPORTES("Deportes"),
    POLITICA("Política"),
    GASTRONOMIA("Gastronomía"),
    CULTURA("Cultura"),
    TECNOLOGIA("Tecnología");

    private final String nombre;

    Seccion(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    @Override
    public String toString() {
        return nombre;
    }
}
