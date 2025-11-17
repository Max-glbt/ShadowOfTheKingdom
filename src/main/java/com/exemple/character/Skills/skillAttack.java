package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillAttack extends Skills{

    public skillAttack(int damage){
        super(
                0,  //mana
                "Attack", //name
                "Basic physical attack.", //description
                new Image("/assets/SkillAttack.png"), //image
                damage,  // damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        System.out.println("Attaque basique ! " + damageDealt + " dégâts infligés !");
        return damageDealt;
    }
}
