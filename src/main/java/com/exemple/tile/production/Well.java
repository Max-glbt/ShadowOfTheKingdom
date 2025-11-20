package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.ProductiveTile;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.layout.HBox;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.paint.Color;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.geometry.Pos;
import javafx.geometry.Insets;

public class Well extends ProductiveTile{
    public Well(){
        super(40, new ArrayList<>(Arrays.asList(0,0,0,0)), 10, 400, "Well");
        imagePath = "/assets/tiles/productiveTiles/well.png";
    }
    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }
    @Override
    public void getRessources() {
        super.getRessources();
        village.setWater(production);
        diminishDurability(40);
        cellAttributed.changeTextButton();
        System.out.println("Water : " + village.getWater());
    }
}