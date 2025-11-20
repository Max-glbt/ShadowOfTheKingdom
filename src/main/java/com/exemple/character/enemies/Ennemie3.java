package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Ennemie3 extends Ennemies {

    public Ennemie3(int level, Image sprite) {
        super(38, 8, 13, 12, new Skills[]{new skillAttack(8), new skillShieldBash(13), new skillGiveShield(21)}, level, sprite);
        setAllStats();
    }

    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor(38 + (2 * level));
        attack = (int)Math.floor(8 + (level / 2));
        defense = (int)Math.floor(13 + (level / 2));
        skills[0].setDamage((int)Math.floor(8 + (level / 2)));
        skills[1].setDamage((int)Math.floor(13 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(21 + (1 * level) + buffStatEveryFiveLvl));
    }
}