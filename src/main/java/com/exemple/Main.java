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
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Pane;
import javafx.stage.Stage;
import javafx.util.Duration;
import javafx.scene.input.KeyCode;

import com.exemple.grid.Grid;
import com.exemple.grid.Cell;
import com.exemple.tile.Tile;

public class Main extends Application {
    private Grid grid;

    private Game game;
    private Scene sceneGestion;
    private Scene sceneFight;
    private Stage primaryStage;

    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.game = new Game();

        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        stage.setTitle("Shadow of the Kingdom");
        stage.setScene(sceneGestion);
        stage.show();
        game.startProduction();
    }

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(1080);
        background.setFitHeight(720);

        //Mise en place de la gride au démarrage
        grid = new Grid(4, 4);
        GridPane gridPane = grid.setGridPane();

        // Bouton pour aller au combat
        Button toCombatButton = new Button("Go to Combat (C)");
        toCombatButton.setOnAction(e -> switchToFight());

        
        Pane centerPane = new Pane();
        centerPane.getChildren().addAll(background, gridPane);
        
        BorderPane root = new BorderPane();
        root.setCenter(centerPane);
        root.setBottom(new StackPane(toCombatButton));

        Scene scene = new Scene(root, 1080, 720);

        // TOUCHES CLAVIER pour changer de scène
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.C) {
                switchToFight();
            }
        });

        return scene;
    }

    private Scene buildCombatScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(1080);
        background.setFitHeight(720);

        // Bouton pour retourner à la gestion
        Button toGestionButton = new Button("Back to Gestion (ESC)");
        toGestionButton.setOnAction(e -> switchToGestion());

        // Timeline pour mettre à jour le combat chaque frame
        Timeline timeline = new Timeline(new KeyFrame(Duration.millis(100), e -> {
            game.updateCombat();
        }));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();

        BorderPane root = new BorderPane();
        root.setCenter(new StackPane(background));
        root.setBottom(new StackPane(toGestionButton));

        Scene scene = new Scene(root, 1080, 720);

        // TOUCHES CLAVIER pour changer de scène
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE) {  // Appuie sur ESC pour revenir
                switchToGestion();
            }
        });

        return scene;
    }

    // Méthode pour passer à la scène de combat
    private void switchToFight() {
        primaryStage.setScene(sceneFight);
        game.startCombat();
        System.out.println("Switched to Combat scene");
    }

    // Méthode pour passer à la scène de gestion
    private void switchToGestion() {
        primaryStage.setScene(sceneGestion);
        game.endCombat();
        System.out.println("Switched to Gestion scene");
    }

    public static void main(String[] args) {
        launch(args);
    }
}

