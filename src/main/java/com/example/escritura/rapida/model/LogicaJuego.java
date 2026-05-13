package com.example.escritura.rapida.model;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class LogicaJuego {
    private int nivelActual = 1;
    private List<String> palabrasNivel;
    private int indicePalabraActual = 0;

    public LogicaJuego(){
        cargarPalabras();
    }

private void cargarPalabras(){
    if (nivelActual == 1) {
        palabrasNivel = new ArrayList<>(Arrays.asList("renacuajo", "sistema", "capital", "reductor"));
    }
    else if (nivelActual == 2 ){
        palabrasNivel = new ArrayList<>(Arrays.asList("caduca", "imperialismo", "social", "derrocar"));
    }
    else {
        palabrasNivel = new ArrayList<>(Arrays.asList("revolucion", "comprension", "humanidad", "ternura"));
    }
    indicePalabraActual = 0;
}

public String obtenerSiguientePalabra() {
    if (indicePalabraActual < palabrasNivel.size()) {
        return palabrasNivel.get(indicePalabraActual++);
    } else {
        nivelActual++;
        cargarPalabras();
        return obtenerSiguientePalabra();
    }
}

    public int getNivelActual() {
        return nivelActual;

    }


}



