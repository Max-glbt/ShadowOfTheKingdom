package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillStunt extends Skills{

    private MediaPlayer MusicPlayer;

    public skillStunt(int damage){
        super(
                5, // Mana
                "Stunt", // Name
                "Stunt one ennemy.", // Description
                new Image("/assets/SkillStunt.png"), // Icone
                damage, // Damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        String musicFile = "src/main/resources/assets/sound/Stunt.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setStunned(true);
        return damageDealt;
    }
}