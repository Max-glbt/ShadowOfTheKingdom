package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillHealZone extends Skills{

    public skillHealZone(){
        super(
                5, // Mana
                "Give heal zone", // Name
                "Restores heal to a multiple allies.", // Description
                null, // Icone
                4, // Damage
                3  // nbTarget - multicible (3 alliés)
        );
    }

    @Override
    public void skillAction(Character target) {
        //Attendre d'avoir la liste des cibles pour terminer la fonction : le mettre dans un for
        target.setHp(target.getHp() + this.damage);
    }
}