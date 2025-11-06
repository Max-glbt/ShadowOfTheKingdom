package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Paladin extends Ally{

    public Paladin(){
        super(
                "Paladin",
                150,
                false,
                0,
                40,
                10,
                20,
                8,
                12,
                new Skills[]{new skillAttack(15), new skillGiveShield(), new skillHeal()}, //  sort qui stunt l'ennemi,  sort qui augmente la défense
                1,
                null, // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{25, 30, 35},
                new int[]{35, 45, 55}
        );
    }

}
