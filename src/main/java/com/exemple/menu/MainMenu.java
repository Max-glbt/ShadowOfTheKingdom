package com.exemple.menu;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.application.Platform;

/**
 * Classe représentant le menu principal du jeu.
 */
public class MainMenu {
    private Stage primaryStage;

    /**
     * Constructeur du menu principal.
     * @param primaryStage La fenêtre principale
     */
    public MainMenu(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

    /**
     * Crée les boutons du menu principal.
     * @param switchToGestion Action pour passer au mode gestion
     * @return Tableau contenant les boutons [Commencer, Quitter]
     */
    public Button[] implementButtons(Runnable switchToGestion) {
        // Créer les boutons
        Button startButton = new Button("Commencer");
        startButton.setOnAction(e -> switchToGestion.run());

        Button quitButton = new Button("Quitter");
        quitButton.setOnAction(e -> Platform.exit());

        // Styliser les boutons
        startButton.setStyle("-fx-font-size: 15px; -fx-padding: 10 30;");
        quitButton.setStyle("-fx-font-size: 15px; -fx-padding: 10 30;");

        return new Button[]{startButton, quitButton};
    }

    /**
     * Implémente les écouteurs de clavier pour le menu.
     * @param scene La scène à laquelle attacher les écouteurs
     * @param switchToGestion Action pour passer au mode gestion
     */
    public void implementKeyListener(Scene scene, Runnable switchToGestion) {
        // Gestion des entrées clavier
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ENTER) {
                switchToGestion.run();
            } else if (event.getCode() == KeyCode.ESCAPE) {
                primaryStage.close();
            }
        });
    }
}