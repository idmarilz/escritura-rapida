package com.example.escritura.rapida.controller;

import com.example.escritura.rapida.model.LogicaJuego;
import javafx.animation.Animation;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.media.AudioClip;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.util.Duration;
import java.net.URL;

public class GameController {

    @FXML
    private Label labelTiempo;
    @FXML
    private Label labelPalabra;
    @FXML
    private TextField campoEscritura;
    @FXML
    private Label labelNivel;
    @FXML
    private Label labelMensaje;
    @FXML
    private VBox panelFinal;
    @FXML
    private Label labelResumenFinal;

    private int segundosPorNivel = 20;
    private int segundosRestantes;
    private int nivelesCompletados = 0;
    private int palabrasAceptadasEnEsteNivel = 0;
    private int PALABRAS_PARA_SUBIR_NIVEL = 5;
    private Timeline cronometro;
    private LogicaJuego juego = new LogicaJuego();

    private AudioClip sonidoAcierto;
    private MediaPlayer musicaFondo;

    @FXML
    public void initialize() {
        cargarSonidos();
        iniciarMusica();
        panelFinal.setVisible(true);
        panelFinal.toFront();
        campoEscritura.setDisable(true);
    }
    private void iniciarMusica() {
        if (musicaFondo != null) {
            musicaFondo.play();
        }
    }
    private void cargarSonidos() {
        URL rutaAcierto = getClass().getResource("/com/example/escritura/rapida/view/sonidos/acierto.mp3");
        if (rutaAcierto != null) sonidoAcierto = new AudioClip(rutaAcierto.toExternalForm());


        URL rutaMusica = getClass().getResource("/com/example/escritura/rapida/view/sonidos/musica_fondo.mp3");
        if (rutaMusica != null) {
            Media media = new Media(rutaMusica.toExternalForm());
            musicaFondo = new MediaPlayer(media);
            musicaFondo.setCycleCount(MediaPlayer.INDEFINITE);
            musicaFondo.setVolume(0.3);
        }

    }

    @FXML
    public void verificarPalabra() {

        String textoUsuario = campoEscritura.getText().trim();
        String palabraCorrecta = labelPalabra.getText();

        if (textoUsuario.equalsIgnoreCase(palabraCorrecta)) {
            procesarAcierto();
        } else {

            System.out.println("Palabra incorrecta" + textoUsuario);
            finalizarJuego();

            labelMensaje.setText("¡Te equivocaste!");
            labelMensaje.setStyle("-fx-text-fill: #ff4d4d;");
        }
    }

    private void procesarAcierto() {
        if (sonidoAcierto != null) {
            sonidoAcierto.play();
        }
        palabrasAceptadasEnEsteNivel++;
        if (palabrasAceptadasEnEsteNivel >= PALABRAS_PARA_SUBIR_NIVEL){
            nivelesCompletados++;
        palabrasAceptadasEnEsteNivel = 0;
        if (segundosPorNivel > 5) {
            segundosPorNivel -= 1;
        }
    }
        campoEscritura.clear();
        mostrarSiguientePalabra();
        reiniciarTemporizador();


        //labelMensaje.setText("¡Correcto! Nivel superado");
        //labelMensaje.setStyle("-fx-text-fill: #2ecc71;");


        if (nivelesCompletados % 5 == 0 && segundosPorNivel > 2) {
            segundosPorNivel -= 2;
        }

        campoEscritura.clear();
        mostrarSiguientePalabra();
        reiniciarTemporizador();
    }

    private void mostrarSiguientePalabra() {
        labelPalabra.setText(juego.obtenerSiguientePalabra());
        labelNivel.setText("Nivel: " + (nivelesCompletados + 1) + " (" + palabrasAceptadasEnEsteNivel + "/" + PALABRAS_PARA_SUBIR_NIVEL + ")");
    }

    private void reiniciarTemporizador() {
        segundosRestantes = segundosPorNivel;
        labelTiempo.setText("Tiempo: " + segundosRestantes);
        iniciarReloj();
    }

    private void iniciarReloj() {
        if (cronometro != null) cronometro.stop();

        cronometro = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            segundosRestantes--;
            labelTiempo.setText("Tiempo: " + segundosRestantes);

            if (segundosRestantes <= 0) {
                cronometro.stop();
                finalizarJuego();
            }
        }));
        cronometro.setCycleCount(Animation.INDEFINITE);
        cronometro.play();
    }

    private void finalizarJuego() {

        if (cronometro != null) {
            cronometro.stop();
        }
        campoEscritura.setDisable(true);
        panelFinal.setVisible(true);
        panelFinal.toFront();
        labelResumenFinal.setText("¿Quieres continuar el juego?");

        if (musicaFondo != null) {
            musicaFondo.pause();
        }
    }
    @FXML
    public void reiniciarJuego() {
        segundosPorNivel = 20;
        nivelesCompletados = 0;
        palabrasAceptadasEnEsteNivel = 0;
        campoEscritura.setDisable(false);
        campoEscritura.clear();
        panelFinal.setVisible(false);
        campoEscritura.requestFocus();
        if (musicaFondo != null) musicaFondo.play();

        mostrarSiguientePalabra();
        reiniciarTemporizador();
    }

    @FXML
    public void salirJuego() {
        System.exit(0);
    }
}