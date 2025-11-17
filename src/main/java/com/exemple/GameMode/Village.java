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
import javafx.application.Platform;
import java.util.Timer;
import java.util.TimerTask;

import java.util.ArrayList;
import java.util.Arrays;

import com.exemple.tile.*;
import com.exemple.tile.permanent.*;
import com.exemple.tile.production.*;
import com.exemple.Main;

public class Village {
    private int water = 0;
    private int food = 0;
    private int wood = 0;
    private int stone = 0;
    private int gold = 0;
    private ArrayList<Integer> taxes = new ArrayList<Integer>();
    // mettre les variables pour les alliés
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
    protected static final long weekCycle = 10000;
    private boolean isLateToPay = false;
    private int numberLateToPay = 0;

    // Variables to display ressources
    private VBox ressourceBar = new VBox(10);
    private Label waterLabel = new Label("0");
    private Label foodLabel = new Label("0");
    private Label woodLabel = new Label("0");
    private Label stoneLabel = new Label("0");
    private Label goldLabel = new Label("0");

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

    public void setTaxes(){
        taxes.set(0, taxes.get(0) + 50);
        taxes.set(1, taxes.get(1) + 75);
        taxes.set(2, taxes.get(2) + 75);
        taxes.set(3, taxes.get(3) + 50);
    }
    // --- End Setters ---

    public void addInventory(Tile tile) {
        inventory.add(tile);
        setInventory(tile);
    }

    public void removeInventory(Tile tile) {
        inventory.remove(tile);
    }

    public void initInventory() {
        inventoryMenu.setPadding(new Insets(10));
        inventoryMenu.setStyle("-fx-background-color: #dddddd;");
        inventoryMenu.setPrefWrapLength(400); // Largeur avant retour à la ligne
        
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

        // Drag terminé - remettre la tuile si le drop a échoué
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
        main.refreshTileMenu();
    }

    public Village(Main main){
        this.main = main;
        initInventory();
        initRessourceBar();
        taxes.addAll(Arrays.asList(100,150,150,0));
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
        ressourceBar.setPrefHeight(50);
        
        HBox statsContainer = new HBox(50);
        statsContainer.setMaxWidth(Double.MAX_VALUE);

        waterLabel.setStyle("-fx-font-size: 18px;");
        foodLabel.setStyle("-fx-font-size: 18px;");
        woodLabel.setStyle("-fx-font-size: 18px;");
        stoneLabel.setStyle("-fx-font-size: 18px;");
        goldLabel.setStyle("-fx-font-size: 18px;");
        
        // Water
        HBox waterBox = new HBox(50);
        waterBox.setMaxWidth(Double.MAX_VALUE);
        waterBox.setAlignment(javafx.geometry.Pos.CENTER);
        HBox.setHgrow(waterBox, javafx.scene.layout.Priority.ALWAYS);
        ImageView waterIcon = new ImageView(new Image("/assets/ressources/water_drop.png"));
        waterIcon.setFitWidth(50);
        waterIcon.setFitHeight(50);
        waterBox.getChildren().addAll(waterIcon, waterLabel);
        
        // Food
        HBox foodBox = new HBox(50);
        foodBox.setMaxWidth(Double.MAX_VALUE);
        foodBox.setAlignment(javafx.geometry.Pos.CENTER);
        HBox.setHgrow(foodBox, javafx.scene.layout.Priority.ALWAYS);
        ImageView foodIcon = new ImageView(new Image("/assets/ressources/wheat.png"));
        foodIcon.setFitWidth(50);
        foodIcon.setFitHeight(50);
        foodBox.getChildren().addAll(foodIcon, foodLabel);
        
        // Wood
        HBox woodBox = new HBox(50);
        woodBox.setMaxWidth(Double.MAX_VALUE);
        woodBox.setAlignment(javafx.geometry.Pos.CENTER);
        HBox.setHgrow(woodBox, javafx.scene.layout.Priority.ALWAYS);
        ImageView woodIcon = new ImageView(new Image("/assets/ressources/wood_log.png"));
        woodIcon.setFitWidth(50);
        woodIcon.setFitHeight(50);
        woodBox.getChildren().addAll(woodIcon, woodLabel);
        
        // Stone
        HBox stoneBox = new HBox(50);
        stoneBox.setMaxWidth(Double.MAX_VALUE);
        stoneBox.setAlignment(javafx.geometry.Pos.CENTER);
        HBox.setHgrow(stoneBox, javafx.scene.layout.Priority.ALWAYS);
        ImageView stoneIcon = new ImageView(new Image("/assets/ressources/stone.png"));
        stoneIcon.setFitWidth(50);
        stoneIcon.setFitHeight(50);
        stoneBox.getChildren().addAll(stoneIcon, stoneLabel);
        
        // Gold
        HBox goldBox = new HBox(50);
        goldBox.setMaxWidth(Double.MAX_VALUE);
        goldBox.setAlignment(javafx.geometry.Pos.CENTER);
        HBox.setHgrow(goldBox, javafx.scene.layout.Priority.ALWAYS);
        ImageView goldIcon = new ImageView(new Image("/assets/ressources/gold.png"));
        goldIcon.setFitWidth(50);
        goldIcon.setFitHeight(50);
        goldBox.getChildren().addAll(goldIcon, goldLabel);
        
        statsContainer.getChildren().addAll(waterBox, foodBox, woodBox, stoneBox, goldBox);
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