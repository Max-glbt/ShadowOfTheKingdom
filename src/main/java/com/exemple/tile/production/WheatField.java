package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import javafx.scene.layout.StackPane;
import javafx.application.Platform;

/**
 * Tuile de production représentant un champ de blé.
 * Produit de la nourriture.
 */
public class WheatField extends ProductiveTile{
    /**
     * Constructeur du champ de blé.
     */
    public WheatField(){
        super(50, new ArrayList<>(Arrays.asList(15,0,0,0)), 20, 500, "WheatField");
        imagePath = "/assets/tiles/productiveTiles/wheatField.png";
    }
    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }
    /**
     * Produit de la nourriture et la donne au village.
     */
    @Override
    public void getRessources() {
        super.getRessources();
        village.setFood(production);
        diminishDurability(50);
        Platform.runLater(() -> cellAttributed.changeTextButton());
        System.out.println("Food : " + village.getFood());
    }
}