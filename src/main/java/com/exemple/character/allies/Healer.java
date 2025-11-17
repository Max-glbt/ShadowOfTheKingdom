package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Healer extends Ally{

    public Healer(){
        super(
                "Mortadon", // name
                100, //cost in shop
                false, // is training
                0, //exp
                23, // hp
                5, // attack
                8, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(5),new skillHeal(10), new skillHealZone(10),new skillSwap()}, //sort qui heal une personne, sort qui heal 2 à 3 personnes
                1, // level
                new Image("/assets/sprite-heal-fight.png"), // sprite image
                null, // shop sprite image
                new int[]{15, 20, 25}, // weekly cost
                new int[]{20, 30, 40} // training cost
                );
    }
}