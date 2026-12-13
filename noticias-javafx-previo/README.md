# Gestor de noticias (JavaFX + MVC)

Proyecto base para el examen. Aplicación de escritorio con una única ventana definida en FXML.

## Ejecutar
```
mvn clean javafx:run
```
En Eclipse: importar como proyecto Maven y ejecutar `mvn javafx:run` (o la clase `com.examen.noticias.App` con las dependencias de JavaFX en el classpath).

## Estructura (MVC)
```
src/main/java/com/examen/noticias
├── App.java                      Arranque JavaFX
├── DatosDemo.java                Datos de demostración
├── model/                        MODELO: Noticia, Seccion
├── controller/                   CONTROLADOR: ControladorNoticias
├── view/			    
   └── controller/                View Controller de la vista principal
├── exportacion/                  Exportadores a ficheros TXT y CSV
└── persitencia/                  Patrón repositorio para persistir en memoria
src/main/resources/com/exampen/noticias/view/main-view.fxml   VISTA
```
