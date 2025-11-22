package com.exemple.tile.permanent;

import com.exemple.tile.*;
import com.exemple.character.allies.*;
import com.exemple.character.Ally;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.paint.ImagePattern;
import javafx.scene.paint.Color;
import javafx.geometry.Pos;
import com.exemple.GameMode.Village;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class Tavern extends PermanentTiles {
    private List<Class<? extends Ally>> tousLesPersonnages;
    private List<Ally> personnagesActuels;
    private HBox boutonsContainer;
    private Village village;
    private Random random;
    private Label goldLabel;
    private int lastRefreshWeek = -1;

    public Tavern() {
        super();
        imagePath = "/assets/tiles/permanentTiles/tavern.png";
        random = new Random();

        tousLesPersonnages = Arrays.asList(
                Paladin.class,
                Warrior.class,
                Healer.class,
                Mage.class
        );

        personnagesActuels = new ArrayList<>();
    }

    public void setVillage(Village village) {
        this.village = village;
    }

    private void verifierEtRafraichirSiNouvelleSemai() {
        if (village == null) return;

        int semaineActuelle = village.getWeek();

        if (lastRefreshWeek == -1 && personnagesActuels.isEmpty()) {
            System.out.println("Premier chargement de la taverne...");
            personnagesActuels = randomPersonnages();
            lastRefreshWeek = semaineActuelle;
            System.out.println("Taverne initialisée pour la semaine " + semaineActuelle);
        } else if (semaineActuelle > lastRefreshWeek) {
            System.out.println("Nouvelle semaine détectée ! Rafraîchissement de la taverne...");
            System.out.println("   Ancienne semaine: " + lastRefreshWeek + " → Nouvelle: " + semaineActuelle);
            personnagesActuels = randomPersonnages();
            lastRefreshWeek = semaineActuelle;
            System.out.println("Taverne rafraîchie pour la semaine " + semaineActuelle);
        } else {
            System.out.println("Même semaine (" + semaineActuelle + "), personnages conservés");
        }
    }

    public void refreshPerso() {
        personnagesActuels = randomPersonnages();
        if (village != null) {
            lastRefreshWeek = village.getWeek();
        }
        afficherPersonnages();
    }

    public List<Ally> randomPersonnages() {
        List<Ally> personnages = new ArrayList<>();
        List<Class<? extends Ally>> copie = new ArrayList<>(tousLesPersonnages);
        Collections.shuffle(copie);

        // Générer toujours 3 personnages
        for (int i = 0; i < 3 && i < copie.size(); i++) {
            try {
                // Déterminer le niveau : entre 1 et (niveauEnnemi - 4)
                int level = 1;
                if (village != null) {
                    int enemyLevel = village.getWeek();
                    int maxLevel = Math.max(1, enemyLevel - 4); // Min 1
                    level = random.nextInt(maxLevel) + 1;
                } else {
                    level = random.nextInt(3) + 1;
                }

                Ally personnage = copie.get(i).getDeclaredConstructor(int.class).newInstance(level);
                personnages.add(personnage);
                System.out.println("Personnage créé : " + personnage.getName() + " (Level " + level + ")");
            } catch (Exception e) {
                System.err.println("Erreur lors de la création du personnage : " + e.getMessage());
                e.printStackTrace();
            }
        }
        return personnages;
    }

    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        StackPane overlay = new StackPane();

        Rectangle darkBackground = new Rectangle(2000, 2000);
        darkBackground.setFill(Color.rgb(0, 0, 0, 0.7));

        Image image = new Image(getClass().getResource("/assets/TavernBackground.png").toExternalForm());

        Rectangle menuBackground = new Rectangle(500, 450);
        menuBackground.setArcWidth(20);
        menuBackground.setArcHeight(20);
        menuBackground.setFill(new ImagePattern(image));
        menuBackground.setStrokeWidth(2);

        Label titre = new Label("TAVERN");
        titre.setStyle("-fx-font-size: 24px; -fx-font-weight: bold; -fx-text-fill: white;");

        boutonsContainer = new HBox(20);
        boutonsContainer.setAlignment(Pos.CENTER);

        goldLabel = new Label("Or : " + (village != null ? village.getGold() : 0));
        goldLabel.setStyle("-fx-text-fill: yellow; -fx-font-size: 18px; -fx-font-weight: bold;");

        verifierEtRafraichirSiNouvelleSemai();
        afficherPersonnages();

        Button rerollButton = new Button("Reroll (10 gold)");
        rerollButton.setStyle("-fx-background-color: #878A37; -fx-text-fill: black; -fx-font-size: 16px; -fx-font-weight: bold; -fx-padding: 10 20; -fx-background-radius: 10;");

        rerollButton.setOnAction(e -> {
            if (village == null) return;

            if (village.getGold() >= 10) {
                village.setGold(-10);
                personnagesActuels = randomPersonnages();
                lastRefreshWeek = village.getWeek();
                afficherPersonnages();
                goldLabel.setText("Or : " + village.getGold());
            } else {
                rerollButton.setStyle("-fx-background-color: #3D1C1C;"+
                        "-fx-text-fill: white;"+
                        "-fx-font-size: 16px;"+
                        "-fx-font-weight: bold;"+
                        "-fx-padding: 10 20;"+
                        "-fx-background-radius: 10;");
            }
        });

        Button closeButton = new Button("✕");
        closeButton.setStyle(
                "-fx-background-color: #8B0000;" +
                        "-fx-text-fill: white;" +
                        "-fx-font-size: 20px;" +
                        "-fx-font-weight: bold;" +
                        "-fx-padding: 5 15;" +
                        "-fx-background-radius: 10;"
        );
        closeButton.setOnAction(e -> {
            overlay.setVisible(false);
            overlay.setManaged(false);
        });

        HBox bottomRow = new HBox(20);
        bottomRow.setAlignment(Pos.CENTER);
        bottomRow.getChildren().addAll(closeButton, goldLabel);

        VBox contenu = new VBox(20);
        contenu.setAlignment(Pos.CENTER);
        contenu.getChildren().addAll(titre, boutonsContainer, rerollButton, bottomRow);

        StackPane menuContainer = new StackPane();
        menuContainer.getChildren().addAll(menuBackground, contenu);

        overlay.getChildren().addAll(darkBackground, menuContainer);
        overlay.setAlignment(Pos.CENTER);

        return overlay;
    }

    private void afficherPersonnages() {
        boutonsContainer.getChildren().clear();

        for (Ally personnage : personnagesActuels) {
            Button button = creerBoutonPersonnage(personnage);
            boutonsContainer.getChildren().add(button);
        }
    }

    private Button creerBoutonPersonnage(Ally personnage) {
        VBox buttonContent = new VBox(5);
        buttonContent.setAlignment(Pos.CENTER);

        ImageView imageView = new ImageView();
        if (personnage.getSprite() != null) {
            imageView.setImage(personnage.getSprite());
        }
        imageView.setFitWidth(80);
        imageView.setFitHeight(80);
        imageView.setPreserveRatio(true);

        Label nom = new Label(personnage.getClass().getSimpleName());
        nom.setStyle("-fx-text-fill: white; -fx-font-weight: bold;");

        Label stats = new Label("HP: " + personnage.getHp() + " | ATK: " + personnage.getAttack()+ " | LVL: " + personnage.getLevel());
        stats.setStyle("-fx-text-fill: lightgray; -fx-font-size: 10px;");

        int prix = personnage.getPrice();
        Label priceLabel = new Label(prix + " gold");
        priceLabel.setStyle("-fx-text-fill: yellow; -fx-font-size: 12px; -fx-font-weight: bold;");

        buttonContent.getChildren().addAll(imageView, nom, stats, priceLabel);

        Button button = new Button();
        button.setGraphic(buttonContent);

        boolean canAfford = village != null && village.getGold() >= prix;

        if (canAfford) {
            button.setStyle(
                    "-fx-background-color: rgba(255,255,255,0.3);" +
                            "-fx-background-radius: 15;" +
                            "-fx-padding: 15;" +
                            "-fx-border-color: white;" +
                            "-fx-border-width: 2;" +
                            "-fx-border-radius: 15;"
            );
        } else {
            button.setStyle(
                    "-fx-background-color: rgba(100,100,100,0.3);" +
                            "-fx-background-radius: 15;" +
                            "-fx-padding: 15;" +
                            "-fx-border-color: #555555;" +
                            "-fx-border-width: 2;" +
                            "-fx-border-radius: 15;" +
                            "-fx-opacity: 0.6;"
            );
        }

        button.setOnAction(e -> {
            if (village != null && village.getGold() >= prix) {
                village.setGold(-prix);
                goldLabel.setText("Or : " + village.getGold());

                village.addAvailableAlly(personnage);

                System.out.println(personnage.getClass().getSimpleName() + " acheté pour " + prix + " gold!");
                System.out.println("Ajouté à la liste des alliés disponibles");

                personnagesActuels.remove(personnage);
                afficherPersonnages();
            } else {
                System.out.println("Pas assez d'or pour acheter " + personnage.getClass().getSimpleName());
            }
        });

        return button;
    }
}