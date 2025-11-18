package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillFireBall extends Skills{

    public skillFireBall(int damage){
        super(
                8, //mana
                "Fire Ball", //name
                "Throws a ball of fire that deals magical damage to a single enemy.", //description
                new Image("/assets/SkillFireBall.png"), //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        return damageDealt;
    }
}