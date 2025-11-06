package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Warrior extends Ally{

    public Warrior(){
        super(
                "Warrior",
                150,
                false,
                0,
                30,
                18,
                15,
                8,
                12,
                new Skills[]{new skillAttack(18), new skillSlash(), new skillSlashZone()},
                1,
                null, // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{20, 25, 30},
                new int[]{30, 40, 50}
        );
    }

}