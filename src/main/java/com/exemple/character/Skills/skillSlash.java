package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillSlash extends Skills{

    public skillSlash(){
        super(
                4,
                "Slash",
                "Slash one ennemy.",
                null,
                8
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