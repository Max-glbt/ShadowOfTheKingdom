package com.exemple.menu;

import com.exemple.character.Ally;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import java.util.ArrayList;
import java.util.List;

public class TeamManagementMenu {

    private List<Ally> allAvailableAllies = new ArrayList<>();
    private List<Ally> currentTeam = new ArrayList<>();
    private Ally selectedAlly = null;
    private Stage primaryStage;
    private StackPane mainContainer;
    private StackPane menuOverlay;
    private Runnable onConfirm;
    private VBox currentTeamSection;
    private VBox availableSection;
    private Label teamInfo;
    private ScrollPane mainScrollPane;

    public void showTeamManagementMenu(Stage primaryStage, List<Ally> playerTeam, List<Ally> availableAllies) {
        this.primaryStage = primaryStage;
        this.currentTeam = new ArrayList<>(playerTeam);
        this.allAvailableAllies = new ArrayList<>(availableAllies);
        this.onConfirm = () -> {};

        displayMenu();
    }

    public void showTeamManagementMenu(Stage primaryStage, List<Ally> playerTeam, List<Ally> availableAllies, Runnable onConfirm) {
        this.primaryStage = primaryStage;
        this.currentTeam = new ArrayList<>(playerTeam);
        this.allAvailableAllies = new ArrayList<>(availableAllies);
        this.onConfirm = onConfirm != null ? onConfirm : () -> {};

        displayMenu();
    }

    private void displayMenu() {
        // Récupère le container principal de la scène
        if (primaryStage.getScene().getRoot() instanceof StackPane) {
            mainContainer = (StackPane) primaryStage.getScene().getRoot();
        } else {
            // Si ce n'est pas un StackPane, on en crée un
            mainContainer = new StackPane();
        }

        // Crée l'overlay (fond noir semi-transparent)
        Rectangle darkOverlay = new Rectangle();
        darkOverlay.setFill(Color.rgb(0, 0, 0, 0.85)); // Opacité plus forte (0.85 au lieu de 0.7)
        darkOverlay.setWidth(1280);
        darkOverlay.setHeight(720);
        darkOverlay.widthProperty().bind(primaryStage.widthProperty());
        darkOverlay.heightProperty().bind(primaryStage.heightProperty());

        // Crée le menu
        VBox menuContent = createMenuContent();

        // Conteneur du menu (plus petit, centré)
        VBox menuContainer = new VBox(20);
        menuContainer.setAlignment(Pos.CENTER);
        menuContainer.setPadding(new Insets(20));
        menuContainer.setStyle("-fx-background-color: rgba(30, 30, 50, 0.95); -fx-border-color: #FFD700; -fx-border-width: 3; -fx-background-radius: 15;");
        menuContainer.setPrefWidth(600);
        menuContainer.setPrefHeight(550);
        menuContainer.setMaxWidth(600);
        menuContainer.setMaxHeight(550);
        menuContainer.getChildren().add(menuContent);

        // Overlay principal
        menuOverlay = new StackPane();
        menuOverlay.getChildren().addAll(darkOverlay, menuContainer);
        menuOverlay.setAlignment(Pos.CENTER);

        // Ajoute le menu à la scène principale
        mainContainer.getChildren().add(menuOverlay);
    }

    private VBox createMenuContent() {
        VBox mainContent = new VBox(15);
        mainContent.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Gestion d'Équipe");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        teamInfo = new Label("Équipe actuelle : " + currentTeam.size() + "/4");
        teamInfo.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 14px;");

        currentTeamSection = createTeamSection("Équipe actuelle (4 max)", currentTeam, true);
        availableSection = createTeamSection("Alliés disponibles", getAvailableAllies(), false);

        VBox scrollContent = new VBox(15);
        scrollContent.getChildren().addAll(currentTeamSection, availableSection);

        ScrollPane scrollPane = new ScrollPane(scrollContent);
        scrollPane.setFitToWidth(true);
        scrollPane.setStyle("-fx-control-inner-background: rgba(0, 0, 0, 0.5); -fx-background-color: transparent; -fx-focus-color: transparent;");
        scrollPane.setPrefHeight(350);
        VBox.setVgrow(scrollPane, Priority.ALWAYS);

        HBox buttonContainer = new HBox(15);
        buttonContainer.setAlignment(Pos.CENTER);
        buttonContainer.setPadding(new Insets(10, 0, 0, 0));

        Button confirmButton = new Button("Confirmer");
        styleButton(confirmButton, "#28a745");
        confirmButton.setOnAction(e -> confirmTeam());

        Button cancelButton = new Button("Annuler");
        styleButton(cancelButton, "#dc3545");
        cancelButton.setOnAction(e -> closeMenu());

        buttonContainer.getChildren().addAll(confirmButton, cancelButton);

        mainContent.getChildren().addAll(title, teamInfo, scrollPane, buttonContainer);

        this.mainScrollPane = scrollPane;
        return mainContent;
    }

    private VBox createTeamSection(String sectionTitle, List<Ally> allies, boolean isCurrentTeam) {
        VBox section = new VBox(10);
        section.setAlignment(Pos.CENTER);
        section.setStyle("-fx-background-color: rgba(60, 60, 80, 0.6); -fx-padding: 12; -fx-background-radius: 8; -fx-border-color: #FFD700; -fx-border-width: 1.5;");

        Label sectionLabel = new Label(sectionTitle);
        sectionLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px; -fx-font-weight: bold;");

        HBox buttonsContainer = new HBox(8);
        buttonsContainer.setAlignment(Pos.CENTER);
        buttonsContainer.setPadding(new Insets(8));

        for (Ally ally : allies) {
            Button allyButton = createAllyButton(ally, buttonsContainer, isCurrentTeam);
            buttonsContainer.getChildren().add(allyButton);
        }

        section.getChildren().addAll(sectionLabel, buttonsContainer);
        return section;
    }

    private Button createAllyButton(Ally ally, HBox container, boolean isCurrentTeam) {
        VBox content = new VBox(3);
        content.setAlignment(Pos.CENTER);

        try {
            ImageView img = new ImageView(ally.getSprite());
            img.setFitWidth(50);
            img.setFitHeight(50);
            img.setPreserveRatio(true);

            Label name = new Label(ally.getName());
            name.setStyle("-fx-text-fill: white; -fx-font-size: 11px; -fx-font-weight: bold;");

            Label level = new Label("Niv. " + ally.getLevel());
            level.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 9px;");

            content.getChildren().addAll(img, name, level);
        } catch (Exception e) {
            Label fallback = new Label(ally.getName() + "\nNiv. " + ally.getLevel());
            fallback.setStyle("-fx-text-fill: white; -fx-font-size: 10px;");
            content.getChildren().add(fallback);
        }

        Button button = new Button();
        button.setGraphic(content);
        button.setMinWidth(80);
        button.setMinHeight(80);
        button.setPrefWidth(80);
        button.setPrefHeight(80);
        updateButtonStyle(button, false);

        button.setOnAction(e -> {
            selectedAlly = ally;

            for (var node : container.getChildren()) {
                if (node instanceof Button) {
                    updateButtonStyle((Button) node, false);
                }
            }

            updateButtonStyle(button, true);

            if (isCurrentTeam) {
                currentTeam.remove(ally);
                System.out.println(ally.getName() + " retiré de l'équipe");
            } else {
                if (currentTeam.size() < 4) {
                    currentTeam.add(ally);
                    System.out.println(ally.getName() + " ajouté à l'équipe");
                } else {
                    showAlert("L'équipe est complète (4 personnages maximum) !");
                    return;
                }
            }

            refreshDisplay();
        });

        return button;
    }

    private void updateButtonStyle(Button button, boolean selected) {
        if (selected) {
            button.setStyle(
                    "-fx-background-color: linear-gradient(to bottom, #FFD700, #FFA500);" +
                            "-fx-border-color: #FFD700; -fx-border-width: 2px;" +
                            "-fx-background-radius: 8; -fx-border-radius: 8;" +
                            "-fx-effect: dropshadow(gaussian, gold, 8, 0.7, 0, 0);"
            );
        } else {
            button.setStyle(
                    "-fx-background-color: linear-gradient(to bottom, #4a5568, #2d3748);" +
                            "-fx-border-color: #718096; -fx-border-width: 1px;" +
                            "-fx-background-radius: 8; -fx-border-radius: 8;"
            );
        }
    }

    private void styleButton(Button button, String color) {
        button.setStyle(
                "-fx-background-color: " + color + ";" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 12px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 8 16;" +
                        "-fx-background-radius: 5;" +
                        "-fx-cursor: hand;"
        );
        button.setOnMouseEntered(e -> button.setOpacity(0.8));
        button.setOnMouseExited(e -> button.setOpacity(1.0));
    }

    private List<Ally> getAvailableAllies() {
        List<Ally> available = new ArrayList<>();
        for (Ally ally : allAvailableAllies) {
            if (!currentTeam.contains(ally)) {
                available.add(ally);
            }
        }
        return available;
    }

    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Attention");
        alert.setContentText(message);
        alert.showAndWait();
    }

    private void refreshDisplay() {
        selectedAlly = null;
        teamInfo.setText("Équipe actuelle : " + currentTeam.size() + "/4");

        if (mainScrollPane != null) {
            VBox scrollContent = new VBox(15);
            currentTeamSection = createTeamSection("Équipe actuelle (4 max)", currentTeam, true);
            availableSection = createTeamSection("Alliés disponibles", getAvailableAllies(), false);
            scrollContent.getChildren().addAll(currentTeamSection, availableSection);
            mainScrollPane.setContent(scrollContent);
        }
    }

    public List<Ally> getCurrentTeam() {
        return currentTeam;
    }

    private void confirmTeam() {
        if (currentTeam.isEmpty()) {
            showAlert("L'équipe ne peut pas être vide !");
            return;
        }

        System.out.println("Équipe confirmée avec " + currentTeam.size() + " alliés");
        for (Ally ally : currentTeam) {
            System.out.println("  - " + ally.getName());
        }

        if (onConfirm != null) {
            onConfirm.run();
        }

    }

    private void closeMenu() {
        if (mainContainer != null && menuOverlay != null) {
            mainContainer.getChildren().remove(menuOverlay);
        }
    }
}