package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillGiveMana extends Skills{

    public skillGiveMana(){
        super(
                2, //mana
                "Give mana", //name
                "Restores mana to a single ally.", //description
                null, //icone
                3, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public void skillAction(Character target) {
        target.setMana(target.getMana() + this.damage);
    }
}