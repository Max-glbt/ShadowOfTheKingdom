package com.exemple.character.allies;
import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Mage extends Ally{

    public Mage(){
        super(
                "Merlin",
                150,
                false,
                0,
                23,
                5,
                5,
                8,
                12,
                new Skills[]{new skillAttack(10) , new skillFireBall(), new skillStunt()}, // sort qui fait des degats magiques, sort qui donne du mana
                1,
                null, // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{20, 25, 30},
                new int[]{30, 40, 50}
        );
    }
}
