package com.examen.noticias;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;

import com.examen.noticias.persistencia.NoticiaRepository;
import com.examen.noticias.persistencia.NoticiaRepositoryMemoria;


/**
 * Punto de entrada de la aplicación JavaFX.
 * Carga la vista principal definida en FXML.
 */
public class App extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        FXMLLoader loader = new FXMLLoader(
                App.class.getResource("/com/examen/noticias/view/main-view.fxml"));
        Scene scene = new Scene(loader.load(), 950, 640);
        stage.setTitle("Gestor de noticias");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
