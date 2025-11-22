package com.exemple.GameMode;

import javafx.scene.Scene;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.geometry.Pos;
import com.exemple.GameMode.*;
import com.exemple.Main;
import com.exemple.tile.Tile;
import com.exemple.tile.production.*;
import com.exemple.character.Ally;
import java.util.Random;
import java.util.ArrayList;
import com.exemple.GameMode.Village;

/**
 * Classe représentant la scène de victoire.
 * Affiche les récompenses et permet de retourner au mode gestion.
 */
public class VictoryScene {

    private Main mainApp;
    private Scene scene;
    private ArrayList<Tile> rewardTiles;

    /**
     * Constructeur de la scène de victoire.
     * @param mainApp L'application principale
     */
    public VictoryScene(Main mainApp) {
        this.mainApp = mainApp;
    }

    /**
     * Construit la scène de victoire.
     */
    public void buildScene() {
        StackPane root = new StackPane();
        resetStatsAllies();
        addExperienceAllies();

        // Fond noir
        Rectangle bg = new Rectangle(1280, 720);
        bg.setFill(Color.BLACK);

        // Texte de victoire
        Text victoryText = new Text("VICTOIRE !");
        victoryText.setFont(Font.font("Arial", FontWeight.BOLD, 72));
        victoryText.setFill(Color.GOLD);
        victoryText.setTranslateY(-250);
        generateRandomRewards();

        // Texte des récompenses
        Text rewardsText = new Text("Récompenses obtenues :");
        rewardsText.setFont(Font.font("Arial", FontWeight.NORMAL, 30));
        rewardsText.setFill(Color.WHITE);
        rewardsText.setTranslateY(-100);

        // Afficher les tuiles récompenses
        HBox tilesContainer = new HBox(20);
        tilesContainer.setAlignment(Pos.CENTER);
        tilesContainer.setTranslateY(50);

        //gold gagné
        Text goldText = new Text();
        goldText.setText("Or gagné : 100");
        goldText.setFont(Font.font("Arial", FontWeight.NORMAL, 30));
        goldText.setFill(Color.WHITE);
        goldText.setTranslateY(150);

        for (Tile tile : rewardTiles) {
            ImageView tileImage = new ImageView(new Image(tile.getImagePath()));
            tileImage.setFitWidth(100);
            tileImage.setFitHeight(100);
            tileImage.setPreserveRatio(true);
            tilesContainer.getChildren().add(tileImage);
        }

        // Bouton retour
        Button returnButton = new Button("Retour à la Gestion");
        returnButton.setPrefWidth(300);
        returnButton.setPrefHeight(50);
        returnButton.setStyle("-fx-font-size: 18px; -fx-background-color: #006400; -fx-text-fill: white;");
        returnButton.setTranslateY(250);
        returnButton.setOnAction(e -> {
            addRewardsToInventory();
            mainApp.switchToGestion();
        });

        root.getChildren().addAll(bg, victoryText, rewardsText, tilesContainer, returnButton, goldText);
        scene = new Scene(root, 1280, 720);
    }

    /**
     * Génère des récompenses aléatoires.
     */
    private void generateRandomRewards() {
        rewardTiles = new ArrayList<>();
        Random random = new Random();

        int numberOfTiles = 2 + random.nextInt(3);

        Tile[] possibleTiles = {
            new Forest(),
            new Mine(),
            new Well(),
            new WheatField(),
            new TrainingGround()
        };

        for (int i = 0; i < numberOfTiles; i++) {
            int randomIndex = random.nextInt(possibleTiles.length);
            Tile selectedTile = possibleTiles[randomIndex];

            try {
                Tile newTile = selectedTile.getClass().getDeclaredConstructor().newInstance();
                rewardTiles.add(newTile);
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    /**
     * Réinitialise les statistiques des alliés.
     */
    private void resetStatsAllies(){
        System.out.println("=== RESET STATS DEBUG ===");
        for (int i = 0; i < mainApp.getGame().getVillage().getAllies().size(); i++) {
            Ally ally = mainApp.getGame().getVillage().getAllies().get(i);
            System.out.println("Avant reset - " + ally.getName() + ": HP=" + ally.getHp() + "/" + ally.getHpMax() + " Mana=" + ally.getMana() + "/" + ally.getManaMax());
            ally.resetStats();
            System.out.println("Après reset - " + ally.getName() + ": HP=" + ally.getHp() + "/" + ally.getHpMax() + " Mana=" + ally.getMana() + "/" + ally.getManaMax());
        }
        System.out.println("=== FIN RESET ===");
    }

    /**
     * Ajoute de l'expérience aux alliés.
     */
    private void addExperienceAllies(){
        for (int i = 0; i < mainApp.getGame().getVillage().getAllies().size(); i++) {
            mainApp.getGame().getVillage().getAllies().get(i).setExp(70);
        }
    }

    /**
     * Ajoute les récompenses à l'inventaire.
     */
    private void addRewardsToInventory() {
        Village village = mainApp.getGame().getVillage();
        if (village != null) {
            for (Tile tile : rewardTiles) {
                village.addInventory(tile);
            }
            System.out.println("Récompenses ajoutées : " + rewardTiles.size() + " tuiles");
        }
        village.setGold(village.getGold() + 100);
    }

    /**
     * Récupère la scène.
     * @return La scène de victoire
     */
    public Scene getScene() {
        buildScene();
        return scene;
    }
}
