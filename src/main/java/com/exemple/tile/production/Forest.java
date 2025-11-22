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
import javafx.application.Platform;

public class Forest extends ProductiveTile{
    public Forest(){
        super(50, new ArrayList<>(Arrays.asList(15,0,0,0)), 20, 500, "Forest");
        imagePath = "/assets/tiles/productiveTiles/forest.png";
    }


    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        return null;
    }

    @Override
    public void getRessources() {
        super.getRessources();
        village.setWood(production);
        diminishDurability(50);
        Platform.runLater(() -> cellAttributed.changeTextButton());
        System.out.println("Wood : " + village.getWood());
    }
}