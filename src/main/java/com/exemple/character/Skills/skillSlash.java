package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillSlash extends Skills{

    public skillSlash(int damage){
        super(
                4, // mana
                "Slash", // name
                "Slash one ennemy.", // description
                null, // icone
                damage, // damage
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