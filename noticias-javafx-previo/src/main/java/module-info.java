module com.examen.noticias.NoticiasFX
{
    requires javafx.controls;
    requires javafx.fxml;

    opens com.examen.noticias to javafx.fxml;
    opens com.examen.noticias.view.controller to javafx.fxml;
    exports com.examen.noticias;
}
