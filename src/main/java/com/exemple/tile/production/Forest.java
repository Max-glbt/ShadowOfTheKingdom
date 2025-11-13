package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;

public class Forest extends ProductiveTile{
    public Forest(){
        super(50, new ArrayList<>(Arrays.asList(15,0,0,0)), 20, 500, "Forest");
        imagePath = "/assets/tiles/productiveTiles/forest.png";
    }

    @Override
    public void getRessources() {
        super.getRessources();
        village.setWood(production);
        village.setWater(- cost.get(0));
        diminishDurability(50);
        cellAttributed.changeTextButton();
        System.out.println("Wood : " + village.getWood());
    }
}