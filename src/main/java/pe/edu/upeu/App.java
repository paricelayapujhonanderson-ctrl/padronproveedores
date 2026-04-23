package pe.edu.upeu;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;
import pe.edu.upeu.controller.ProveedorController;

/**
 * Clase principal que inicializa la aplicación JavaFX.
 * Forma parte de la vista principal y es el punto de entrada.
 */
public class App extends Application {

    @Override
    public void start(Stage primaryStage) {
        // Instanciamos el Controlador que también funciona como nuestro panel principal
        ProveedorController mainView = new ProveedorController();
        
        // Creamos la escena principal con las dimensiones
        Scene scene = new Scene(mainView, 900, 500);

        primaryStage.setTitle("Sistema CRUD - Padrón de Proveedores Gubernamentales (POO / MVC)");
        primaryStage.setScene(scene);
        primaryStage.setResizable(false); // Fija el tamaño de la ventana
        primaryStage.show();
    }

    public static void main(String[] args) {
        // Lanza la aplicación JavaFX
        launch(args);
    }
}
