package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import javafx.scene.layout.StackPane;
import javafx.application.Platform;

/**
 * Tuile de production représentant un puits.
 * Produit de l'eau.
 */
public class Well extends ProductiveTile{
    /**
     * Constructeur du puits.
     */
    public Well(){
        super(40, new ArrayList<>(Arrays.asList(0,0,0,0)), 10, 400, "Well");
        imagePath = "/assets/tiles/productiveTiles/well.png";
    }
    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }
    /**
     * Produit de l'eau et la donne au village.
     */
    @Override
    public void getRessources() {
        super.getRessources();
        village.setWater(production);
        diminishDurability(40);
        Platform.runLater(() -> cellAttributed.changeTextButton());
        System.out.println("Water : " + village.getWater());
    }
}