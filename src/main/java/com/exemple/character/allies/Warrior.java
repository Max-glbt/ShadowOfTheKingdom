package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Warrior extends Ally{

    public Warrior(){
        super(
                "Warrior", // name
                150, // health
                false, // is training
                0, // exp
                30, // hp
                18, // attack
                15, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(18), new skillSlash(10), new skillSlashZone(10), new skillSwap()},
                1, // level
                new Image("/assets/sprite-warrior-fight.png"), // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{20, 25, 30}, // weekly cost
                new int[]{30, 40, 50} // training cost
        );
    }

}