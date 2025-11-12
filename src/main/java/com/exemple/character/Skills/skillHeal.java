package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillHeal extends Skills{

    public skillHeal(){
        super(
                3, //mana
                "Give heal", //name
                "Restores heal to a single ally.", //description
                null, //icone
                5, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public void skillAction(Character target) {
        target.setHp(target.getHp() + this.damage);
    }
}