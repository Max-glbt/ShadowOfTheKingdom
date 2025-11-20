package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillGiveShield extends Skills{

    private MediaPlayer MusicPlayer;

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
        String musicFile = "src/main/resources/assets/sound/shield.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        int defenseBonus = (target.getDefense() * this.damage) / 100;
        target.setDefense(target.getDefense() + defenseBonus);
        return 0;
    }
}