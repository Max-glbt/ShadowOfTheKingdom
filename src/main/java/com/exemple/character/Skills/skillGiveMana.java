package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillGiveMana extends Skills{

    private MediaPlayer MusicPlayer;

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
        String musicFile = "src/main/resources/assets/sound/givemana.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        target.setMana(target.getMana() + this.damage);
        return 0; // Pas de dégâts/soins HP à afficher
    }
}