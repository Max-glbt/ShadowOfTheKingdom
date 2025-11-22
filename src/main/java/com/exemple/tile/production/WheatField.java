package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import javafx.scene.layout.StackPane;
import javafx.application.Platform;

public class WheatField extends ProductiveTile{
    public WheatField(){
        super(50, new ArrayList<>(Arrays.asList(15,0,0,0)), 20, 500, "WheatField");
        imagePath = "/assets/tiles/productiveTiles/wheatField.png";
    }
    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }
    @Override
    public void getRessources() {
        super.getRessources();
        village.setFood(production);
        diminishDurability(50);
        Platform.runLater(() -> cellAttributed.changeTextButton());
        System.out.println("Food : " + village.getFood());
    }
}