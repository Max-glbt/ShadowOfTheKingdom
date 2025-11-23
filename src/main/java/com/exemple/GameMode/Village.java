package com.exemple.GameMode;

import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ProgressBar;
import javafx.application.Platform;
import java.util.Timer;
import java.util.TimerTask;
import com.exemple.tile.permanent.Shop;

import java.util.ArrayList;
import java.util.Arrays;

import com.exemple.tile.*;
import com.exemple.tile.permanent.*;
import com.exemple.tile.production.*;
import com.exemple.Main;
import com.exemple.character.Ally;
import com.exemple.character.allies.*;

/**
 * Classe représentant le village du joueur.
 * Gère les ressources, les alliés, l'inventaire et le cycle des semaines.
 */
public class Village {
    private int water = 0;
    private int food = 0;
    private int wood = 0;
    private int stone = 0;
    private int gold = 100;
    private ArrayList<Integer> taxes = new ArrayList<Integer>();
    private ArrayList<Ally> allies = new ArrayList<Ally>();
    private ArrayList<Ally> alliesAvailable = new ArrayList<Ally>();
    private int week = 1;
    private ArrayList<Tile> inventory = new ArrayList<Tile>();
    private HBox inventoryMenu = new HBox(10);
    private Label inventoryCountLabel = new Label("0/12");
    private Button currentDraggedButton;
    private Tile currentDraggedTile;
    private boolean dropSuccessful = false;
    private int indexButtonMenu;
    private Main main;

    private Timer weekTimer;
    protected boolean isTimePassing = false;
    protected boolean isPaused = false;
    protected long lastTimePassingTime = 0;
    protected long pauseTime = 0;
    protected long weekStartTime = 0;
    protected static final long weekCycle = 175000;
    private boolean isLateToPay = false;
    private int numberLateToPay = 0;

    private VBox ressourceBar = new VBox(0);
    private Label waterLabel = new Label("0");
    private Label foodLabel = new Label("0");
    private Label woodLabel = new Label("0");
    private Label stoneLabel = new Label("0");
    private Label goldLabel = new Label("0");

    private Label waterTaxLabel = new Label("0");
    private Label foodTaxLabel = new Label("0");
    private Label woodTaxLabel = new Label("0");
    private Label stoneTaxLabel = new Label("0");

    // Variables to display week progress
    private Label weekLabel = new Label("Semaine : 1 | Retards de paiement : 0");
    private ProgressBar weekProgressBar = new ProgressBar(0);

    //getter

    public ArrayList<Ally> getAvailableAllies() {
        ArrayList<Ally> available = new ArrayList<>();
        for (Ally ally : alliesAvailable) {
            if (!ally.isDead()) {
                available.add(ally);
            }
        }
        return available;
    }

    public int getWater() {
        return water;
    }

    public int getFood() {
        return food;
    }

    public int getWood() {
        return wood;
    }

    public int getStone() {
        return stone;
    }

    public int getGold() {
        return gold;
    }

    public Label getGoldLabel() {
        return goldLabel;
    }

    public int getWeek() {
        return week;
    }

    public ArrayList<Integer> getTaxes() {
        return taxes;
    }

    public ArrayList<Tile> getInventory() {
        return inventory;
    }

    public HBox getInventoryMenu() {
        return inventoryMenu;
    }

    public Label getInventoryCountLabel() {
        return inventoryCountLabel;
    }

    private void updateInventoryCount() {
        Platform.runLater(() -> {
            inventoryCountLabel.setText(inventory.size() + "/12");
            if (inventory.size() == 12) {
                inventoryCountLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: red; -fx-font-weight: bold;");
            } else {
                inventoryCountLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white; -fx-font-weight: bold;");
            }
        });
    }

    public VBox getRessourceBar() {
        return ressourceBar;
    }

    public ArrayList<Ally> getAllies() {
        return allies;
    }

    public ArrayList<Ally> getLivingAllies() {
        ArrayList<Ally> livingAllies = new ArrayList<>();
        for (Ally ally : allies) {
            if (!ally.isDead()) {
                livingAllies.add(ally);
            }
        }
        return livingAllies;
    }


    public void addAvailableAlly(Ally ally) {
        if (!alliesAvailable.contains(ally)) {
            alliesAvailable.add(ally);
        }
    }

    public void removeAllyFromTeam(Ally ally) {
        if (allies.remove(ally)) {
        }
    }
// end of getter

    //start setter
    public void addAllyToTeam(Ally ally) {
        if (!allies.contains(ally) && allies.size() < 4 && !ally.isDead()) {
            allies.add(ally);
        }
    }

    public void setWater(int water) {
        this.water += water;
        Platform.runLater(() -> waterLabel.setText(String.valueOf(this.water)));
    }

    public void setFood(int food) {
        this.food += food;
        Platform.runLater(() -> foodLabel.setText(String.valueOf(this.food)));
    }

    public void setWood(int wood) {
        this.wood += wood;
        Platform.runLater(() -> woodLabel.setText(String.valueOf(this.wood)));
    }

    public void setStone(int stone) {
        this.stone += stone;
        Platform.runLater(() -> stoneLabel.setText(String.valueOf(this.stone)));
    }

    public void setGold(int gold) {
        this.gold += gold;
        Platform.runLater(() -> goldLabel.setText(String.valueOf(this.gold)));
    }

    public void setGoldLabel(Label goldLabel) {
        this.goldLabel = goldLabel;
        if (goldLabel != null) {
            goldLabel.setText("Or : " + this.gold);
        }
    }

    public void setTaxes(){
        taxes.set(0, taxes.get(0) + 50);
        taxes.set(1, taxes.get(1) + 75);
        taxes.set(2, taxes.get(2) + 75);
        taxes.set(3, taxes.get(3) + 50);

        Platform.runLater(() -> {
            waterTaxLabel.setText("-" + taxes.get(0));
            foodTaxLabel.setText("-" + taxes.get(1));
            woodTaxLabel.setText("-" + taxes.get(2));
            stoneTaxLabel.setText("-" + taxes.get(3));
        });
    }

    public void addInventory(Tile tile) {
        if (inventory.size() >= 12) {
            return;
        }
        inventory.add(tile);
        setInventory(tile);
        updateInventoryCount();
    }

    public void addAlly(Ally ally) {
        allies.add(ally);
        if (!alliesAvailable.contains(ally)) {
            alliesAvailable.add(ally);
        }
    }

    public void removeInventory(Tile tile) {
        inventory.remove(tile);
        updateInventoryCount();
    }

    public void initInventory() {
        inventoryMenu.setPadding(new Insets(10));
        inventoryMenu.setStyle("-fx-background-color: #404040; -fx-border-color: gold; -fx-border-width: 2;");
        inventoryMenu.setPrefHeight(100);
        inventoryMenu.setMaxHeight(100);
        inventoryMenu.setFillHeight(false);

        inventoryCountLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white; -fx-font-weight: bold;");
        StackPane.setAlignment(inventoryCountLabel, javafx.geometry.Pos.BOTTOM_RIGHT);
        StackPane.setMargin(inventoryCountLabel, new Insets(0, 10, 5, 0));
    }

    public void notifyDropSuccess() {
        dropSuccessful = true;
    }

    public void setInventory(Tile tile){
        String name = tile.getName();
        Button tileButton = new Button();
        tileButton.setMinSize(80, 80);
        tileButton.setStyle("-fx-background-image: url('" + tile.getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;");

        tileButton.setOnDragDetected(event -> {
            currentDraggedButton = tileButton;
            currentDraggedTile = tile;
            Dragboard db = tileButton.startDragAndDrop(TransferMode.ANY);
            ClipboardContent content = new ClipboardContent();
            content.putString(name);
            db.setContent(content);

            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            WritableImage snapshot = tileButton.snapshot(params, null);
            db.setDragView(snapshot, snapshot.getWidth()/2, snapshot.getHeight()/2);

            tileButton.setOpacity(0.3);
            event.consume();
        });

        tileButton.setOnDragDone(event -> {
            if (currentDraggedButton != null && !dropSuccessful) {
                currentDraggedButton.setOpacity(1.0);
            } else if (dropSuccessful) {
                inventoryMenu.getChildren().remove(currentDraggedButton);
                removeInventory(currentDraggedTile);
                System.out.println(inventory);
            }
            currentDraggedButton = null;
            dropSuccessful = false;
            event.consume();
        });
        inventoryMenu.getChildren().add(tileButton);
    }

    public void refreshInventoryMenu() {
        inventoryMenu.getChildren().clear();
        for (Tile tile : inventory) {
            setInventory(tile);
        }
    }

    /**
     * Constructeur du village.
     * @param main L'application principale
     */
    public Village(Main main){
        this.main = main;
        taxes.addAll(Arrays.asList(100,150,150,0));
        initInventory();
        initRessourceBar();
        Platform.runLater(() -> waterLabel.setText(String.valueOf(this.water)));
        Platform.runLater(() -> foodLabel.setText(String.valueOf(this.food)));
        Platform.runLater(() -> woodLabel.setText(String.valueOf(this.wood)));
        Platform.runLater(() -> stoneLabel.setText(String.valueOf(this.stone)));
        Platform.runLater(() -> goldLabel.setText(String.valueOf(this.gold)));
        addAlly(new Paladin(1));
        addAlly(new Healer(1));
        addInventory(new Well());
        addInventory(new Well());
        addInventory(new Mine());
        addInventory(new Forest());
        addInventory(new WheatField());
    }

    /**
     * Initialise la barre de ressources.
     */
    public void initRessourceBar(){
        ressourceBar.setPadding(new Insets(5));
        ressourceBar.setStyle("-fx-background-color: #404040; -fx-border-color: gold; -fx-border-width: 2;");
        ressourceBar.setPrefHeight(60);
        ressourceBar.setMaxHeight(60);

        HBox statsContainer = new HBox(20);
        statsContainer.setMaxWidth(Double.MAX_VALUE);

        waterLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;  -fx-font-weight: bold;");
        foodLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;  -fx-font-weight: bold;");
        woodLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;  -fx-font-weight: bold;");
        stoneLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;  -fx-font-weight: bold;");
        goldLabel.setStyle("-fx-font-size: 14px; -fx-text-fill: white;  -fx-font-weight: bold;");

        waterTaxLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: red;  -fx-font-weight: bold; -fx-padding: -8 0 0 20;");
        foodTaxLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: red;  -fx-font-weight: bold; -fx-padding: -8 0 0 20;");
        woodTaxLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: red;  -fx-font-weight: bold; -fx-padding: -8 0 0 20;");
        stoneTaxLabel.setStyle("-fx-font-size: 10px; -fx-text-fill: red;  -fx-font-weight: bold; -fx-padding: -8 0 0 20;");

        waterTaxLabel.setText("-" + taxes.get(0));
        foodTaxLabel.setText("-" + taxes.get(1));
        woodTaxLabel.setText("-" + taxes.get(2));
        stoneTaxLabel.setText("-" + taxes.get(3));

        VBox waterContainer = new VBox(0);
        waterContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox waterBox = new HBox(5);
        waterBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView waterIcon = new ImageView(new Image("/assets/ressources/water_drop.png"));
        waterIcon.setFitWidth(30);
        waterIcon.setFitHeight(30);
        waterBox.getChildren().addAll(waterIcon, waterLabel);
        waterContainer.getChildren().addAll(waterBox, waterTaxLabel);

        // Food
        VBox foodContainer = new VBox(0);
        foodContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox foodBox = new HBox(5);
        foodBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView foodIcon = new ImageView(new Image("/assets/ressources/wheat.png"));
        foodIcon.setFitWidth(30);
        foodIcon.setFitHeight(30);
        foodBox.getChildren().addAll(foodIcon, foodLabel);
        foodContainer.getChildren().addAll(foodBox, foodTaxLabel);

        // Wood
        VBox woodContainer = new VBox(0);
        woodContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox woodBox = new HBox(5);
        woodBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView woodIcon = new ImageView(new Image("/assets/ressources/wood_log.png"));
        woodIcon.setFitWidth(30);
        woodIcon.setFitHeight(30);
        woodBox.getChildren().addAll(woodIcon, woodLabel);
        woodContainer.getChildren().addAll(woodBox, woodTaxLabel);

        // Stone
        VBox stoneContainer = new VBox(0);
        stoneContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox stoneBox = new HBox(5);
        stoneBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView stoneIcon = new ImageView(new Image("/assets/ressources/stone.png"));
        stoneIcon.setFitWidth(30);
        stoneIcon.setFitHeight(30);
        stoneBox.getChildren().addAll(stoneIcon, stoneLabel);
        stoneContainer.getChildren().addAll(stoneBox, stoneTaxLabel);

        // Gold (pas de taxe)
        VBox goldContainer = new VBox(2);
        goldContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox goldBox = new HBox(5);
        goldBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView goldIcon = new ImageView(new Image("/assets/ressources/gold.png"));
        goldIcon.setFitWidth(30);
        goldIcon.setFitHeight(30);
        goldBox.getChildren().addAll(goldIcon, goldLabel);
        goldContainer.getChildren().add(goldBox);

        HBox.setHgrow(waterContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(foodContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(woodContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(stoneContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(goldContainer, javafx.scene.layout.Priority.ALWAYS);

        statsContainer.getChildren().addAll(waterContainer, foodContainer, woodContainer, stoneContainer, goldContainer);
        ressourceBar.getChildren().add(statsContainer);

        // Week info
        weekLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: white; -fx-font-weight: bold; -fx-padding : 10 0 0 0;");
        weekLabel.setMaxWidth(Double.MAX_VALUE);
        weekLabel.setAlignment(javafx.geometry.Pos.CENTER);
        weekProgressBar.setMinWidth(150);
        weekProgressBar.setPrefWidth(200);
        weekProgressBar.setMaxWidth(Double.MAX_VALUE);
        weekProgressBar.setMinHeight(10);
        weekProgressBar.setPrefHeight(10);
        weekProgressBar.setStyle("-fx-accent: gold; -fx-control-inner-background: #404040;");
        ressourceBar.getChildren().addAll(weekLabel, weekProgressBar);
    }

    /**
     * Consomme des ressources.
     * @param ressources Liste des ressources à consommer
     */
    public void consumeRessources(ArrayList<Integer> ressources){
        if (ressources.size() >= 4) {
            setWater(-ressources.get(0));
            setFood(-ressources.get(1));
            setWood(-ressources.get(2));
            setStone(-ressources.get(3));
        } else {
            System.err.println("Erreur: La liste des ressources doit contenir au moins 4 éléments. Taille actuelle: " + ressources.size());
        }
    }

    /**
     * Démarre le cycle d'une semaine.
     */
    public void startWeek(){
        if (!isTimePassing || isPaused) {
            if (weekTimer != null) {
                weekTimer.cancel();
            }
            isTimePassing = true;

            long delay = weekCycle;
            if (isPaused && pauseTime > 0 && weekStartTime > 0) {
                long elapsed = pauseTime - weekStartTime;
                delay = Math.max(0, weekCycle - elapsed);
                weekStartTime = System.currentTimeMillis() - elapsed;
            } else {
                weekStartTime = System.currentTimeMillis();
            }

            isPaused = false;
            pauseTime = 0;

            weekTimer = new Timer();
            weekTimer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    long elapsed = System.currentTimeMillis() - weekStartTime;
                    double progress = Math.min(1.0, (double) elapsed / weekCycle);
                    Platform.runLater(() -> weekProgressBar.setProgress(progress));
                }
            }, 0, 10);
            weekTimer.schedule(new TimerTask() {
                @Override
                public void run() {
                    endWeek();
                }
            }, delay);
        }
    }

    /**
     * Termine la semaine et déclenche le paiement des taxes.
     */
    public void endWeek(){
        if (weekTimer != null) {
            weekTimer.cancel();
            weekTimer = null;
        }
        isTimePassing = false;
        week ++;
        payTaxes();
        Platform.runLater(() -> {
            weekLabel.setText("Semaine : " + week + " | Retards de paiement : " + numberLateToPay);
            weekProgressBar.setProgress(0);
        });
        if (numberLateToPay >= 3){
            Platform.runLater(() -> main.switchToDefeat());
        } else {
            Platform.runLater(() -> main.switchToFight());
        }
    }

    /**
     * Met en pause le timer de la semaine.
     */
    public void pauseWeekTimer() {
        if (isTimePassing && !isPaused) {
            isPaused = true;
            pauseTime = System.currentTimeMillis();
            if (weekTimer != null) {
                weekTimer.cancel();
                weekTimer = null;
            }
        }
    }

    /**
     * Paie les taxes hebdomadaires.
     */
    public void payTaxes(){
        if (water - taxes.get(0) < 0){
            water = 0;
            isLateToPay = true;
        } else {
            setWater(-taxes.get(0));
        }
        if (food - taxes.get(1) < 0){
            food = 0;
            isLateToPay = true;
        } else {
            setFood(-taxes.get(1));
        }
        if (wood - taxes.get(2) < 0){
            wood = 0;
            isLateToPay = true;
        } else {
            setWood(-taxes.get(2));
        }
        if (stone - taxes.get(3) < 0){
            stone = 0;
            isLateToPay = true;
        } else {
            setStone(-taxes.get(3));
        }
        if (isLateToPay){
            numberLateToPay ++;
            isLateToPay = false;
        }
    }
}