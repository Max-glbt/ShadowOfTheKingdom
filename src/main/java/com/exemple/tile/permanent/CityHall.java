package com.exemple.tile.permanent;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import com.exemple.GameMode.Village;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;
import javafx.scene.control.Label;
import javafx.geometry.Pos;

public class CityHall extends PermanentTiles{
    private int lvl = 1;
    private int maxLvl = 5;
    private ArrayList<Integer> cost = new ArrayList<Integer>();
    private Village village;

    //--- Getters ---
    public int getLvl() {
        return lvl;
    }
    public int getMaxLvl() {
        return maxLvl;
    }
    public ArrayList<Integer> getCost() {
        return cost;
    }
    //--- End getters ---

    public void lvlUp(){
        if(lvl < maxLvl){
            if(village.getWater() >= cost.get(0) && village.getFood() >= cost.get(1) && village.getWood() >= cost.get(2) && village.getStone() >= cost.get(3)){
                village.setWater(-cost.get(0));
                village.setFood(-cost.get(1));
                village.setWood(-cost.get(2));
                village.setStone(-cost.get(3));
                lvl++;
                setNewCost();
            }
        }
    }

    public void setNewCost(){
        if(lvl > 1 && lvl < 5){
            cost.set(0, cost.get(0) + 400);
            cost.set(1, cost.get(1) + 600);
            cost.set(2, cost.get(2) + 600);
            cost.set(3, cost.get(3) + 300);
        }
    }

    public CityHall(Village village){
        cost.addAll(Arrays.asList(100,150,150,100));
        imagePath = "/assets/tiles/permanentTiles/cityHall.png";
        this.village = village;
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