package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import com.exemple.character.Ally;
import com.exemple.GameMode.Village;
import javafx.scene.layout.StackPane;

public class TrainingGround extends ProductiveTile{
    private Ally allyInTraining;

    public TrainingGround(){
        super(0, new ArrayList<>(Arrays.asList(0,0,0,0)), 40, 0, "TrainingGround");
        imagePath = "/assets/tiles/productiveTiles/trainingGround.png";
    }

    public void setVillage(Village village){
        this.village = village;
    }

    public void setAllyInTraining(Ally allyInTraining) {
        this.allyInTraining = allyInTraining;
        allyInTraining.setIsTraining(true);
        cost = new ArrayList<>(Arrays.asList(Arrays.stream(allyInTraining.getTrainingCost()).boxed().toArray(Integer[]::new)));
        cellAttributed.changeTextButton();
        startProduction();
    }

    public void removeAllyInTraining(){
        allyInTraining.setIsTraining(false);
        allyInTraining = null;
        stopTottalyProduction();
    }

    public String getAllyName(){
        if (allyInTraining == null){
            return "Personne n'";
        } else {
            return allyInTraining.getName()+" ";
        }
    }

    public void giveExp(){
        allyInTraining.setExp(allyInTraining.getMaxExp() / 2);
    }

    public void stopTottalyProduction(){
        if (productionTimer != null) {
            productionTimer.cancel();
            productionTimer = null;
        }
        if (resourceCheckTimer != null) {
            resourceCheckTimer.cancel();
            resourceCheckTimer = null;
        }
        isProducing = false;
    }

    @Override
    public void getRessources() {
        super.getRessources();
        giveExp();
    }

    @Override
    public void startProduction() {
        if (allyInTraining == null){
            return;
        }
        super.startProduction();
    }
}