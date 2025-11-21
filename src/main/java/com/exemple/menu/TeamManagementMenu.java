package com.exemple.menu;

import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;
import javafx.application.Platform;

public class TeamManagementMenu {

    public StackPane MenuTeamMana(double widthFinal, double height) {
        Rectangle bg;
        try {
            bg = createBackground("/assets/cityHallMenu.jpg", 700, 450);
        } catch (Exception e) {
            bg = new Rectangle(700, 450);
            bg.setArcWidth(20);
            bg.setArcHeight(20);
            bg.setFill(javafx.scene.paint.Color.rgb(40, 40, 60, 0.95));
            bg.setStroke(javafx.scene.paint.Color.GOLD);
            bg.setStrokeWidth(3);
        }

        Label label = new Label("Team Management");
        label.setStyle("-fx-text-fill: white; -fx-font-size: 18px; -fx-font-weight: bold;");
    }
}