package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillHealZone extends Skills{

    public skillHealZone(){
        super(
                5,
                "Give heal zone",
                "Restores heal to a multiple allies.",
                null,
                4
        );
    }

    @Override
    public void skillAction(Character target) {
        //Attendre d'avoir la liste des cibles pour terminer la fonction : le mettre dans un for
        target.setHp(target.getHp() + this.damage);
    }
}