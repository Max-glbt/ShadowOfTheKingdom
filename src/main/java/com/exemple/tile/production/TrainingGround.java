package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;
import com.exemple.character.Ally;
import com.exemple.GameMode.Village;
import javafx.scene.layout.StackPane;

public class TrainingGround extends ProductiveTile{
    private Village village;
    private Ally allyInTraining;

    public TrainingGround(){
        super(0, new ArrayList<>(Arrays.asList(0,0,0,0)), 40, 0, "TrainingGround");
        stopTottalyProduction();
        imagePath = "/assets/tiles/productiveTiles/trainingGround.png";
    }

    public void setVillage(Village village){
        this.village = village;
    }

    public void setAllyInTraining(Ally allyInTraining) {
        this.allyInTraining = allyInTraining;
        startProduction();
    }

    public void removeAllyInTraining(){
        allyInTraining = null;
        stopTottalyProduction();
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

    }

    public StackPane MenuTile(double widthFinal, double height){

    }
}