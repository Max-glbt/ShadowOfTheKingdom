package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillStunt extends Skills{

    public skillStunt(int damage){
        super(
                5, // Mana
                "Stunt", // Name
                "Stunt one ennemy.", // Description
                new Image("/assets/SkillStunt.png"), // Icone
                damage, // Damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setStunned(true);
        return damageDealt;
    }
}