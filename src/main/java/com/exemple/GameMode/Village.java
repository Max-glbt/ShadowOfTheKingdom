package com.exemple.GameMode;

// Import needed for drag and drop
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.layout.HBox;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.Label;
import javafx.scene.image.ImageView;
import javafx.scene.image.Image;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.application.Platform;
import java.util.Timer;
import java.util.TimerTask;
import com.exemple.tile.permanent.shop;

import java.util.ArrayList;
import java.util.Arrays;

import com.exemple.tile.*;
import com.exemple.tile.permanent.*;
import com.exemple.tile.production.*;
import com.exemple.Main;
import com.exemple.character.Ally;

public class Village {
    private int water = 10000;
    private int food = 10000;
    private int wood = 10000;
    private int stone = 10000;
    private int gold = 10000;
    private ArrayList<Integer> taxes = new ArrayList<Integer>();
    private ArrayList<Ally> allies = new ArrayList<Ally>();
    private int week;
    private ArrayList<Tile> inventory = new ArrayList<Tile>();
    private ScrollPane inventoryScrollPane = new ScrollPane();
    private FlowPane inventoryMenu = new FlowPane(10, 10);
    private Button currentDraggedButton;
    private Tile currentDraggedTile;
    private boolean dropSuccessful = false;
    private int indexButtonMenu;
    private Main main;

    // Variables to manage week system
    private Timer weekTimer;
    protected boolean isTimePassing = false;
    protected boolean isPaused = false;
    protected long lastTimePassingTime = 0;
    protected long pauseTime = 0;
    protected long weekStartTime = 0;
    protected static final long weekCycle = 100000;
    private boolean isLateToPay = false;
    private int numberLateToPay = 0;

    // Variables to display ressources
    private VBox ressourceBar = new VBox(10);
    private Label waterLabel = new Label("0");
    private Label foodLabel = new Label("0");
    private Label woodLabel = new Label("0");
    private Label stoneLabel = new Label("0");
    private Label goldLabel = new Label("0");

    // Variables to display taxes
    private Label waterTaxLabel = new Label("0");
    private Label foodTaxLabel = new Label("0");
    private Label woodTaxLabel = new Label("0");
    private Label stoneTaxLabel = new Label("0");

    // --- Getters ---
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

    public ScrollPane getInventoryMenu() {
        return inventoryScrollPane;
    }

    public VBox getRessourceBar() {
        return ressourceBar;
    }

    public ArrayList<Ally> getAllies() {
        return allies;
    }

    // --- End getters ---

    // --- Setters ---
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

        // Mettre à jour l'affichage des taxes
        Platform.runLater(() -> {
            waterTaxLabel.setText("-" + taxes.get(0));
            foodTaxLabel.setText("-" + taxes.get(1));
            woodTaxLabel.setText("-" + taxes.get(2));
            stoneTaxLabel.setText("-" + taxes.get(3));
        });
    }

    // --- End Setters ---

    public void addInventory(Tile tile) {
        inventory.add(tile);
        setInventory(tile);
    }

    public void addAlly(Ally ally) {
        allies.add(ally);
        System.out.println("Allié recruté : " + ally.getClass().getSimpleName());
    }

    public void removeInventory(Tile tile) {
        inventory.remove(tile);
        refreshInventoryDisplay(); // ← AJOUTÉ : Rafraîchir l'affichage après suppression
    }

    public void initInventory() {
        inventoryMenu.setPadding(new Insets(10));
        inventoryMenu.setStyle("-fx-background-color: #dddddd;");
        inventoryMenu.setPrefWrapLength(400);
        inventoryScrollPane.setContent(inventoryMenu);
        inventoryScrollPane.setPrefHeight(100);
        inventoryScrollPane.setHbarPolicy(ScrollPane.ScrollBarPolicy.NEVER);
        inventoryScrollPane.setVbarPolicy(ScrollPane.ScrollBarPolicy.AS_NEEDED);
        inventoryScrollPane.setFitToWidth(true);
    }

    public void notifyDropSuccess() {
        dropSuccessful = true;
    }

    public void setInventory(Tile tile){
        String name = tile.getName();
        Button tileButton = new Button();
        tileButton.setMinSize(80, 80);
        tileButton.setStyle("-fx-background-image: url('" + tile.getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1;");

        // Drag détecté
        tileButton.setOnDragDetected(event -> {
            currentDraggedButton = tileButton;
            currentDraggedTile = tile;
            Dragboard db = tileButton.startDragAndDrop(TransferMode.ANY);
            ClipboardContent content = new ClipboardContent();
            content.putString(name);
            db.setContent(content);

            // Créer une image du bouton pour le drag
            SnapshotParameters params = new SnapshotParameters();
            params.setFill(Color.TRANSPARENT);
            WritableImage snapshot = tileButton.snapshot(params, null);
            db.setDragView(snapshot, snapshot.getWidth()/2, snapshot.getHeight()/2);
            indexButtonMenu = inventoryMenu.getChildren().indexOf(tileButton);
            inventoryMenu.getChildren().remove(tileButton);
            event.consume();
        });

        tileButton.setOnDragDone(event -> {
            if (currentDraggedButton != null && !dropSuccessful) {
                inventoryMenu.getChildren().add(indexButtonMenu, currentDraggedButton);
                removeInventory(currentDraggedTile);
            }
            currentDraggedButton = null;
            dropSuccessful = false;
            event.consume();
        });
        inventoryMenu.getChildren().add(tileButton);
    }

    // ← NOUVELLE MÉTHODE : Rafraîchir l'affichage de l'inventaire
    public void refreshInventoryDisplay() {
        Platform.runLater(() -> {
            // Vider le menu actuel
            inventoryMenu.getChildren().clear();

            // Recréer tous les boutons à partir de l'inventaire
            for (Tile tile : inventory) {
                String name = tile.getName();
                Button tileButton = new Button();
                tileButton.setMinSize(80, 80);
                tileButton.setStyle("-fx-background-image: url('" + tile.getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1;");

                // Drag détecté
                tileButton.setOnDragDetected(event -> {
                    currentDraggedButton = tileButton;
                    currentDraggedTile = tile;
                    Dragboard db = tileButton.startDragAndDrop(TransferMode.ANY);
                    ClipboardContent content = new ClipboardContent();
                    content.putString(name);
                    db.setContent(content);

                    // Créer une image du bouton pour le drag
                    SnapshotParameters params = new SnapshotParameters();
                    params.setFill(Color.TRANSPARENT);
                    WritableImage snapshot = tileButton.snapshot(params, null);
                    db.setDragView(snapshot, snapshot.getWidth()/2, snapshot.getHeight()/2);
                    indexButtonMenu = inventoryMenu.getChildren().indexOf(tileButton);
                    inventoryMenu.getChildren().remove(tileButton);
                    event.consume();
                });

                tileButton.setOnDragDone(event -> {
                    if (currentDraggedButton != null && !dropSuccessful) {
                        inventoryMenu.getChildren().add(indexButtonMenu, currentDraggedButton);
                        removeInventory(currentDraggedTile);
                    }
                    currentDraggedButton = null;
                    dropSuccessful = false;
                    event.consume();
                });

                inventoryMenu.getChildren().add(tileButton);
            }
        });
    }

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
        addInventory(new Well());
        addInventory(new Mine());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
        addInventory(new Forest());
    }

    public void initRessourceBar(){
        ressourceBar.setPadding(new Insets(10));
        ressourceBar.setStyle("-fx-background-color: #dddddd;");
        ressourceBar.setPrefHeight(80);

        HBox statsContainer = new HBox(50);
        statsContainer.setMaxWidth(Double.MAX_VALUE);

        waterLabel.setStyle("-fx-font-size: 18px;");
        foodLabel.setStyle("-fx-font-size: 18px;");
        woodLabel.setStyle("-fx-font-size: 18px;");
        stoneLabel.setStyle("-fx-font-size: 18px;");
        goldLabel.setStyle("-fx-font-size: 18px;");

        // Style des taxes (plus petit et rouge)
        waterTaxLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: red;");
        foodTaxLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: red;");
        woodTaxLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: red;");
        stoneTaxLabel.setStyle("-fx-font-size: 12px; -fx-text-fill: red;");

        // Initialiser les valeurs des taxes
        waterTaxLabel.setText("-" + taxes.get(0));
        foodTaxLabel.setText("-" + taxes.get(1));
        woodTaxLabel.setText("-" + taxes.get(2));
        stoneTaxLabel.setText("-" + taxes.get(3));

        // Water
        VBox waterContainer = new VBox(5);
        waterContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox waterBox = new HBox(10);
        waterBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView waterIcon = new ImageView(new Image("/assets/ressources/water_drop.png"));
        waterIcon.setFitWidth(50);
        waterIcon.setFitHeight(50);
        waterBox.getChildren().addAll(waterIcon, waterLabel);
        waterContainer.getChildren().addAll(waterBox, waterTaxLabel);

        // Food
        VBox foodContainer = new VBox(5);
        foodContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox foodBox = new HBox(10);
        foodBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView foodIcon = new ImageView(new Image("/assets/ressources/wheat.png"));
        foodIcon.setFitWidth(50);
        foodIcon.setFitHeight(50);
        foodBox.getChildren().addAll(foodIcon, foodLabel);
        foodContainer.getChildren().addAll(foodBox, foodTaxLabel);

        // Wood
        VBox woodContainer = new VBox(5);
        woodContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox woodBox = new HBox(10);
        woodBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView woodIcon = new ImageView(new Image("/assets/ressources/wood_log.png"));
        woodIcon.setFitWidth(50);
        woodIcon.setFitHeight(50);
        woodBox.getChildren().addAll(woodIcon, woodLabel);
        woodContainer.getChildren().addAll(woodBox, woodTaxLabel);

        // Stone
        VBox stoneContainer = new VBox(5);
        stoneContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox stoneBox = new HBox(10);
        stoneBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView stoneIcon = new ImageView(new Image("/assets/ressources/stone.png"));
        stoneIcon.setFitWidth(50);
        stoneIcon.setFitHeight(50);
        stoneBox.getChildren().addAll(stoneIcon, stoneLabel);
        stoneContainer.getChildren().addAll(stoneBox, stoneTaxLabel);

        // Gold (pas de taxe)
        VBox goldContainer = new VBox(5);
        goldContainer.setAlignment(javafx.geometry.Pos.CENTER);
        HBox goldBox = new HBox(10);
        goldBox.setAlignment(javafx.geometry.Pos.CENTER);
        ImageView goldIcon = new ImageView(new Image("/assets/ressources/gold.png"));
        goldIcon.setFitWidth(50);
        goldIcon.setFitHeight(50);
        goldBox.getChildren().addAll(goldIcon, goldLabel);
        goldContainer.getChildren().add(goldBox);

        HBox.setHgrow(waterContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(foodContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(woodContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(stoneContainer, javafx.scene.layout.Priority.ALWAYS);
        HBox.setHgrow(goldContainer, javafx.scene.layout.Priority.ALWAYS);

        statsContainer.getChildren().addAll(waterContainer, foodContainer, woodContainer, stoneContainer, goldContainer);
        ressourceBar.getChildren().add(statsContainer);
    }

    public void consumeRessources(ArrayList<Integer> ressources){
        setWater(-ressources.get(0));
        setFood(-ressources.get(1));
        setWood(-ressources.get(2));
        setStone(-ressources.get(3));
    }

    public void startWeek(){
        if (!isTimePassing || isPaused) {
            if (weekTimer != null) {
                weekTimer.cancel();
            }
            isTimePassing = true;
            isPaused = false;

            long delay = weekCycle;
            if (pauseTime > 0 && lastTimePassingTime > 0) {
                long elapsed = pauseTime - lastTimePassingTime;
                delay = Math.max(0, weekCycle - elapsed);
            }

            weekStartTime = System.currentTimeMillis() - (weekCycle - delay);
            System.out.println("Week started");
            weekTimer = new Timer();
            weekTimer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    lastTimePassingTime = System.currentTimeMillis();
                    randomTiles();
                    endWeek();
                    System.out.println("Week ended");
                }
            }, delay, weekCycle);
        }
    }

    public void endWeek(){
        if (weekTimer != null) {
            weekTimer.cancel();
            weekTimer = null;
        }
        isTimePassing = false;
        week ++;
        payTaxes();
        Platform.runLater(() -> main.switchToFight());
    }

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
        System.out.println("Water : " + water + "\n Food : " + food + "\n Wood : " + wood + "\n Stone : " + stone + "\n Number late to pay" + numberLateToPay);
    }
}