package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import com.exemple.character.Ally;
import com.exemple.GameMode.Village;

import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Separator;
import javafx.scene.control.ProgressBar;
import javafx.scene.control.ScrollPane.ScrollBarPolicy;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;

public class TrainingGround extends ProductiveTile {

    private Ally allyInTraining;

    private Button stopButton;
    private VBox infosBox;
    private HBox allyButtonsContainer;

    public TrainingGround() {
        super(0, new ArrayList<>(Arrays.asList(0, 0, 0, 0)), 40, 0, "TrainingGround");
        imagePath = "/assets/tiles/productiveTiles/trainingGround.png";
    }

    public void setVillage(Village village) {
        this.village = village;
    }

    public void setAllyInTraining(Ally ally) {
        this.allyInTraining = ally;
        ally.setIsTraining(true);

        cost = new ArrayList<>();
        for (int c : ally.getTrainingCost()) cost.add(c);

        if (cellAttributed != null) cellAttributed.changeTextButton();
        startProduction();
    }

    public void removeAllyInTraining() {
        if (allyInTraining != null) {
            allyInTraining.setIsTraining(false);
            allyInTraining = null;
        }
        stopTotallyProduction();
    }

    public String getAllyName() {
        if (allyInTraining == null) return "Aucun";
        return allyInTraining.getName() + " ";
    }

    public void giveExp() {
        if (allyInTraining != null) {
            allyInTraining.setExp(allyInTraining.getMaxExp() / 2);
        }
    }

    public void stopTotallyProduction() {
        if (productionTimer != null) {
            productionTimer.cancel();
            productionTimer = null;
        }
        if (resourceCheckTimer != null) {
            resourceCheckTimer.cancel();
            resourceCheckTimer = null;
        }
        isProducing = false;
    }

    @Override
    public void getRessources() {
        super.getRessources();
        giveExp();
    }

    @Override
    public StackPane MenuTile(double widthFinal, double height) {

        StackPane overlay = new StackPane();
        Rectangle darkBackground = new Rectangle(2000, 2000);
        darkBackground.setFill(Color.rgb(0, 0, 0, 0.7));

        Image image = new Image(getClass().getResource("/assets/TrainingGroundBackground.png").toExternalForm());
        Rectangle menuBackground = new Rectangle(500, 450);
        menuBackground.setArcWidth(20);
        menuBackground.setArcHeight(20);
        menuBackground.setFill(new ImagePattern(image));
        menuBackground.setStrokeWidth(2);
        menuBackground.setStroke(Color.GRAY);

        Label titre = new Label("TRAINING GROUND");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        VBox contenuPrincipal = new VBox(15);
        contenuPrincipal.setAlignment(Pos.TOP_CENTER);
        contenuPrincipal.setPadding(new Insets(20));

        Label allyStatusLabel = new Label("Personnage en entraînement:");
        allyStatusLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        Label allyNameLabel = new Label(getAllyName());
        allyNameLabel.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 16px; -fx-font-weight: bold;");

        HBox allySection = new HBox(10);
        allySection.setAlignment(Pos.CENTER_LEFT);
        allySection.getChildren().addAll(allyStatusLabel, allyNameLabel);

        VBox allyDisplayBox = new VBox(10);
        allyDisplayBox.setAlignment(Pos.CENTER);
        allyDisplayBox.setStyle("-fx-border-color: #4a4a4a; -fx-border-width: 2; -fx-border-radius: 10; -fx-padding: 10;");
        updateAllyDisplayBox(allyDisplayBox);

        Label selectAllyLabel = new Label("Sélectionner un personnage:");
        selectAllyLabel.setStyle("-fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold;");

        this.allyButtonsContainer = new HBox(10);
        this.allyButtonsContainer.setAlignment(Pos.CENTER);
        this.allyButtonsContainer.setPrefHeight(80);
        this.allyButtonsContainer.setStyle("-fx-border-color: #4a4a4a; -fx-border-width: 2; -fx-border-radius: 10; -fx-padding: 10;");

        updateAllyButtonsContainer(this.allyButtonsContainer, allyNameLabel, allyDisplayBox);

        this.infosBox = new VBox(5);
        this.infosBox.setStyle("-fx-border-color: #4a4a4a; -fx-border-width: 1; -fx-border-radius: 5; -fx-padding: 10;");
        updateCostsDisplay(this.infosBox);

        HBox actionButtons = new HBox(10);
        actionButtons.setAlignment(Pos.CENTER);

        this.stopButton = new Button("Arrêter l'entraînement");
        this.stopButton.setStyle("-fx-background-color: #8B0000; -fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 10;");
        this.stopButton.setDisable(allyInTraining == null);

        this.stopButton.setOnAction(e -> {
            removeAllyInTraining();
            allyNameLabel.setText("Aucun");
            updateAllyDisplayBox(allyDisplayBox);
            updateAllyButtonsContainer(this.allyButtonsContainer, allyNameLabel, allyDisplayBox);
            updateCostsDisplay(this.infosBox);
            this.stopButton.setDisable(true);
        });

        Button closeButton = new Button("✕");
        closeButton.setStyle("-fx-background-color: #8B0000; -fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold; -fx-padding: 5 15; -fx-background-radius: 10;");
        closeButton.setOnAction(e -> {
            overlay.setVisible(false);
            overlay.setManaged(false);
        });

        actionButtons.getChildren().addAll(stopButton, closeButton);

        contenuPrincipal.getChildren().addAll(
                titre,
                new Separator(Orientation.HORIZONTAL),
                allySection,
                allyDisplayBox,
                selectAllyLabel,
                allyButtonsContainer,
                infosBox,
                actionButtons
        );

        ScrollPane scrollPane = new ScrollPane(contenuPrincipal);
        scrollPane.setHbarPolicy(ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent;");

        StackPane menuContainer = new StackPane(menuBackground, scrollPane);

        overlay.getChildren().addAll(darkBackground, menuContainer);
        overlay.setAlignment(Pos.CENTER);

        return overlay;
    }

    private void updateAllyDisplayBox(VBox box) {
        box.getChildren().clear();

        if (allyInTraining != null) {
            ImageView img = new ImageView(allyInTraining.getSprite());
            img.setFitWidth(100);
            img.setFitHeight(100);
            img.setPreserveRatio(true);

            Label level = new Label("Niveau: " + allyInTraining.getLevel());
            level.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");

            Label exp = new Label("EXP: " + allyInTraining.getExp() + " / " + allyInTraining.getMaxExp());
            exp.setStyle("-fx-text-fill: #90EE90; -fx-font-size: 12px;");

            ProgressBar expBar = new ProgressBar((double) allyInTraining.getExp() / allyInTraining.getMaxExp());
            expBar.setPrefWidth(200);

            box.getChildren().addAll(img, level, exp, expBar);
        } else {
            Label empty = new Label("Aucun personnage en entraînement");
            empty.setStyle("-fx-text-fill: #888; -fx-font-size: 12px; -fx-font-style: italic;");
            box.getChildren().add(empty);
        }
    }

    private void updateAllyButtonsContainer(HBox container, Label allyNameLabel, VBox allyDisplayBox) {
        container.getChildren().clear();

        if (village == null) return;

        boolean found = false;

        for (Ally ally : village.getAllies()) {
            if (!ally.getIsTraining()) {
                Button b = creerBoutonAlly(ally, allyNameLabel, allyDisplayBox);
                container.getChildren().add(b);
                found = true;
            }
        }

        if (!found) {
            Label empty = new Label("Tous les personnages s'entraînent déjà");
            empty.setStyle("-fx-text-fill: #888; -fx-font-size: 11px; -fx-font-style: italic;");
            container.getChildren().add(empty);
        }
    }

    private void updateCostsDisplay(VBox box) {
        box.getChildren().clear();

        Label costLabel = new Label("Coûts d'entraînement:");
        costLabel.setStyle("-fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold;");

        if (allyInTraining != null) {
            String[] names = {"Bois", "Pierre", "Blé", "Or"};
            int[] costs = allyInTraining.getTrainingCost();

            HBox line = new HBox(15);
            line.setAlignment(Pos.CENTER);

            for (int i = 0; i < costs.length; i++) {
                Label item = new Label(names[i] + ": " + costs[i]);
                item.setStyle("-fx-text-fill: #87CEEB; -fx-font-size: 10px;");
                line.getChildren().add(item);
            }

            box.getChildren().addAll(costLabel, line);
        } else {
            Label empty = new Label("Sélectionnez un personnage pour voir les coûts");
            empty.setStyle("-fx-text-fill: #888; -fx-font-size: 10px; -fx-font-style: italic;");
            box.getChildren().addAll(costLabel, empty);
        }
    }

    private Button creerBoutonAlly(Ally ally, Label allyNameLabel, VBox allyDisplayBox) {

        VBox content = new VBox(5);
        content.setAlignment(Pos.CENTER);

        ImageView img = new ImageView(ally.getSprite());
        img.setFitWidth(60);
        img.setFitHeight(60);
        img.setPreserveRatio(true);

        Label name = new Label(ally.getClass().getSimpleName());
        name.setStyle("-fx-text-fill: white; -fx-font-size: 11px; -fx-font-weight: bold;");

        Label level = new Label("Lvl " + ally.getLevel());
        level.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 10px;");

        content.getChildren().addAll(img, name, level);

        Button b = new Button();
        b.setGraphic(content);
        b.setStyle(
                "-fx-background-color: rgba(255,255,255,0.3);" +
                        "-fx-background-radius: 15;" +
                        "-fx-padding: 10;" +
                        "-fx-border-color: white;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 15;"
        );

        b.setOnAction(e -> {

            setAllyInTraining(ally);

            allyNameLabel.setText(ally.getName() + " ");
            updateAllyDisplayBox(allyDisplayBox);
            updateAllyButtonsContainer(this.allyButtonsContainer, allyNameLabel, allyDisplayBox);
            updateCostsDisplay(this.infosBox);

            this.stopButton.setDisable(false);
        });

        return b;
    }
}
