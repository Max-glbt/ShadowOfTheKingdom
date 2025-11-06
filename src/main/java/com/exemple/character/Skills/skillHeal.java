package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillHeal extends Skills{

    public skillHeal(){
        super(
                3,
                "Give heal",
                "Restores heal to a single ally.",
                null,
                5
        );
    }

    @Override
    public void skillAction(Character target) {
        target.setHp(target.getHp() + this.damage);
    }
}