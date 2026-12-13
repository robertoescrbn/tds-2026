package com.examen.noticias;

import com.examen.noticias.model.Noticia;
import com.examen.noticias.model.Seccion;
import com.examen.noticias.persistencia.NoticiaRepository;

/**
 * Datos de ejemplo para arrancar la aplicación.
 * NOTA PARA EL ALUMNO: esta clase es solo un cargador de datos de prueba
 */
public final class DatosDemo {

    private DatosDemo() {
    }

    public static void cargar(NoticiaRepository repositorio) {
        repositorio.guardar(new Noticia("El equipo local gana la liga",
                "Tras una temporada brillante, el equipo local se proclamó campeón en la última jornada.",
                Seccion.DEPORTES));
        repositorio.guardar(new Noticia("Final de Copa en la ciudad",
                "La ciudad acogerá la final de Copa el próximo mes con más de cuarenta mil asistentes.",
                Seccion.DEPORTES));
        repositorio.guardar(new Noticia("Aprobados los presupuestos",
                "El parlamento aprobó los presupuestos tras un debate de más de diez horas de duración.",
                Seccion.POLITICA));
        repositorio.guardar(new Noticia("Nueva ley de transparencia",
                "El gobierno presenta una ley que obligará a publicar todos los contratos públicos.",
                Seccion.POLITICA));
        repositorio.guardar(new Noticia("Ruta de la tapa en el centro",
                "Más de treinta bares participan en la ruta gastronómica que arranca este fin de semana.",
                Seccion.GASTRONOMIA));
        repositorio.guardar(new Noticia("Abre un museo de arte digital",
                "El nuevo museo propone un recorrido interactivo por las obras más influyentes del siglo.",
                Seccion.CULTURA));
        repositorio.guardar(new Noticia("Lanzan un nuevo lenguaje de programación",
                "Un grupo de investigadores presenta un lenguaje pensado para facilitar la concurrencia.",
                Seccion.TECNOLOGIA));
    }
}
