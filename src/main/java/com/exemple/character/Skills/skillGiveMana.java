package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

public class skillGiveMana extends Skills{

    private AudioClip attackSound;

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
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/givemana.m4a").toURI().toString());
        attackSound.setVolume(0.50);
        attackSound.play();
        target.setMana(target.getMana() + this.damage);
        return 0;
    }
}