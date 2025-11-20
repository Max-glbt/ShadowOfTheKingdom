package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;
import javafx.scene.image.Image;

public class skillSlash extends Skills{

    private MediaPlayer MusicPlayer;

    public skillSlash(int damage){
        super(
                4, // mana
                "Slash", // name
                "Slash one ennemy.", // description
                new Image("/assets/SkillSlash.png"), // icone
                damage, // damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        String musicFile = "src/main/resources/assets/sound/slash.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        return damageDealt;
    }
}