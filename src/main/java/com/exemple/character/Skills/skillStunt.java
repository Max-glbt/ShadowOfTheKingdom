package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

public class skillStunt extends Skills{

    private AudioClip attackSound;

    public skillStunt(int damage){
        super(
                5, // Mana
                "Stunt", // Name
                "Stunt one ennemy.", // Description
                new Image("/assets/SkillStunt.png"), // Icone
                0, // Damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/Stunt.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setStunned(true);
        return damageDealt;
    }
}