package com.exemple.character.allies;
import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Mage extends Ally{

    public Mage(){
        super(
                "Merlin", // name
                150, // health
                false, // is training
                0, // exp
                23, // hp
                5, // attack
                5, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(10) , new skillFireBall(10), new skillGiveMana(3), new skillSwap()}, // sort qui fait des degats magiques, sort qui donne du mana
                1, // level
                new Image("/assets/sprite-mage-fight.png"), // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{20, 25, 30}, // weekly cost
                new int[]{30, 40, 50} // training cost
        );
        setAllStats();
    }

    @Override
    public void setAllStats(){
        hp = (int)Math.floor(23 + (2 * level));
        attack = (int)Math.floor(5 + (2 / level));
        defense = (int)Math.floor(8 + (2 / level));
    }
}
