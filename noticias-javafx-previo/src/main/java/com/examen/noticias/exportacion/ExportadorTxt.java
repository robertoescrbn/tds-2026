package com.examen.noticias.exportacion;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import com.examen.noticias.model.Noticia;

/** Exporta las noticias a un fichero de texto plano. */
public class ExportadorTxt {

    public void exportar(List<Noticia> noticias, Path destino) throws IOException {
        StringBuilder sb = new StringBuilder();

        // Cabecera
        sb.append("===== NOTICIAS =====\n\n");

        // Cuerpo
        for (Noticia n : noticias) {
            sb.append(n.getTitulo()).append(" (").append(n.getSeccion()).append(")");
            if (n.isLeida()) {
                sb.append(" [LEIDA]");
            }
            sb.append("\n");
            sb.append(n.getTexto()).append("\n\n");
        }

        // Pie
        sb.append("===== Total: ").append(noticias.size()).append(" noticias =====\n");

        Files.writeString(destino, sb.toString());
    }
}
