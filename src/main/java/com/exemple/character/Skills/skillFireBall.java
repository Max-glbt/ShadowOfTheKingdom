package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

public class skillFireBall extends Skills{

    private AudioClip attackSound;

    public skillFireBall(int damage){
        super(
                8, //mana
                "Fire Ball", //name
                "Throws a ball of fire that deals magical damage to a single enemy.", //description
                new Image("/assets/SkillFireBall.png"), //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/fire ball.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        return damageDealt;
    }
}