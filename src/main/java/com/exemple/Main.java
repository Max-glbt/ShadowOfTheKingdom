package com.exemple;

import javafx.application.Application;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;
import javafx.util.Duration;

public class Main extends Application {

    private Game game;                 // modèle partagé
    private Scene sceneGestion;
    private Scene sceneFight;

    @Override
    public void start(Stage stage) {

        this.game = new Game();

        sceneGestion = buildGestionScene(stage);
        sceneCombat  = buildCombatScene(stage);

        stage.setTitle("Shadow of the Kingdom");
        stage.setScene(sceneGestion);
        stage.show();
        game.startProduction();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

