package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillHeal extends Skills{

    public skillHeal(int damage){
        super(
                3, //mana
                "Give heal", //name
                "Restores heal to a single ally.", //description
                null, //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        target.setHp(target.getHp() + this.damage);
        return -this.damage;
    }
}