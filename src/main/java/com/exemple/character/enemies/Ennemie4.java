package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Ennemie4 extends Ennemies {

    public Ennemie4(int level, Image sprite) {
        super(22, 9, 6, 14, new Skills[]{new skillAttack(11) , new skillFireBall(17), new skillGiveMana(3)}, level, sprite);
        setAllStats();
    }

    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor((22 + (2 * level))*1.3);
        attack = (int)Math.floor(9 + (level / 2));
        defense = (int)Math.floor(6 + (level / 2));
        skills[0].setDamage((int)Math.floor(9 + (level / 2)));
        skills[1].setDamage((int)Math.floor(17 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(3 + (1 * level) + buffStatEveryFiveLvl));
    }
}