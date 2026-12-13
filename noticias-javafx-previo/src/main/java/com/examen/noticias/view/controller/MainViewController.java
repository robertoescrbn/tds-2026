package com.examen.noticias.view.controller;

import com.examen.noticias.DatosDemo;
import com.examen.noticias.controller.ControladorNoticias;
import com.examen.noticias.exportacion.ExportadorCsv;
import com.examen.noticias.exportacion.ExportadorTxt;
import com.examen.noticias.model.Noticia;
import com.examen.noticias.model.Seccion;

import javafx.fxml.FXML;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/**
 * Controlador JavaFX de la ventana principal
 */
public class MainViewController {

    // ---- Vista (inyectada desde main-view.fxml) ----
    @FXML private ComboBox<Seccion> cmbFiltroSeccion;
    @FXML private ComboBox<String> cmbOrden;
    @FXML private TextField txtBusqueda;
    @FXML private ListView<Noticia> lstNoticias;
    @FXML private Label lblTitulo;
    @FXML private TextArea txtDetalle;
    @FXML private Button btnMarcarLeida;
    @FXML private TextField txtNuevoTitulo;
    @FXML private TextArea txtNuevoTexto;
    @FXML private ComboBox<Seccion> cmbNuevaSeccion;
    @FXML private ComboBox<String> cmbFormato;
    @FXML private Label lblEstadisticas;
    @FXML private Label lblMensaje;

    // ---- Modelo ----
    private final ControladorNoticias controlador = ControladorNoticias.INSTANCE;

    @FXML
    private void initialize() {
        cmbFiltroSeccion.getItems().setAll(Seccion.values());
        cmbNuevaSeccion.getItems().setAll(Seccion.values());
        cmbOrden.getItems().setAll("Sin ordenar", "Título (A-Z)", "Sección", "No leídas primero");
        cmbOrden.setValue("Sin ordenar");
        cmbFormato.getItems().setAll("TXT", "CSV");
        cmbFormato.setValue("TXT");

        lstNoticias.setCellFactory(lv -> new ListCell<>() {
            @Override
            protected void updateItem(Noticia n, boolean empty) {
                super.updateItem(n, empty);
                if (empty || n == null) {
                    setText(null);
                    setStyle("");
                } else {
                    setText((n.isLeida() ? "✔ " : "● ") + n.getTitulo() + "  ·  " + n.getSeccion());
                    setStyle(n.isLeida() ? "-fx-text-fill: gray;" : "-fx-font-weight: bold;");
                }
            }
        });
        lstNoticias.getSelectionModel().selectedItemProperty()
                .addListener((obs, anterior, seleccionada) -> mostrarDetalle(seleccionada));

        refrescarLista();
    }

    // ------------------------------------------------------------------
    // Manejadores de eventos
    // ------------------------------------------------------------------

    @FXML
    private void onFiltrar() {
        refrescarLista();
    }

    @FXML
    private void onQuitarFiltro() {
        cmbFiltroSeccion.setValue(null);
        refrescarLista();
    }

    @FXML
    private void onMarcarLeida() {
        Noticia seleccionada = lstNoticias.getSelectionModel().getSelectedItem();
        if (seleccionada == null) {
            return;
        }
        seleccionada.setLeida(true);
        refrescarLista();
    }

    @FXML
    private void onAgregarNoticia() {
        String titulo = txtNuevoTitulo.getText();
        String texto = txtNuevoTexto.getText();
        Seccion seccion = cmbNuevaSeccion.getValue();

        // Reglas de validación
        if (titulo == null || titulo.isBlank()) {
            mensaje("El título es obligatorio.");
            return;
        }
        if (texto == null || texto.trim().length() < 20) {
            mensaje("El texto debe tener al menos 20 caracteres.");
            return;
        }
        if (seccion == null) {
            mensaje("Debe elegir una sección.");
            return;
        }
        
        if (controlador.existeNoticia(titulo)) {
            mensaje("Ya existe una noticia con ese título.");
            return;
        }

        controlador.agregar(titulo.trim(), texto.trim(), seccion);

        txtNuevoTitulo.clear();
        txtNuevoTexto.clear();
        cmbNuevaSeccion.setValue(null);
        refrescarLista();
        mensaje("Noticia añadida correctamente.");
    }

    @FXML
    private void onExportar() {
        String formato = cmbFormato.getValue();
        if (formato == null) {
            mensaje("Elija un formato de exportación.");
            return;
        }
        Path destino = Path.of(System.getProperty("user.home"), "noticias." + formato.toLowerCase());
        try {
        	controlador.exportar(formato, destino);
            mensaje("Exportado en: " + destino);
        } catch (IOException e) {
            mensaje("Error al exportar: " + e.getMessage());
        }
    }

    @FXML
    private void onImportarAgencia() {
        Alert alerta = new Alert(Alert.AlertType.INFORMATION);
        alerta.setHeaderText("Importar desde agencia");
        alerta.setContentText("Funcionalidad pendiente de implementar.");
        alerta.showAndWait();
    }

    // ------------------------------------------------------------------
    // Lógica de la pantalla
    // ------------------------------------------------------------------

    private void refrescarLista() {
       Noticia seleccionPrevia = lstNoticias.getSelectionModel().getSelectedItem();

       List<Noticia> resultado = new ArrayList<>(controlador.getNoticias());
       
       // Primero filtramos por seccion 
       resultado = controlador.filtrarPorSeccion(resultado, cmbFiltroSeccion.getValue());

       // Segundo filtramos por texto
       resultado = controlador.filtrarPorTexto(resultado, txtBusqueda.getText());

        // Tercero ordenamos
       resultado = controlador.ordenar(resultado, cmbOrden.getValue());

        lstNoticias.getItems().setAll(resultado);
        if (seleccionPrevia != null && resultado.contains(seleccionPrevia)) {
            lstNoticias.getSelectionModel().select(seleccionPrevia);
        }
        // Actualizamos estadísticas de noticias leidas y porcentajes
        actualizarEstadisticas();
    }

    private void mostrarDetalle(Noticia noticia) {
        if (noticia == null) {
            lblTitulo.setText("");
            txtDetalle.clear();
            btnMarcarLeida.setDisable(true);
        } else {
            lblTitulo.setText(noticia.getTitulo() + "  (" + noticia.getSeccion() + ")");
            txtDetalle.setText(noticia.getTexto());
            btnMarcarLeida.setDisable(noticia.isLeida());
        }
    }

    private void actualizarEstadisticas() {
        lblEstadisticas.setText(String.format("Noticias: %d  |  No leídas: %d  |  Leídas: %.0f%%",
                controlador.getNoticias().size(), controlador.contarNoLeidas(), controlador.calcularPorcentajeLeidas()));
    }

    private void mensaje(String texto) {
        lblMensaje.setText(texto);
    }
}
