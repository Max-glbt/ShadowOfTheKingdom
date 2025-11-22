package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

public class skillGiveShield extends Skills{

    private AudioClip attackSound;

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
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/shield.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        int defenseBonus = (target.getDefense() * this.damage) / 100;
        target.setDefense(target.getDefense() + defenseBonus);
        return 0;
    }
}