package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;

public class skillShieldBash extends Skills{

    public skillShieldBash(){
        super(
                6, // mana
                "Shield Bash",
                "Bash enemies with shield, dealing damage to multiple targets.", // description
                null, // icon
                12, // damage
                2  // nbTarget - multicible (2 ennemis)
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
