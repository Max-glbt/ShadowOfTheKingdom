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

// Import grid and tiles
import com.exemple.grid.*;
import com.exemple.tile.Tile;
import com.exemple.tile.production.*;

// Import needed for drag and drop
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.HBox;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;

public class Main extends Application {
    private Grid grid;
    private Button currentDraggedButton;
    private boolean dropSuccessful = false;
    private int indexButtonMenu;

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
        GridPane gridPane = grid.setGridPane(this);

        // Bouton pour aller au combat
        Button toCombatButton = new Button("Go to Combat (C)");
        toCombatButton.setOnAction(e -> switchToFight());


        // --- Menu des tuiles ---
        HBox tileMenu = new HBox(10);
        tileMenu.setPadding(new Insets(10));
        tileMenu.setStyle("-fx-background-color: #dddddd;");
        tileMenu.setPrefHeight(80);
        tileMenu.setLayoutX(540);
        tileMenu.setLayoutY(460);

        Tile[] tiles = {new Well(), new Mine(), new Forest()};

        for (int i = 0; i < tiles.length; i++) {
            String name = tiles[i].getName();
            Button tileButton = new Button();
            tileButton.setMinSize(80, 80);
            tileButton.setStyle("-fx-background-image: url('" + tiles[i].getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1;");

            // Drag détecté
            tileButton.setOnDragDetected(event -> {
                currentDraggedButton = tileButton;
                Dragboard db = tileButton.startDragAndDrop(TransferMode.ANY);
                ClipboardContent content = new ClipboardContent();
                content.putString(name);
                db.setContent(content);

                // Créer une image du bouton pour le drag
                SnapshotParameters params = new SnapshotParameters();
                params.setFill(Color.TRANSPARENT);
                WritableImage snapshot = tileButton.snapshot(params, null);
                db.setDragView(snapshot, snapshot.getWidth()/2, snapshot.getHeight()/2);
                indexButtonMenu = tileMenu.getChildren().indexOf(tileButton);
                tileMenu.getChildren().remove(tileButton);
                event.consume();
            });

            // Drag terminé - remettre la tuile si le drop a échoué
            tileButton.setOnDragDone(event -> {
                if (currentDraggedButton != null && !dropSuccessful) {
                    tileMenu.getChildren().add(indexButtonMenu, currentDraggedButton);
                }
                currentDraggedButton = null;
                dropSuccessful = false;
                event.consume();
            });

            tileMenu.getChildren().add(tileButton);
        }
        // --- Fin menu des tuiles ---

        Pane centerPane = new Pane();
        centerPane.getChildren().addAll(background, gridPane, tileMenu);
        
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

    public void notifyDropSuccess() {
        dropSuccessful = true;
    }

    private String toRgbString(Color color) {
        return String.format("#%02X%02X%02X",
            (int) (color.getRed() * 255),
            (int) (color.getGreen() * 255),
            (int) (color.getBlue() * 255));
    }

    public static void main(String[] args) {
        launch(args);
    }
}

