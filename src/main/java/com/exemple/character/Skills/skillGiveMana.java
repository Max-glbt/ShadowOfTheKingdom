package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

/**
 * Compétence de restauration de mana.
 * Restaure les points de mana d'un allié.
 */
public class skillGiveMana extends Skills{

    private AudioClip attackSound;

    /**
     * Constructeur de skillGiveMana.
     * @param damage La quantité de mana restaurée
     */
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

    /**
     * Restaure le mana de la cible.
     * @param target L'allié qui reçoit le mana
     * @return 0
     */
    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/givemana.m4a").toURI().toString());
        attackSound.setVolume(0.50);
        attackSound.play();
        target.setMana(target.getMana() + this.damage);
        return 0;
    }
}