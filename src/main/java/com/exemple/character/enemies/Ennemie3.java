package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import javafx.scene.image.Image;

public class Ennemie3 extends Ennemies {

    public Ennemie3(int hp,
                    int attack,
                    int defense,
                    int mana,
                    Skills[] skills,
                    int level,
                    Image sprite) {
        super(hp, attack, defense, mana, skills, level, sprite);
    }
}