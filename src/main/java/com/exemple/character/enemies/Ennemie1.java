package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

public class Ennemie1 extends Ennemies {

    public Ennemie1(int level, Image sprite) {
        super(25, 4, 8, 8, new Skills[] { new skillAttack(6), new skillFireBall(10), new skillHeal(2) }, level, sprite);
        setAllStats();
    }

    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor((25 + (2 * level))*1.3);
        attack = (int)Math.floor(4 + (level / 2));
        defense = (int)Math.floor(8 + (level / 2));
        skills[0].setDamage((int)Math.floor(4 + (level / 2)));
        skills[1].setDamage((int)Math.floor(10 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(2 + (1 * level) + buffStatEveryFiveLvl));
    }
}