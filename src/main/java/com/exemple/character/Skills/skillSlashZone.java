package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillSlashZone extends Skills{

    public skillSlashZone(){
        super(
                8,
                "Slash zone",
                "Slash multiple (2-3) ennemies.",
                null,
                7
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