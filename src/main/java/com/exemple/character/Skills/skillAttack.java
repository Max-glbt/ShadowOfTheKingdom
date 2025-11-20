package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import java.io.File;

public class skillAttack extends Skills{

    private MediaPlayer MusicPlayer;

    public skillAttack(int damage){
        super(
                0,  //mana
                "Attack", //name
                "Basic physical attack.", //description
                new Image("/assets/SkillAttack.png"), //image
                damage,  // damage
                1  // nbTarget - monocible
        );
    }

    @Override
    public int skillAction(Character target) {
        String musicFile = "src/main/resources/assets/sound/gobellin1.m4a";
        Media sound = new Media(new File(musicFile).toURI().toString());
        MusicPlayer = new MediaPlayer(sound);
        MusicPlayer.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        System.out.println("Attaque basique ! " + damageDealt + " dégâts infligés !");
        return damageDealt;
    }
}
