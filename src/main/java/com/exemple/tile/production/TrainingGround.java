package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;

public class TrainingGround extends ProductiveTile{
    public TrainingGround(){
        super(0, new ArrayList<>(Arrays.asList(0,0,0,0)), 40, 0, "TrainingGround");
        imagePath = "/assets/tiles/productiveTiles/trainingGround.png";
    }
}