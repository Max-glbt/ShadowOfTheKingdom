package com.exemple.menu;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.input.KeyCode;
import javafx.stage.Stage;
import javafx.application.Platform;

public class MainMenu {
    private Stage primaryStage;

    public MainMenu(Stage primaryStage) {
        this.primaryStage = primaryStage;
    }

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