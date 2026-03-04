package org.example.view

import javafx.application.Application
import javafx.geometry.Insets
import javafx.scene.Scene
import javafx.scene.control.Button
import javafx.scene.control.Label
import javafx.scene.control.TextField
import javafx.scene.layout.VBox
import javafx.stage.Stage

class VistaHelloWorld: Application() {
    override fun start(primaryStage: Stage) {

        // Definim els objectes composables
        val missatgeInicial: Label = Label("Escriu el teu nom")
        val nomUsuari: TextField = TextField()
        val salutacio: Label = Label()
        val btnConfirmar: Button = Button("Confirmar")

        val contenidorVertical: VBox = VBox(10.0)
        contenidorVertical.padding = Insets(10.0)
        contenidorVertical.children.addAll(
            missatgeInicial,
            nomUsuari,
            btnConfirmar,
            salutacio
        )

        // Acció que s'executarà quan es cliqui sobre el botó btnConfirmar
        btnConfirmar.setOnAction {
            // Actualitza el contingut del label salutacio
            salutacio.text = "Hola " + nomUsuari.text
        }

        // Definim l'escena principal que contindrà els composables
        val escenaPrincipal: Scene = Scene(contenidorVertical, 300.0, 200.0)

        // Definim la finestra del pop-up que contindrà l'escena
        primaryStage.title = "Vista Hello World"
        primaryStage.scene = escenaPrincipal
        primaryStage.show()
    }
}