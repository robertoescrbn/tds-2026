package com.examen.noticias.persistencia;

import com.examen.noticias.model.Noticia;
import com.examen.noticias.model.Seccion;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/** Implementación en memoria del repositorio de noticias (capa de infraestructura). */
public class NoticiaRepositoryMemoria implements NoticiaRepository {

    private final Map<String, Noticia> almacen = new LinkedHashMap<>();

    @Override
    public void guardar(Noticia noticia) {
        almacen.put(noticia.getTitulo(), noticia);
    }

    @Override
    public Optional<Noticia> buscarPorTitulo(String titulo) {
        return Optional.ofNullable(almacen.get(titulo));
    }

    @Override
    public List<Noticia> buscarTodas() {
        return new ArrayList<>(almacen.values());
    }

}
