package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillAttack extends Skills{

    public skillAttack(int damage){
        super(
                0,  //mana
                "Attack", //name
                "Basic physical attack.", //description
                null, //image
                damage,  // damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public void skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        System.out.println("Attaque basique ! " + damageDealt + " dégâts infligés !");
    }
}
