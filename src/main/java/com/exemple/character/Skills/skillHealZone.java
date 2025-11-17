package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillHealZone extends Skills{

    public skillHealZone(int damage){
        super(
                5, // Mana
                "Give heal zone", // Name
                "Restores heal to a multiple allies.", // Description
                new Image("/assets/SkillHealAll.png"), // Icone
                damage, // Damage
                3  // nbTarget - multicible (3 alliés)
        );
    }

    @Override
    public int skillAction(Character target) {
        target.setHp(target.getHp() + this.damage);
        return -this.damage; // Négatif pour indiquer un soin
    }
}