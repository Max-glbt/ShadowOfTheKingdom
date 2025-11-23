package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import javafx.scene.layout.StackPane;
import javafx.application.Platform;

/**
 * Tuile de production représentant une mine.
 * Produit de la pierre.
 */
public class Mine extends ProductiveTile{
    /**
     * Constructeur de la mine.
     */
    public Mine(){
        super(100, new ArrayList<>(Arrays.asList(0,50,25,0)), 50, 300, "Mine");
        imagePath = "/assets/tiles/productiveTiles/mine.png";
    }
    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }
    /**
     * Produit de la pierre et la donne au village.
     */
    @Override
    public void getRessources() {
        super.getRessources();
        village.setStone(production);
        diminishDurability(100);
        Platform.runLater(() -> cellAttributed.changeTextButton());
        System.out.println("Stone : " + village.getStone());
    }
}