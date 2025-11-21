package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

public class skillHealZone extends Skills{

    private AudioClip attackSound;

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
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/healzone.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        target.setHp(target.getHp() + this.damage);
        return -this.damage; // Négatif pour indiquer un soin
    }
}