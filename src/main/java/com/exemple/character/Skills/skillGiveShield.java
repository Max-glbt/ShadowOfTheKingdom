package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

/**
 * Compétence de bouclier.
 * Augmente la défense d'un allié.
 */
public class skillGiveShield extends Skills{

    private AudioClip attackSound;

    /**
     * Constructeur de skillGiveShield.
     * @param damage Le pourcentage de défense ajouté
     */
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

    /**
     * Applique un bouclier à la cible.
     * @param target L'allié qui reçoit le bouclier
     * @return 0
     */
    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/shield.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        int defenseBonus = (target.getDefense() * this.damage) / 100;
        target.setDefense(target.getDefense() + defenseBonus);
        return 0;
    }
}