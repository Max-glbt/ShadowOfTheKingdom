package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillGiveShield extends Skills{

    public skillGiveShield(int damage){
        super(
                3, //mana
                "Give shield", //name
                "Grants a shield to a single ally.", //description
                new Image("/assets/SkillShield.png"), //icone
                damage, // 20% de shield donnée en plus à un allié
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        int defenseBonus = (target.getDefense() * this.damage) / 100;
        target.setDefense(target.getDefense() + defenseBonus);
        return 0;
    }
}