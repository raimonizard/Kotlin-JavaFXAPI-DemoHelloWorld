package org.example

import javafx.application.Application
import org.example.view.VistaHelloWorld
import kotlin.jvm.java

/**
 * Entry point des d'on es comença a executar el projecte
 * @author RIS
 */
fun main() {
    mostrarHelloWorld()
}

private fun mostrarHelloWorld() {
    try {
        /* Cridem a la vista de JavaFX API */
        Application.launch(VistaHelloWorld()::class.java)
    }catch (ise: IllegalStateException){
        println("ERROR: Si es tanca finestra de la GUI no es pot llançar més d'un cop mentre la app es troba en execució. S'hauria de generar una nova scene.")
    }catch(e: Exception){
        println("FATAL ERROR: ${e.stackTraceToString()}")
    }
}