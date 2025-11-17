package com.exemple.GameMode;

// Import needed for drag and drop
import javafx.scene.input.ClipboardContent;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;
import javafx.scene.layout.VBox;
import javafx.scene.layout.FlowPane;
import javafx.scene.control.ScrollPane;
import javafx.geometry.Insets;
import javafx.scene.paint.Color;
import javafx.scene.SnapshotParameters;
import javafx.scene.image.WritableImage;
import javafx.scene.control.Button;
import javafx.scene.control.Label;

import java.util.ArrayList;

import com.exemple.tile.*;
import com.exemple.tile.permanent.*;
import com.exemple.tile.production.*;
import com.exemple.Main;
import com.exemple.character.Ally;

public class Village {
    private int water;
    private int food;
    private int wood;
    private int stone;
    private int gold = 999;
    private ArrayList<Integer> taxes = new ArrayList<Integer>();
    private int week;
    private ArrayList<Tile> inventory = new ArrayList<Tile>();
    private ScrollPane inventoryScrollPane = new ScrollPane();
    private FlowPane inventoryMenu = new FlowPane(10, 10);
    private ArrayList<Ally> allies = new ArrayList<>();
    private Button currentDraggedButton;
    private Tile currentDraggedTile;
    private boolean dropSuccessful = false;
    private int indexButtonMenu;
    private Main main;
    private Label goldLabel;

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

    public ArrayList<Ally> getAllies() {
        return allies;
    }
    // --- End getters ---

    // --- Setters ---
    public void setWater(int water) {
        this.water += water;
    }

    public void setFood(int food) {
        this.food += food;
    }

    public void setWood(int wood) {
        this.wood += wood;
    }

    public void setStone(int stone) {
        this.stone += stone;
    }

    public void setGold(int gold) {
        this.gold += gold;
        // Mettre à jour le label si il existe
        if (goldLabel != null) {
            goldLabel.setText("Or : " + this.gold);
        }
    }

    public void setGoldLabel(Label goldLabel) {
        this.goldLabel = goldLabel;
        // Initialiser le texte du label
        if (goldLabel != null) {
            goldLabel.setText("Or : " + this.gold);
        }
    }
    // --- End Setters ---

    public void addInventory(Tile tile) {
        inventory.add(tile);
        setInventory(tile);
    }

    // Ajouter un allié recruté depuis une taverne
    public void addAlly(Ally ally) {
        allies.add(ally);
        System.out.println("Allié recruté : " + ally.getClass().getSimpleName());
    }

    public void removeInventory(Tile tile) {
        inventory.remove(tile);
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

    public void setInventory(Tile tile) {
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

    public Village(Main main) {
        this.main = main;
        initInventory();
        addInventory(new Well());
        addInventory(new TrainingGround());
        addInventory(new Forest());
    }
}