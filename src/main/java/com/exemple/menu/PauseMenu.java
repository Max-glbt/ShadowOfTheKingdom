package com.exemple.menu;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.application.Platform;


import com.exemple.grid.Grid;
import com.exemple.GameMode.Village;

public class PauseMenu {

    private Stage primaryStage;
    private Grid grid;
    private Village village;

    public PauseMenu(Stage primaryStage, Grid grid, Village village) {
        this.primaryStage = primaryStage;
        this.grid = grid;
        this.village = village;
    }

    public Button[] implementButtons(StackPane pauseContainer, Runnable switchToStartMenu) {
        // Bouton Reprendre - cache juste l'overlay
        Button resumeButton = new Button("Reprendre");
        resumeButton.setOnAction(e -> {
            pauseContainer.setVisible(false);
            grid.startAllProduction();
            village.startWeek();
        });

        // Bouton retour Menu principal
        Button returnHomeMenu = new Button("Menu Principal");
        returnHomeMenu.setOnAction(e -> {
            pauseContainer.setVisible(false);  // Cacher l'overlay
            switchToStartMenu.run();
            // Retourner au menu principal
        });

        // Bouton Quitter - ferme l'application
        Button quitButton = new Button("Quitter");
        quitButton.setOnAction(e -> Platform.exit());

        // Styliser les boutons
        resumeButton.setStyle("-fx-font-size: 16px; -fx-padding: 10 20;");
        returnHomeMenu.setStyle("-fx-font-size: 16px; -fx-padding: 10 20;");
        quitButton.setStyle("-fx-font-size: 16px; -fx-padding: 10 20;");

        return new Button[]{resumeButton, returnHomeMenu, quitButton};
    }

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