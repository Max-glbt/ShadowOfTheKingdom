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

        this.primaryStage = primaryStage;
        this.village = village;
    }

    public StackPane MenuTeamMana(double width, double height, Stage menuStage, List<Ally> playerTeam) {}
    public StackPane MenuTile(double widthFinal, double height) {
        // Tenter de charger l'image, sinon utiliser un fond de couleur
        Rectangle bg;
        try {
            bg = createBackground("/assets/cityHallMenu.jpg", 700, 450);
        } catch (Exception e) {
            bg = new Rectangle(700, 450);
            bg.setArcWidth(20);
            bg.setArcHeight(20);
            bg.setFill(javafx.scene.paint.Color.rgb(40, 40, 60, 0.95));
            bg.setStroke(javafx.scene.paint.Color.GOLD);
            bg.setStrokeWidth(3);
        }

        Label label = new Label("Gestion d'Equipe");
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        // Bouton de fermeture
        Button closeButton = new Button("Fermer");
        closeButton.setStyle(
                "-fx-background-color: rgba(200,50,50,0.7);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 8 16;" +
                        "-fx-cursor: hand;"
        );

        // Conteneur principal avec tous les éléments
        VBox mainContent = new VBox(20);
        mainContent.setAlignment(Pos.CENTER);
        mainContent.getChildren().addAll(label, closeButton);

        StackPane overlay = new StackPane();
        overlay.setStyle("-fx-background-color: rgba(0, 0, 0, 0.7);");
        overlay.getChildren().addAll(bg, mainContent);

        closeButton.setOnAction(e -> overlay.setVisible(false));
        overlay.setOnMouseClicked(e -> {
            if (e.getTarget() == overlay) {
                overlay.setVisible(false);
            }
        });

        return overlay;
    }

    /// //////////creation de la team
    /// Personne selectionner ou alors la team de 4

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

    /// ////////// creation des boutons avec chaque allie : selectionner puis ajouter
    ///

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

    /// ////////// Modification du look du bouton apres appuie
    ///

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

    /// ////////// Look du bouton de maniere general
    ///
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

    /// ////////// Selection des allies qui ne sont pas dans une equipe
    ///

    private List<Ally> getAvailableAllies() {
        List<Ally> available = new ArrayList<>();
        for (Ally ally : allAllies) {
            if (!currentTeam.contains(ally)) {
                available.add(ally);
            }
        }
        return available;
    }

    /// ////////// Refresh lq view qpres modificqtiopn
    ///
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

    /// ////////// Message d' erreur si la team est sup a 4 : a modifier pour ne pas que ce soit une fenetre
    ///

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

    /// //////////  Un background rectangle : a voir si utile ?
    ///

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