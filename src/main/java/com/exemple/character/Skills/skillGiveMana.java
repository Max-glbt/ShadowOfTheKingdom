package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillGiveMana extends Skills{

    public skillGiveMana(){
        super(
                2,
                "Give mana",
                "Restores mana to a single ally.",
                null,
                3
        );
    }

    @Override
    public void skillAction(Character target) {
        target.setMana(target.getMana() + this.damage);
    }
}