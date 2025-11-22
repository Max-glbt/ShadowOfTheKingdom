package com.exemple.menu;

import com.exemple.character.Ally;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Modality;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class TeamManagementMenu {

    private List<Ally> allAllies = new ArrayList<>();
    private List<Ally> currentTeam = new ArrayList<>();
    private Ally selectedAlly = null;
    private boolean isAddingToTeam = true;

    public void showTeamManagementMenu(Stage primaryStage, List<Ally> playerTeam, List<Ally> availableAllies) {
        List<Ally> originalTeam = playerTeam;

        this.currentTeam = new ArrayList<>(playerTeam);
        this.allAllies = new ArrayList<>(availableAllies);

        Stage menuStage = new Stage();
        menuStage.initModality(Modality.APPLICATION_MODAL);
        menuStage.setTitle("Gestion d'équipe");

        StackPane root = MenuTeamMana(800, 600, menuStage, originalTeam);
        Scene scene = new Scene(root, 800, 600);
        menuStage.setScene(scene);
        menuStage.showAndWait();
    }

    public StackPane MenuTeamMana(double width, double height, Stage menuStage, List<Ally> playerTeam) {
        StackPane mainPane = new StackPane();

        // Background
        Rectangle bg = createBackground("/assets/cityHallMenu.jpg", width, height);

        // Conteneur principal
        VBox mainContent = new VBox(20);
        mainContent.setAlignment(Pos.TOP_CENTER);
        mainContent.setPadding(new Insets(30));
        mainContent.setMaxWidth(750);

        Label title = new Label("Gestion d'équipe");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 28px; -fx-font-weight: bold; -fx-effect: dropshadow(gaussian, black, 5, 0.5, 0, 2);");
        Label teamInfo = new Label("Équipe actuelle : " + currentTeam.size() + "/4");
        teamInfo.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 16px; -fx-font-weight: bold;");

        VBox currentTeamSection = createTeamSection("Équipe actuelle (4 max)", currentTeam, true);

        VBox availableSection = createTeamSection("Alliés disponibles", getAvailableAllies(), false);

        HBox actionButtons = new HBox(15);
        actionButtons.setAlignment(Pos.CENTER);

        Button addButton = new Button("Ajouter à l'équipe");
        Button removeButton = new Button("Retirer de l'équipe");
        Button saveButton = new Button("Sauvegarder");
        Button cancelButton = new Button("Annuler");

        styleButton(addButton, "#28a745");
        styleButton(removeButton, "#dc3545");
        styleButton(saveButton, "#007bff");
        styleButton(cancelButton, "#6c757d");

        addButton.setOnAction(e -> {
            if (selectedAlly != null && !currentTeam.contains(selectedAlly) && currentTeam.size() < 4) {
                currentTeam.add(selectedAlly);
                refreshDisplay(mainContent, currentTeamSection, availableSection, teamInfo);
            }
        });

        removeButton.setOnAction(e -> {
            if (selectedAlly != null && currentTeam.contains(selectedAlly)) {
                currentTeam.remove(selectedAlly);
                refreshDisplay(mainContent, currentTeamSection, availableSection, teamInfo);
            }
        });

        saveButton.setOnAction(e -> {
            if (currentTeam.size() == 4) {
                playerTeam.clear();
                playerTeam.addAll(currentTeam);
                menuStage.close();
            } else {
                showAlert("Vous devez avoir exactement 4 alliés dans votre équipe !");
            }
        });

        cancelButton.setOnAction(e -> menuStage.close());

        actionButtons.getChildren().addAll(addButton, removeButton, saveButton, cancelButton);

        mainContent.getChildren().addAll(title, teamInfo, currentTeamSection, availableSection, actionButtons);

        ScrollPane scrollPane = new ScrollPane(mainContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-background: transparent; -fx-background-color: transparent;");

        mainPane.getChildren().addAll(bg, scrollPane);
        return mainPane;
    }

    private VBox createTeamSection(String sectionTitle, List<Ally> allies, boolean isCurrentTeam) {
        VBox section = new VBox(10);
        section.setAlignment(Pos.CENTER);
        section.setStyle("-fx-background-color: rgba(0, 0, 0, 0.6); -fx-padding: 15; -fx-background-radius: 10;");

        Label sectionLabel = new Label(sectionTitle);
        sectionLabel.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        HBox buttonsContainer = new HBox(10);
        buttonsContainer.setAlignment(Pos.CENTER);
        buttonsContainer.setPadding(new Insets(10));

        for (Ally ally : allies) {
            Button allyButton = createAllyButton(ally, buttonsContainer);
            buttonsContainer.getChildren().add(allyButton);
        }

        section.getChildren().addAll(sectionLabel, buttonsContainer);
        return section;
    }

    private Button createAllyButton(Ally ally, HBox container) {
        VBox content = new VBox(5);
        content.setAlignment(Pos.CENTER);

        try {
            ImageView img = new ImageView(ally.getSprite());
            img.setFitWidth(60);
            img.setFitHeight(60);
            img.setPreserveRatio(true);

            Label name = new Label(ally.getName());
            name.setStyle("-fx-text-fill: white; -fx-font-size: 12px; -fx-font-weight: bold;");

            Label level = new Label("Niveau " + ally.getLevel());
            level.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 10px;");

            content.getChildren().addAll(img, name, level);
        } catch (Exception e) {
            Label fallback = new Label(ally.getName() + "\nNiv. " + ally.getLevel());
            fallback.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");
            content.getChildren().add(fallback);
        }

        Button button = new Button();
        button.setGraphic(content);
        button.setMinWidth(100);
        button.setMinHeight(100);

        updateButtonStyle(button, false);

        button.setOnAction(e -> {
            selectedAlly = ally;

            for (var node : container.getChildren()) {
                if (node instanceof Button) {
                    updateButtonStyle((Button) node, false);
                }
            }

            updateButtonStyle(button, true);
        });

        return button;
    }

    private void updateButtonStyle(Button button, boolean selected) {
        if (selected) {
            button.setStyle(
                    "-fx-background-color: linear-gradient(to bottom, #FFD700, #FFA500);" +
                            "-fx-border-color: #FFD700; -fx-border-width: 3px;" +
                            "-fx-background-radius: 10; -fx-border-radius: 10;" +
                            "-fx-effect: dropshadow(gaussian, gold, 10, 0.7, 0, 0);"
            );
        } else {
            button.setStyle(
                    "-fx-background-color: linear-gradient(to bottom, #4a5568, #2d3748);" +
                            "-fx-border-color: #718096; -fx-border-width: 2px;" +
                            "-fx-background-radius: 10; -fx-border-radius: 10;"
            );
        }
    }

    private void styleButton(Button button, String color) {
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 14px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 10 20;" +
                        "-fx-background-radius: 5;" +
                        "-fx-cursor: hand;"
        );
        button.setOnMouseEntered(e -> button.setOpacity(0.8));
        button.setOnMouseExited(e -> button.setOpacity(1.0));
    }

    private List<Ally> getAvailableAllies() {
        List<Ally> available = new ArrayList<>();
        for (Ally ally : allAllies) {
            if (!currentTeam.contains(ally)) {
                available.add(ally);
            }
        }
        return available;
    }

    private void refreshDisplay(VBox mainContent, VBox currentTeamSection, VBox availableSection, Label teamInfo) {
        selectedAlly = null;
        teamInfo.setText("Équipe actuelle : " + currentTeam.size() + "/4");

        mainContent.getChildren().remove(currentTeamSection);
        mainContent.getChildren().remove(availableSection);

        VBox newCurrentTeam = createTeamSection("Équipe actuelle (4 max)", currentTeam, true);
        VBox newAvailable = createTeamSection("Alliés disponibles", getAvailableAllies(), false);

        mainContent.getChildren().add(2, newCurrentTeam);
        mainContent.getChildren().add(3, newAvailable);
    }

    private void showAlert(String message) {
        Stage alertStage = new Stage();
        alertStage.initModality(Modality.APPLICATION_MODAL);
        alertStage.setTitle("Attention");

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(30));
        content.setStyle("-fx-background-color: #2d3748;");

        Label messageLabel = new Label(message);
        messageLabel.setStyle("-fx-text-fill: white; -fx-font-size: 16px;");

        Button okButton = new Button("OK");
        styleButton(okButton, "#007bff");
        okButton.setOnAction(e -> alertStage.close());

        content.getChildren().addAll(messageLabel, okButton);

        Scene scene = new Scene(content, 300, 150);
        alertStage.setScene(scene);
        alertStage.showAndWait();
    }

    private Rectangle createBackground(String imagePath, double width, double height) {
        Rectangle bg = new Rectangle(width, height);
        try {
            Image image = new Image(getClass().getResourceAsStream(imagePath));
            bg.setFill(new javafx.scene.paint.ImagePattern(image));
        } catch (Exception e) {
            bg.setFill(Color.rgb(40, 40, 60, 0.95));
        }
        return bg;
    }
}