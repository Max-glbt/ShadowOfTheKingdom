package com.exemple.tile.production;

import java.util.ArrayList;
import java.util.Arrays;
import com.exemple.tile.*;

public class WheatField extends ProductiveTile{
    public WheatField(){
        super(50, new ArrayList<>(Arrays.asList(15,0,0,0)), 20, 500, "WheatField");
        imagePath = "/assets/tiles/productiveTiles/wheatField.png";
    }

    @Override
    public void getRessources() {
        super.getRessources();
        village.setFood(production);
        village.setWater(- cost.get(0));
        diminishDurability(50);
        cellAttributed.changeTextButton();
        System.out.println("Food : " + village.getFood());
    }
}