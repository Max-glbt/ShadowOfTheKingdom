package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillAttack extends Skills{

    public skillAttack(int damage){
        super(
                0,  // Pas de coût en mana pour l'attaque de base
                "Attack",
                "Basic physical attack.",
                null,
                damage  // Les dégâts passés en paramètre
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
