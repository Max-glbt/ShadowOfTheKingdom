package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillGiveMana extends Skills{

    public skillGiveMana(int damage){
        super(
                2, //mana
                "Give mana", //name
                "Restores mana to a single ally.", //description
                new Image("/assets/SkillGiveMana.png"), //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        target.setMana(target.getMana() + this.damage);
        return 0; // Pas de dégâts/soins HP à afficher
    }
}