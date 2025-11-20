package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillSlashZone extends Skills{

    private MediaPlayer MusicPlayer;

    public skillSlashZone(int damage){
        super(
                8, // mana
                "Slash zone", // name
                "Slash multiple (2-3) ennemies.", // description
                new Image("/assets/SkillSlashAll.png"), // icone
                damage, // damage
                3  // nbTarget - multicible (2-3 ennemis, on met 3)
        );
    }

    @Override
    public int skillAction(Character target) {
        String musicFile = "src/main/resources/assets/sound/slash zone.m4a";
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