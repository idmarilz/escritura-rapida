package com.example.escritura.rapida;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;
import java.io.IOException;
import java.net.URL;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) throws IOException {
        URL resource = HelloApplication.class.getResource("/com/example/escritura/rapida/view/game-view.fxml");

        if (resource == null) {
            System.out.println("¡ERROR: No encontré el archivo FXML en la ruta especificada!");
        } else {
            FXMLLoader fxmlLoader = new FXMLLoader(resource);
            Scene scene = new Scene(fxmlLoader.load());
            stage.setTitle("Juego de escritura rápida");
            stage.setScene(scene);
            stage.setResizable(false);
            stage.show();
        }
    }

    public static void main(String[] args) {
        launch();
    }
}