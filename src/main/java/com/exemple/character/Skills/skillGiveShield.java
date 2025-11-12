package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillGiveShield extends Skills{

    public skillGiveShield(){
        super(
                3, //mana
                "Give shield", //name
                "Grants a shield to a single ally.", //description
                null, //icone
                20, // 20% de shield donnée en plus à un allié
                1  // nbTarget - monocible
        );
    }

    @Override
    public void skillAction(Character target) {
        int defenseBonus = (target.getDefense() * this.damage) / 100;
        target.setDefense(target.getDefense() + defenseBonus);
    }
}