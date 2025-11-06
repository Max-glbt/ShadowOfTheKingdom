package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillGiveShield extends Skills{

    public skillGiveShield(){
        super(
                3,
                "Give shield",
                "Grants a shield to a single ally.",
                null,
                20
        );
    }

    @Override
    public void skillAction(Character target) {
        int defenseBonus = (target.getDefense() * this.damage) / 100;
        target.setDefense(target.getDefense() + defenseBonus);
    }
}