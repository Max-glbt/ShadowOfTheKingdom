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
public class Mine extends ProductiveTile{
    public Mine(){
        super(100, new ArrayList<>(Arrays.asList(0,50,25,0)), 50, 300, "Mine");
        imagePath = "/assets/tiles/productiveTiles/mine.png";
    }
    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }
    @Override
    public void getRessources() {
        super.getRessources();
        village.setStone(production);
        diminishDurability(100);
        cellAttributed.changeTextButton();
        System.out.println("Stone : " + village.getStone());
    }
}