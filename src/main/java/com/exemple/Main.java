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
import javafx.scene.input.KeyCode;

public class Main extends Application {

    private Game game;
    private Scene sceneGestion;
    private Scene sceneFight;
    private Scene sceneMainMenu;
    private Stage primaryStage;


    @Override
    public void start(Stage stage) {
        this.primaryStage = stage;
        this.game = new Game();

        sceneMainMenu = buildMainMenuScene();
        sceneGestion = buildGestionScene();
        sceneFight = buildCombatScene();

        stage.setTitle("Shadow of the Kingdom");
        stage.setScene(sceneMainMenu);
        stage.show();
        game.startProduction();
    }

    private Scene buildMainMenuScene() {
        ImageView background = new ImageView(new Image("/assets/MenuStart.png"));
        background.setFitWidth(1080);
        background.setFitHeight(720);

        // Bouton pour commencer le jeu
        Button startButton = new Button("Start Game");
        startButton.setOnAction(e -> {
            // Logique pour démarrer le jeu
            System.out.println("Démarrer le jeu");
        });

        BorderPane root = new BorderPane();
        root.setCenter(new StackPane(background));
        root.setBottom(new StackPane(startButton));

        return new Scene(root, 1080, 720);
    }

    private Scene buildGestionScene() {
        ImageView background = new ImageView(new Image("/assets/map2dGame.png"));
        background.setFitWidth(1080);
        background.setFitHeight(720);

        // Bouton pour aller au combat
        Button toCombatButton = new Button("Go to Combat (C)");
        toCombatButton.setOnAction(e -> switchToFight());

        BorderPane root = new BorderPane();
        root.setCenter(new StackPane(background));
        root.setBottom(new StackPane(toCombatButton));

        Scene scene = new Scene(root, 1080, 720);

        // TOUCHES CLAVIER pour changer de scène
        scene.setOnKeyPressed(event -> {
            System.out.println("Touche appuyée: " + event.getCode()); // Debug
            if (event.getCode() == KeyCode.C) {
                System.out.println("Touche C détectée !"); // Debug
                switchToFight();
            }
        });

        // S'assurer que la scène peut recevoir les événements clavier
        scene.getRoot().setFocusTraversable(true);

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

        Scene scene = new Scene(root, 1680, 1080);

        // TOUCHES CLAVIER pour changer de scène
        scene.setOnKeyPressed(event -> {
            if (event.getCode() == KeyCode.ESCAPE || event.getCode() == KeyCode.G) {
                switchToGestion();
            }
        });

        // S'assurer que la scène peut recevoir les événements clavier
        scene.getRoot().setFocusTraversable(true);

        return scene;
    }

    // Méthode pour passer à la scène de combat
    private void switchToFight() {
        primaryStage.setScene(sceneFight);
        game.startCombat();
        System.out.println("Switched to Combat scene");
    }

    private void switchToStartMenu() {
        primaryStage.setScene(sceneMainMenu);
        game.startScene();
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

