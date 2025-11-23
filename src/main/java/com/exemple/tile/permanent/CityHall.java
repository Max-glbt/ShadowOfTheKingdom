package com.exemple.tile.permanent;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import com.exemple.GameMode.Village;
import com.exemple.Main;
import javafx.scene.control.Button;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.geometry.Pos;
import javafx.scene.control.Button;

/**
 * Tuile permanente représentant l'hôtel de ville.
 * Permet d'améliorer le niveau du village.
 */
public class CityHall extends PermanentTiles {
    private int lvl = 1;
    private int maxLvl = 5;
    private ArrayList<Integer> cost = new ArrayList<Integer>();
    private Village village;
    private Main main;
    private Button button;

    /**
     * Récupère le niveau actuel.
     * @return Le niveau
     */
    public int getLvl() {
        return lvl;
    }

    /**
     * Récupère le niveau maximum.
     * @return Le niveau maximum
     */
    public int getMaxLvl() {
        return maxLvl;
    }

    /**
     * Récupère le coût d'amélioration.
     * @return Le coût
     */
    public ArrayList<Integer> getCost() {
        return cost;
    }

    /**
     * Définit le village associé.
     * @param village Le village
     */
    public void setVillage(Village village) {
        this.village = village;
    }
    /**
     * Améliore le niveau de l'hôtel de ville.
     */
    public void lvlUp() {
        if (lvl < maxLvl) {
            if (village.getWater() >= cost.get(0) &&
                    village.getFood() >= cost.get(1) &&
                    village.getWood() >= cost.get(2) &&
                    village.getStone() >= cost.get(3)) {

                village.setWater(-cost.get(0));
                village.setFood(-cost.get(1));
                village.setWood(-cost.get(2));
                village.setStone(-cost.get(3));
                lvl++;
                if (lvl == maxLvl) {
                    main.switchToVictory();
                }
                setNewCost();
                village.setTaxes();
                button.setStyle("-fx-background-image: url('/assets/tiles/permanentTiles/cityHallN" + lvl + ".png'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;");
            }
        }
    }

    /**
     * Définit le nouveau coût après amélioration.
     */
    public void setNewCost() {
        if (lvl > 1 && lvl < 5) {
            cost.set(0, cost.get(0) + 400);
            cost.set(1, cost.get(1) + 600);
            cost.set(2, cost.get(2) + 600);
            cost.set(3, cost.get(3) + 300);
        }

    }

    /**
     * Constructeur de l'hôtel de ville.
     * @param village Le village
     * @param button Le bouton associé
     * @param main L'application principale
     */
    public CityHall(Village village, Button button, Main main) {
        cost.addAll(Arrays.asList(100, 150, 150, 100));
        imagePath = "/assets/tiles/permanentTiles/cityHallN1.png";
        this.village = village;
        this.button = button;
        this.main = main;
    }

    @Override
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

        Label label = new Label("City Hall - Level " + lvl + "/" + maxLvl);
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");

        Label costLabel = new Label(String.format(
                "Coût amélioration:\nEau: %d | Nourriture: %d\nBois: %d | Pierre: %d",
                cost.get(0), cost.get(1), cost.get(2), cost.get(3)
        ));
        costLabel.setStyle("-fx-text-fill: white; -fx-font-size: 14px;");
        costLabel.setAlignment(Pos.CENTER);

        Button upgradeButton = new Button("Améliorer");
        upgradeButton.setStyle(
                "-fx-background-color: rgba(255,215,0,0.6);" +
                        "-fx-text-fill: white;" +
                        "-fx-font-weight: bold;" +
                        "-fx-background-radius: 6;" +
                        "-fx-padding: 10 20;" +
                        "-fx-cursor: hand;" +
                        "-fx-font-size: 14px;"
        );

        upgradeButton.setOnAction(e -> {
            lvlUp();
            label.setText("City Hall - Level " + lvl + "/" + maxLvl);
            costLabel.setText(String.format(
                    "Coût amélioration:\nEau: %d | Nourriture: %d\nBois: %d | Pierre: %d",
                    cost.get(0), cost.get(1), cost.get(2), cost.get(3)
            ));
            if (lvl >= maxLvl) {
                upgradeButton.setDisable(true);
                upgradeButton.setText("Niveau Max");
            }
        });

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
        mainContent.getChildren().addAll(label, costLabel, upgradeButton, closeButton);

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
}