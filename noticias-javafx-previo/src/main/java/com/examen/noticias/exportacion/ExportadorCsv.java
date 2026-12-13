package com.examen.noticias.exportacion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.examen.noticias.model.Noticia;

/** Exporta las noticias a un fichero CSV (separador ';'). */
public class ExportadorCsv {

    public void exportar(List<Noticia> noticias, Path destino) throws IOException {
        StringBuilder sb = new StringBuilder();

        // Cabecera
        sb.append("titulo;texto;seccion;leida\n");

        // Cuerpo
        for (Noticia n : noticias) {
            sb.append(n.getTitulo()).append(";");
            sb.append(n.getTexto()).append(";");
            sb.append(n.getSeccion()).append(";");
            sb.append(n.isLeida()).append("\n");
        }

        // Pie
        sb.append("# total;").append(noticias.size()).append("\n");

        Files.writeString(destino, sb.toString());
    }
}
