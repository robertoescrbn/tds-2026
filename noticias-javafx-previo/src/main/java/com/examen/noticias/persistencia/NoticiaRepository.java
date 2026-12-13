package com.examen.noticias.persistencia;

import com.examen.noticias.model.Noticia;
import com.examen.noticias.model.Seccion;

import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Repositorio del agregado {@link Noticia} (Repository).
 * Es una abstracción del dominio: la implementación concreta vive en la capa de infraestructura.
 */
public interface NoticiaRepository {

	void guardar(Noticia noticia);

    Optional<Noticia> buscarPorTitulo(String id);

    List<Noticia> buscarTodas();
}
