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

/**
 * Classe représentant la scène de défaite.
 * Affiche un message de défaite et permet de retourner au menu principal.
 */
public class DefeatScene {

    private Main mainApp;
    private Scene scene;

    /**
     * Constructeur de la scène de défaite.
     * @param mainApp L'application principale
     */
    public DefeatScene(Main mainApp) {
        this.mainApp = mainApp;
    }

    /**
     * Construit la scène de défaite.
     */
    public void buildScene() {
        StackPane root = new StackPane();

        // Fond noir
        Rectangle bg = new Rectangle(1280, 720);
        bg.setFill(Color.BLACK);

        // Texte de défaite
        Text defeatText = new Text("DÉFAITE");
        defeatText.setFont(Font.font("Arial", FontWeight.BOLD, 72));
        defeatText.setFill(Color.RED);
        defeatText.setTranslateY(-200);

        // Bouton retour
        Button returnButton = new Button("Retour au Menu Principal");
        returnButton.setPrefWidth(300);
        returnButton.setPrefHeight(50);
        returnButton.setStyle("-fx-font-size: 18px; -fx-background-color: #8B0000; -fx-text-fill: white;");
        returnButton.setTranslateY(150);
        returnButton.setOnAction(e -> {
            mainApp.resetGame();
            mainApp.switchToStartMenu();
        });

        root.getChildren().addAll(bg, defeatText, returnButton);
        scene = new Scene(root, 1280, 720);
    }

    /**
     * Récupère la scène.
     * @return La scène de défaite
     */
    public Scene getScene() {
        buildScene();
        return scene;
    }
}
