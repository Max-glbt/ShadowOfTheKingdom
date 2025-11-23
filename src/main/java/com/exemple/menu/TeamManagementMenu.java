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

/**
 * Classe représentant le menu de gestion d'équipe.
 * Permet de sélectionner jusqu'à 4 alliés pour former une équipe.
 */
public class TeamManagementMenu {

    private List<Ally> allAvailableAllies = new ArrayList<>();
    private List<Ally> currentTeam = new ArrayList<>();
    private List<Ally> tempTeam = new ArrayList<>();  // NOUVEAU : équipe temporaire pour la sélection
    private Ally selectedAlly = null;
    private Stage primaryStage;
    private StackPane mainContainer;
    private StackPane menuOverlay;
    private Runnable onConfirm;
    private VBox currentTeamSection;
    private VBox availableSection;
    private Label teamInfo;
    private ScrollPane mainScrollPane;

    /**
     * Affiche le menu de gestion d'équipe.
     * @param primaryStage La fenêtre principale
     * @param playerTeam L'équipe actuelle du joueur
     * @param availableAllies Les alliés disponibles
     */
    public void showTeamManagementMenu(Stage primaryStage, List<Ally> playerTeam, List<Ally> availableAllies) {
        this.primaryStage = primaryStage;
        this.currentTeam = new ArrayList<>(playerTeam);
        this.tempTeam = new ArrayList<>(playerTeam);  // NOUVEAU : copie de l'équipe actuelle
        this.allAvailableAllies = new ArrayList<>(availableAllies);
        this.onConfirm = () -> {};

        displayMenu();
    }

    /**
     * Affiche le menu de gestion d'équipe avec callback.
     * @param primaryStage La fenêtre principale
     * @param playerTeam L'équipe actuelle du joueur
     * @param availableAllies Les alliés disponibles
     * @param onConfirm Action à exécuter lors de la confirmation
     */
    public void showTeamManagementMenu(Stage primaryStage, List<Ally> playerTeam, List<Ally> availableAllies, Runnable onConfirm) {
        this.primaryStage = primaryStage;
        this.currentTeam = new ArrayList<>(playerTeam);
        this.tempTeam = new ArrayList<>(playerTeam);  // NOUVEAU : copie de l'équipe actuelle
        this.allAvailableAllies = new ArrayList<>(availableAllies);
        this.onConfirm = onConfirm != null ? onConfirm : () -> {};

        displayMenu();
    }

    /**
     * Affiche le menu à l'écran.
     */
    private void displayMenu() {
        if (primaryStage.getScene().getRoot() instanceof StackPane) {
            mainContainer = (StackPane) primaryStage.getScene().getRoot();
        } else {
            mainContainer = new StackPane();
        }

        Rectangle darkOverlay = new Rectangle();
        darkOverlay.setFill(Color.rgb(0, 0, 0, 0.85));
        darkOverlay.setWidth(1280);
        darkOverlay.setHeight(720);
        darkOverlay.widthProperty().bind(primaryStage.widthProperty());
        darkOverlay.heightProperty().bind(primaryStage.heightProperty());

        VBox menuContent = createMenuContent();

        VBox menuContainer = new VBox(20);
        menuContainer.setAlignment(Pos.CENTER);
        menuContainer.setPadding(new Insets(20));
        menuContainer.setStyle("-fx-background-color: rgba(30, 30, 50, 0.95); -fx-border-color: #FFD700; -fx-border-width: 3; -fx-background-radius: 15;");
        menuContainer.setPrefWidth(600);
        menuContainer.setPrefHeight(550);
        menuContainer.setMaxWidth(600);
        menuContainer.setMaxHeight(550);
        menuContainer.getChildren().add(menuContent);

        menuOverlay = new StackPane();
        menuOverlay.getChildren().addAll(darkOverlay, menuContainer);
        menuOverlay.setAlignment(Pos.CENTER);

        mainContainer.getChildren().add(menuOverlay);
    }

    /**
     * Crée le contenu du menu.
     * @return Le conteneur du menu
     */
    private VBox createMenuContent() {
        VBox mainContent = new VBox(15);
        mainContent.setAlignment(Pos.TOP_CENTER);

        Label title = new Label("Gestion d'Équipe");
        title.setStyle("-fx-text-fill: white; -fx-font-size: 20px; -fx-font-weight: bold;");

        teamInfo = new Label("Équipe actuelle : " + tempTeam.size() + "/4");  // MODIFIÉ : utilise tempTeam
        teamInfo.setStyle("-fx-text-fill: #FFD700; -fx-font-size: 14px;");

        currentTeamSection = createTeamSection("Équipe actuelle (4 max)", tempTeam, true);  // MODIFIÉ : utilise tempTeam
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

        buttonContainer.getChildren().addAll(confirmButton);

        mainContent.getChildren().addAll(title, teamInfo, scrollPane, buttonContainer);

        this.mainScrollPane = scrollPane;
        return mainContent;
    }

    /**
     * Crée une section d'équipe.
     * @param sectionTitle Le titre de la section
     * @param allies La liste des alliés à afficher
     * @param isCurrentTeam true si c'est l'équipe actuelle
     * @return Le conteneur de la section
     */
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
            if (!ally.isDead()) {
                Button allyButton = createAllyButton(ally, buttonsContainer, isCurrentTeam);
                buttonsContainer.getChildren().add(allyButton);
            }
        }

        if (buttonsContainer.getChildren().isEmpty()) {
            Label emptyLabel = new Label(isCurrentTeam ? "Aucun allié dans l'équipe" : "Aucun allié disponible");
            emptyLabel.setStyle("-fx-text-fill: #888888; -fx-font-size: 12px; -fx-font-style: italic;");
            buttonsContainer.getChildren().add(emptyLabel);
        }

        section.getChildren().addAll(sectionLabel, buttonsContainer);
        return section;
    }

    /**
     * Crée un bouton pour un allié.
     * @param ally L'allié
     * @param container Le conteneur parent
     * @param isCurrentTeam true si dans l'équipe actuelle
     * @return Le bouton créé
     */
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
            if (isCurrentTeam) {
                tempTeam.remove(ally);
                System.out.println("Retiré de l'équipe : " + ally.getName());
            } else {
                if (tempTeam.size() < 4) {
                    if (!tempTeam.contains(ally)) {
                        tempTeam.add(ally);
                    }
                } else {
                    showAlert("L'équipe est complète (4 personnages maximum) !");
                    return;
                }
            }
            refreshDisplay();
        });

        return button;
    }

    /**
     * Met à jour le style d'un bouton.
     * @param button Le bouton
     * @param selected true si sélectionné
     */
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

    /**
     * Applique un style à un bouton.
     * @param button Le bouton
     * @param color La couleur de fond
     */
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

    /**
     * Récupère les alliés disponibles (non dans l'équipe).
     * @return La liste des alliés disponibles
     */
    private List<Ally> getAvailableAllies() {
        List<Ally> available = new ArrayList<>();
        for (Ally ally : allAvailableAllies) {
            if (!tempTeam.contains(ally) && !ally.isDead()) {
                available.add(ally);
            }
        }
        return available;
    }

    /**
     * Affiche une alerte.
     * @param message Le message à afficher
     */
    private void showAlert(String message) {
        Alert alert = new Alert(Alert.AlertType.WARNING);
        alert.setTitle("Attention");
        alert.setContentText(message);
        alert.showAndWait();
    }

    /**
     * Rafraîchit l'affichage du menu.
     */
    private void refreshDisplay() {
        selectedAlly = null;
        teamInfo.setText("Équipe actuelle : " + tempTeam.size() + "/4");

        if (mainScrollPane != null) {
            VBox scrollContent = new VBox(15);
            currentTeamSection = createTeamSection("Équipe actuelle (4 max)", tempTeam, true);
            availableSection = createTeamSection("Alliés disponibles", getAvailableAllies(), false);
            scrollContent.getChildren().addAll(currentTeamSection, availableSection);
            mainScrollPane.setContent(scrollContent);
        }
    }

    /**
     * Récupère l'équipe actuelle.
     * @return La liste des alliés de l'équipe
     */
    public List<Ally> getCurrentTeam() {
        return tempTeam;
    }

    /**
     * Confirme la sélection de l'équipe.
     */
    private void confirmTeam() {
        if (tempTeam.isEmpty()) {
            showAlert("L'équipe ne peut pas être vide !");
            return;
        }

        currentTeam.clear();
        currentTeam.addAll(tempTeam);

        closeMenu();

        if (onConfirm != null) {
            onConfirm.run();
        }
    }

    /**
     * Ferme le menu.
     */
    private void closeMenu() {
        if (mainContainer != null && menuOverlay != null) {
            mainContainer.getChildren().remove(menuOverlay);
        }
    }
}