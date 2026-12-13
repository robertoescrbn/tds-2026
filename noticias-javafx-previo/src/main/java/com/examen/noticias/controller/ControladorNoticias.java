package com.examen.noticias.controller;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

import com.examen.noticias.DatosDemo;
import com.examen.noticias.exportacion.ExportadorCsv;
import com.examen.noticias.exportacion.ExportadorTxt;
import com.examen.noticias.model.Noticia;
import com.examen.noticias.model.Seccion;
import com.examen.noticias.persistencia.NoticiaRepository;
import com.examen.noticias.persistencia.NoticiaRepositoryMemoria;

/**
 * Colección de noticias de la aplicación (parte del modelo).
 * Mantiene la lista de noticias y ofrece consultas sobre ellas.
 */
public enum ControladorNoticias {
	INSTANCE;

	private NoticiaRepository repositorio;

    private ControladorNoticias() {
    	this.repositorio = new NoticiaRepositoryMemoria();
    	DatosDemo.cargar(repositorio);
    }

    public List<Noticia> getNoticias() {
        return Collections.unmodifiableList(repositorio.buscarTodas());
    }

    public List<Noticia> filtrarPorSeccion(List<Noticia> listado, Seccion seccion) {
        List<Noticia> resultado = new ArrayList<>();
        
        if (seccion != null) {
            for (Noticia n : listado) {
                if (n.getSeccion() == seccion) {
                    resultado.add(n);
                }
            }
            return resultado;
        }
        return listado;
    }

	public List<Noticia> filtrarPorTexto(List<Noticia> listado, String patron) {		
        if (patron != null && !patron.isBlank()) {
            patron = patron.toLowerCase();
            List<Noticia> coincidencias = new ArrayList<>();
            for (Noticia n : listado) {
                if (n.getTitulo().toLowerCase().contains(patron)
                        || n.getTexto().toLowerCase().contains(patron)) {
                    coincidencias.add(n);
                }
            }
            return coincidencias;
        }
        return listado;        
	}
	
    public int contarNoLeidas() {
        int contador = 0;
        for (Noticia n : getNoticias()) {
            if (!n.isLeida()) {
                contador++;
            }
        }
        return contador;
    }
    
    public double calcularPorcentajeLeidas() {
        int total = 0;
        int leidas = 0;
        for (Noticia n : getNoticias()) {
            total++;
            if (n.isLeida()) {
                leidas++;
            }
        }
        if (total == 0) {
            return 0;
        }
        return leidas * 100.0 / total;
    }

    public Map<Seccion, Integer> contarPorSeccion() {
        Map<Seccion, Integer> resultado = new EnumMap<>(Seccion.class);
        for (Seccion s : Seccion.values()) {
            resultado.put(s, 0);
        }
        for (Noticia n : getNoticias()) {
            resultado.put(n.getSeccion(), resultado.get(n.getSeccion()) + 1);
        }
        return resultado;
    }

	public void agregar(String titulo, String texto, Seccion seccion) {
		Noticia nueva = new Noticia(titulo, texto, seccion);
		repositorio.guardar(nueva);		
	}

	public void exportar(String formato, Path destino) throws IOException {
        if (formato.equals("TXT")) {
            new ExportadorTxt().exportar(getNoticias(), destino);
        } else if (formato.equals("CSV")) {
            new ExportadorCsv().exportar(getNoticias(), destino);
        }		
	}

	public List<Noticia> ordenar(List<Noticia> resultado, String criterio) {
        if (criterio == null || criterio.equals("Sin ordenar")) {
            return resultado;
        }
        if (criterio.equals("Título (A-Z)")) {
            Collections.sort(resultado, new Comparator<Noticia>() {
                @Override
                public int compare(Noticia a, Noticia b) {
                    return a.getTitulo().compareToIgnoreCase(b.getTitulo());
                }
            });
        } else if (criterio.equals("Sección")) {
            Collections.sort(resultado, new Comparator<Noticia>() {
                @Override
                public int compare(Noticia a, Noticia b) {
                    return a.getSeccion().compareTo(b.getSeccion());
                }
            });
        } else if (criterio.equals("No leídas primero")) {
            Collections.sort(resultado, new Comparator<Noticia>() {
                @Override
                public int compare(Noticia a, Noticia b) {
                    return Boolean.compare(a.isLeida(), b.isLeida());
                }
            });
        }
		return resultado;
	}

	// Se podria usar buscarPorTitulo del Repositorio
	public boolean existeNoticia(String titulo) {
        for (Noticia n : getNoticias()) {
            if (n.getTitulo().equalsIgnoreCase(titulo.trim())) {
                return true;
            }
        }
        return false;
	}
	
}
