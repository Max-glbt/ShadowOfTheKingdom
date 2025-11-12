package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillFireBall extends Skills{

    public skillFireBall(){
        super(
                8, //mana
                "Fire Ball", //name
                "Throws a ball of fire that deals magical damage to a single enemy.", //description
                null, //icone
                16, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public void skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
    }
}