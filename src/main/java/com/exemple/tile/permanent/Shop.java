package com.exemple.tile.permanent;

import com.exemple.tile.*;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.geometry.Pos;

public class Shop extends PermanentTiles{
    public Shop(){
        imagePath = "/assets/tiles/permanentTiles/shop.png";
    }

    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        Rectangle bg = createBackground(imagePath, 450, 350);
        Label label = new Label("Shop - Acheter des objets");
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        StackPane container = new StackPane();
        container.getChildren().addAll(bg, label);
        StackPane.setAlignment(label, Pos.CENTER);
        container.setLayoutX(widthFinal);
        container.setLayoutY(height);
        return container;
    }
}