package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Healer extends Ally{

    public Healer(){
        super(
                "Mortadon",
                100,
                false,
                0,
                23,
                5,
                8,
                8,
                12,
                new Skills[]{new skillAttack(5),new skillHeal(), new skillHealZone()}, //sort qui heal une personne, sort qui heal 2 à 3 personnes
                1,
                null, // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{15, 20, 25},
                new int[]{20, 30, 40}
                );
    }
}