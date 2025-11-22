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
import javafx.scene.shape.Rectangle;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.application.Platform;

/**
 * Tuile représentant un terrain d'entraînement.
 * Permet d'entraîner un allié pour lui faire gagner de l'expérience.
 */
public class TrainingGround extends ProductiveTile {

    private Ally allyInTraining;
    private Ally selectedAlly;

    /**
     * Constructeur du terrain d'entraînement.
     */
    public TrainingGround() {
        super(0, new ArrayList<>(Arrays.asList(0, 0, 0, 0)), 40, 0, "TrainingGround");
        imagePath = "/assets/tiles/productiveTiles/trainingGround.png";
    }

    /**
     * Définit le village associé.
     * @param village Le village
     */
    public void setVillage(Village village) {
        this.village = village;
    }

    /**
     * Place un allié en entraînement.
     * @param ally L'allié à entraîner
     */
    public void setAllyInTraining(Ally ally) {
        this.allyInTraining = ally;
        ally.setIsTraining(true);
        cost = new ArrayList<>();

        for (int c : ally.getTrainingCost()) {
            cost.add(c);
        }

        while (cost.size() < 3) {
            cost.add(0);
        }

        if (cellAttributed != null) {
            Platform.runLater(() -> cellAttributed.changeTextButton());
        }
        startProduction();
    }

    /**
     * Retire l'allié en entraînement.
     */
    public void removeAllyInTraining() {
        if (allyInTraining != null) {
            allyInTraining.setIsTraining(false);
            allyInTraining = null;
        }
        stopTotallyProduction();

        if (cellAttributed != null) {
            Platform.runLater(() -> cellAttributed.changeTextButton());
        }
    }

    /**
     * Récupère le nom de l'allié en entraînement.
     * @return Le nom ou null
     */
    public String getAllyName() {
        if (allyInTraining == null) {
            return null;
        }
        return allyInTraining.getName();
    }

    /**
     * Donne de l'expérience à l'allié en entraînement.
     */
    public void giveExp() {
        if (allyInTraining != null) {
            int currentExp = allyInTraining.getExp();
            int expGain = 50;

            allyInTraining.setExp(currentExp + expGain);

        }
    }

    /**
     * Arrête complètement la production.
     */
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
    public void startProduction() {
        if (allyInTraining == null) {
            return;
        }

        if (productionTimer != null) {
            productionTimer.cancel();
        }
        if (resourceCheckTimer != null) {
            resourceCheckTimer.cancel();
        }

        isProducing = true;
        isPaused = false;
        productionStartTime = System.currentTimeMillis();

        productionTimer = new java.util.Timer();
        productionTimer.scheduleAtFixedRate(new java.util.TimerTask() {
            @Override
            public void run() {
                getRessources();
                productionStartTime = System.currentTimeMillis();
            }
        }, 60000, 60000);

    }

    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        selectedAlly = null;

        Rectangle bg;
        try {
            bg = createBackground("/assets/TrainingGroundBackground.png", 600, 500);
        } catch (Exception e) {
            bg = new Rectangle(600, 500);
            bg.setArcWidth(20);
            bg.setArcHeight(20);
            bg.setFill(Color.rgb(40, 30, 50, 0.95));
            bg.setStroke(Color.DARKGOLDENROD);
            bg.setStrokeWidth(3);
        }

        Label titre = new Label("TRAINING GROUND");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        VBox allyDisplayBox = createAllyDisplayBox();

        Label selectLabel = new Label("Sélectionner un personnage à entraîner:");
        selectLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        HBox allyButtonsContainer = new HBox(10);
        allyButtonsContainer.setAlignment(Pos.CENTER);
        allyButtonsContainer.setStyle(
                "-fx-border-color: #4a4a4a;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-color: rgba(0,0,0,0.3);" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 10;"
        );
        allyButtonsContainer.setPrefHeight(120);

        VBox costsBox = createCostsDisplay();

        Button actionButton = new Button();
        updateActionButton(actionButton);

        Button closeButton = new Button("Fermer");
        closeButton.setStyle(
                "-fx-background-color: rgba(100,100,100,0.7);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 8;" +
                        "-fx-padding: 10 20;" +
                        "-fx-font-size: 14px;"
        );

        actionButton.setOnAction(e -> {
            if (allyInTraining != null) {
                removeAllyInTraining();
                selectedAlly = null;
            } else if (selectedAlly != null) {
                setAllyInTraining(selectedAlly);
            }
            updateFullDisplay(allyDisplayBox, allyButtonsContainer, costsBox, actionButton);
        });

        HBox actionButtons = new HBox(15);
        actionButtons.setAlignment(Pos.CENTER);
        actionButtons.getChildren().addAll(actionButton, closeButton);

        populateAllyButtons(allyButtonsContainer, allyDisplayBox, costsBox, actionButton);

        VBox mainContent = new VBox(20);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(20));
        mainContent.getChildren().addAll(
                titre,
                new Separator(Orientation.HORIZONTAL),
                allyDisplayBox,
                selectLabel,
                allyButtonsContainer,
                costsBox,
                actionButtons
        );

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setHbarPolicy(ScrollBarPolicy.NEVER);
        scrollPane.setVbarPolicy(ScrollBarPolicy.AS_NEEDED);
        scrollPane.setStyle("-fx-background-color: transparent; -fx-background: transparent;");
        scrollPane.setFitToWidth(true);
        scrollPane.setPrefViewportHeight(480);

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);");
        overlay.getChildren().addAll(bg, scrollPane);

        closeButton.setOnAction(e -> {
            overlay.setVisible(false);
            overlay.setManaged(false);
        });

        overlay.setOnMouseClicked(e -> {
            if (e.getTarget() == overlay) {
                overlay.setVisible(false);
                overlay.setManaged(false);
            }
        });

        return overlay;
    }

    private void updateActionButton(Button button) {
        if (allyInTraining != null) {
            button.setText("Arrêter l'entraînement");
            button.setStyle(
                    "-fx-background-color: rgba(200,50,50,0.7);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 10 20;" +
                            "-fx-font-size: 14px;"
            );
            button.setDisable(false);
        } else if (selectedAlly != null) {
            button.setText("Envoyer à l'entraînement");
            button.setStyle(
                    "-fx-background-color: rgba(255,215,0,0.7);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 10 20;" +
                            "-fx-font-size: 14px;"
            );
            button.setDisable(false);
        } else {
            button.setText("Envoyer à l'entraînement");
            button.setStyle(
                    "-fx-background-color: rgba(100,100,100,0.5);" +
                            "-fx-text-fill: white;" +
                            "-fx-font-weight: bold;" +
                            "-fx-background-radius: 8;" +
                            "-fx-padding: 10 20;" +
                            "-fx-font-size: 14px;"
            );
            button.setDisable(true);
        }
    }

    private VBox createAllyDisplayBox() {
        VBox box = new VBox(10);
        box.setAlignment(Pos.CENTER);
        box.setStyle(
                "-fx-border-color: #4a4a4a;" +
                        "-fx-border-width: 2;" +
                        "-fx-border-radius: 10;" +
                        "-fx-background-color: rgba(0,0,0,0.3);" +
                        "-fx-background-radius: 10;" +
                        "-fx-padding: 15;"
        );
        box.setPrefHeight(150);
        box.setMaxWidth(350);
        box.setPrefWidth(350);
        box.setPadding(new Insets(10));

        if (allyInTraining != null) {
            try {
                ImageView img = new ImageView(allyInTraining.getSprite());
                img.setFitWidth(80);
                img.setFitHeight(80);
                img.setPreserveRatio(true);

                Label name = new Label(allyInTraining.getName());
                name.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 16px; -fx-font-weight: bold;");

                Label level = new Label("Niveau: " + allyInTraining.getLevel());
                level.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");

                Label exp = new Label("EXP: " + allyInTraining.getExp() + " / " + allyInTraining.getMaxExp());
                exp.setStyle("-fx-text-fill: #90EE90; -fx-font-size: 12px;");

                ProgressBar expBar = new ProgressBar((double) allyInTraining.getExp() / allyInTraining.getMaxExp());
                expBar.setPrefWidth(200);
                expBar.setStyle("-fx-accent: #90EE90;");

                box.getChildren().addAll(img, name, level, exp, expBar);
            } catch (Exception e) {
                Label error = new Label("Erreur affichage allié");
                error.setStyle("-fx-text-fill: red;");
                box.getChildren().add(error);
            }
        } else {
            Label empty = new Label("Personne ne s'entraîne");
            empty.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");
            box.getChildren().add(empty);
        }

        return box;
    }

    private void populateAllyButtons(HBox container, VBox displayBox, VBox costsBox, Button actionButton) {
        container.getChildren().clear();
        container.setMaxWidth(500);
        container.setPrefWidth(500);
        container.setPadding(new Insets(8));
        container.setSpacing(8);

        if (village == null) {
            Label empty = new Label("Village non initialisé");
            empty.setStyle("-fx-text-fill: red; -fx-font-size: 12px;");
            container.getChildren().add(empty);
            return;
        }

        java.util.List<Ally> allAllies = village.getAvailableAllies();
        if (allAllies == null || allAllies.isEmpty()) {
            Label empty = new Label("Aucun personnage disponible");
            empty.setStyle("-fx-text-fill: #888; -fx-font-size: 12px; -fx-font-style: italic;");
            container.getChildren().add(empty);
            return;
        }

        boolean hasAvailableAllies = false;
        for (Ally ally : allAllies) {
            if (!ally.isDead() && !ally.getIsTraining()) {
                Button b = createAllyButton(ally, displayBox, container, costsBox, actionButton);
                container.getChildren().add(b);
                hasAvailableAllies = true;
            }
        }

        if (!hasAvailableAllies) {
            Label empty = new Label("Tous les personnages s'entraînent déjà ou sont morts");
            empty.setStyle("-fx-text-fill: #888; -fx-font-size: 12px; -fx-font-style: italic;");
            container.getChildren().add(empty);
        }
    }

    private Button createAllyButton(Ally ally, VBox displayBox, HBox buttonsContainer, VBox costsBox, Button actionButton) {
        VBox content = new VBox(5);
        content.setAlignment(Pos.CENTER);

        try {
            ImageView img = new ImageView(ally.getSprite());
            img.setFitWidth(50);
            img.setFitHeight(50);
            img.setPreserveRatio(true);

            Label name = new Label(ally.getName());
            name.setStyle("-fx-text-fill: white; -fx-font-size: 11px; -fx-font-weight: bold;");

            Label level = new Label("Lvl " + ally.getLevel());
            level.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 10px;");

            content.getChildren().addAll(img, name, level);
        } catch (Exception e) {
            Label fallback = new Label(ally.getName());
            fallback.setStyle("-fx-text-fill: white;");
            content.getChildren().add(fallback);
        }

        Button button = new Button();
        button.setGraphic(content);
        button.setMinWidth(80);
        button.setPrefWidth(80);

        updateButtonStyle(button, false);

        button.setOnAction(e -> {
            selectedAlly = ally;

            for (var node : buttonsContainer.getChildren()) {
                if (node instanceof Button) {
                    Button otherButton = (Button) node;
                    updateButtonStyle(otherButton, false);
                }
            }

            updateButtonStyle(button, true);
            updateCostsDisplay(costsBox);
            updateActionButton(actionButton);
        });

        return button;
    }

    private void updateButtonStyle(Button button, boolean selected) {
        if (selected) {
            button.setStyle(
                    "-fx-background-color: rgba(255,215,0,0.4);" +
                            "-fx-background-radius: 10;" + "-fx-padding: 8;" +
                            "-fx-border-color: #FFD700;" +
                            "-fx-border-width: 3;" +
                            "-fx-border-radius: 10;"
            );
        } else {
            button.setStyle(
                    "-fx-background-color: rgba(255,255,255,0.2);" +
                            "-fx-background-radius: 10;" +
                            "-fx-padding: 8;" +
                            "-fx-border-color: white;" +
                            "-fx-border-width: 2;" +
                            "-fx-border-radius: 10;"
            );
        }
    }

    private VBox createCostsDisplay() {
        VBox box = new VBox();
        box.setMaxWidth(300);
        box.setPrefWidth(300);
        box.setPadding(new Insets(8));
        box.setSpacing(8);

        box.setAlignment(Pos.CENTER);
        box.setStyle(
                "-fx-border-color: #4a4a4a;" +
                        "-fx-border-width: 1;" +
                        "-fx-border-radius: 5;" +
                        "-fx-background-color: rgba(0,0,0,0.2);" +
                        "-fx-background-radius: 5;" +
                        "-fx-padding: 10;"
        );

        updateCostsDisplay(box);
        return box;
    }

    private void updateCostsDisplay(VBox box) {
        box.getChildren().clear();

        Label costLabel = new Label("Coûts d'entraînement par minute:");
        costLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        Ally allyToShow = (allyInTraining != null) ? allyInTraining : selectedAlly;

        if (allyToShow != null) {
            String[] names = {"Eau", "Nourriture", "Bois"};
            int[] costs = allyToShow.getTrainingCost();

            HBox line = new HBox(15);
            line.setAlignment(Pos.CENTER);

            for (int i = 0; i < Math.min(costs.length, names.length); i++) {
                Label item = new Label(names[i] + ": " + costs[i]);
                item.setStyle("-fx-text-fill: #87CEEB; -fx-font-size: 12px;");
                line.getChildren().add(item);
            }

            box.getChildren().addAll(costLabel, line);
        } else {
            Label empty = new Label("Sélectionnez un personnage pour voir les coûts");
            empty.setStyle("-fx-text-fill: #888; -fx-font-size: 11px; -fx-font-style: italic;");
            box.getChildren().addAll(costLabel, empty);
        }
    }

    private void updateFullDisplay(VBox displayBox, HBox buttonsContainer, VBox costsBox, Button actionButton) {
        if (allyInTraining == null) {
            selectedAlly = null;
        }

        displayBox.getChildren().clear();
        VBox newDisplay = createAllyDisplayBox();
        displayBox.getChildren().addAll(newDisplay.getChildren());

        populateAllyButtons(buttonsContainer, displayBox, costsBox, actionButton);

        updateCostsDisplay(costsBox);

        updateActionButton(actionButton);
    }

    //    @Override
    //    public void startProduction() {
    //        if (allyInTraining == null){
    //            return;
    //        }
    //        super.startProduction();
    //    }
}
