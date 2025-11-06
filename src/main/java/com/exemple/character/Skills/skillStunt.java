package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillStunt extends Skills{

    public skillStunt(){
        super(
                5,
                "Stunt",
                "Stunt one ennemy.",
                null,
                7
        );
    }

    @Override
    public void skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        //Trouver comment étourdir l'ennemi
    }
}