package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;

public class Mine extends ProductiveTile{
    public Mine(){
        super(100, new ArrayList<>(Arrays.asList(0,50,25,0)), 50, 300, "Mine");
        imagePath = "/assets/tiles/productiveTiles/mine.png";
    }

    @Override
    public void getRessources() {
        super.getRessources();
        village.setStone(production);
        village.setFood(- cost.get(1));
        village.setWood(- cost.get(2));
        diminishDurability(100);
        cellAttributed.changeTextButton();
        System.out.println("Stone : " + village.getStone());
    }
}