package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

public class skillSlashZone extends Skills{

    private AudioClip attackSound;

    public skillSlashZone(int damage){
        super(
                8, // mana
                "Slash zone", // name
                "Slash multiple (2-3) ennemies.", // description
                new Image("/assets/SkillSlashAll.png"), // icone
                damage, // damage
                3  // nbTarget - multicible (2-3 ennemis, on met 3)
        );
    }

    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/slash zone.m4a").toURI().toString());
        attackSound.setVolume(0.25);
        attackSound.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        return damageDealt;
    }
}