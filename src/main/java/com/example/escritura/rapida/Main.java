    package com.example.escritura.rapida;

import com.example.escritura.rapida.view.GameStage;
import javafx.application.Application;
import javafx.stage.Stage;

import java.io.IOException;

    public class Main extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) throws IOException {
        GameStage gs = new GameStage();
    }
}
