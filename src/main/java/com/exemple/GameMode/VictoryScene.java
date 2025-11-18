package com.exemple.GameMode;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.Button;
import com.exemple.Main;

public class VictoryScene {

    private Main mainApp;
    private Scene scene;

    public VictoryScene(Main mainApp) {
        this.mainApp = mainApp;
        buildScene();
    }

    private void buildScene() {
        StackPane root = new StackPane();

        // Fond noir
        Rectangle bg = new Rectangle(1920, 1080);
        bg.setFill(Color.BLACK);

        // Texte de victoire
        Text victoryText = new Text("VICTOIRE !");
        victoryText.setFont(Font.font("Arial", FontWeight.BOLD, 72));
        victoryText.setFill(Color.GOLD);
        victoryText.setTranslateY(-200);

        // Bouton retour
        Button returnButton = new Button("Retour à la Gestion");
        returnButton.setPrefWidth(300);
        returnButton.setPrefHeight(50);
        returnButton.setStyle("-fx-font-size: 18px; -fx-background-color: #006400; -fx-text-fill: white;");
        returnButton.setTranslateY(350);
        returnButton.setOnAction(e -> mainApp.switchToGestion());

        root.getChildren().addAll(bg, victoryText, returnButton);
        scene = new Scene(root, 1920, 1080);
    }

    public Scene getScene() {
        return scene;
    }
}

