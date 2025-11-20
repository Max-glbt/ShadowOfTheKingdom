package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillShieldBash extends Skills{

    private MediaPlayer MusicPlayer;

    public skillShieldBash(int damage){
        super(
                6, // mana
                "Shield Bash",
                "Bash enemies with shield, dealing damage to multiple targets.", // description
                new Image("/assets/SkillShield.png"), // icon
                damage, // damage
                2  // nbTarget - multicible (2 ennemis)
        );
    }

    @Override
    public int skillAction(Character target) {
        String musicFile = "src/main/resources/assets/sound/shield.m4a";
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
