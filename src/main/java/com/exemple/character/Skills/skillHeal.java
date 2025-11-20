package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import javafx.scene.image.Image;

public class skillHeal extends Skills{

    private MediaPlayer MusicPlayer;

    public skillHeal(int damage){
        super(
                3, //mana
                "Give heal", //name
                "Restores heal to a single ally.", //description
                new Image("/assets/SkillHeal.png"), //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        String musicFile = "src/main/resources/assets/sound/heal.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        target.setHp(target.getHp() + this.damage);
        return -this.damage;
    }
}