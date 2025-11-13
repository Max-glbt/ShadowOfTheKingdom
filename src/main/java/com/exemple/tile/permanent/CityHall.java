package com.exemple.tile.permanent;

import com.exemple.tile.*;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.geometry.Pos;

public class CityHall extends PermanentTiles{
    public CityHall(){
        imagePath = "/assets/tiles/permanentTiles/cityHall.png";
    }

    @Override
    public StackPane MenuTile(double widthFinal, double height) {
        Rectangle bg = createBackground(imagePath, 500, 400);
        Label label = new Label("City Hall - Informations");
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
        StackPane container = new StackPane();
        container.getChildren().addAll(bg, label);
        StackPane.setAlignment(label, Pos.CENTER);
        container.setLayoutX(widthFinal);
        container.setLayoutY(height);
        return container;
    }
}