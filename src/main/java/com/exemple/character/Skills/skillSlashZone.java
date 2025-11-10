package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillSlashZone extends Skills{

    public skillSlashZone(){
        super(
                8, // mana
                "Slash zone", // name
                "Slash multiple (2-3) ennemies.", // description
                null, // icone
                7, // damage
                3  // nbTarget - multicible (2-3 ennemis, on met 3)
        );
    }

    @Override
    public void skillAction(Character target) {
        //Attendre d'avoir la liste des cibles pour terminer la fonction : le mettre dans un for
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
    }
}