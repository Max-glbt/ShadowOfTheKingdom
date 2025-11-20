package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillHealZone extends Skills{

    private MediaPlayer MusicPlayer;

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
        String musicFile = "src/main/resources/assets/sound/healzone.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        target.setHp(target.getHp() + this.damage);
        return -this.damage; // Négatif pour indiquer un soin
    }
}