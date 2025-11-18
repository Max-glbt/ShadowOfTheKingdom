package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;

public class skillShieldBash extends Skills{

    public skillShieldBash(int damage){
        super(
                6, // mana
                "Shield Bash",
                "Bash enemies with shield, dealing damage to multiple targets.", // description
                new Image("/assets/SkillShield.png"), // icon
                damage, // damage
                2  // nbTarget - multicible (2 ennemis)
        );
    }

    @Override
    public int skillAction(Character target) {
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        return damageDealt;
    }
}
