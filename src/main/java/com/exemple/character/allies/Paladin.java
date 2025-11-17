package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Paladin extends Ally{

    public Paladin(){
        super(
                "Paladin", // name
                150, // cost in shop
                false, // is training
                0, // exp
                40, // hp
                10, // attack
                20, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(15), new skillGiveShield(10), new skillStunt(0), new skillSwap()}, //  sort qui stunt l'ennemi,  sort qui augmente la défense
                1, // level
                new Image("/assets/sprite-paladin-fight.png"), // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{25, 30, 35}, // weekly cost
                new int[]{35, 45, 55} // training cost
        );
    }

}
