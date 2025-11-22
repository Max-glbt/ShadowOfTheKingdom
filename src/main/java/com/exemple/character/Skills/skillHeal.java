package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

/**
 * Compétence de soin simple.
 * Restaure les points de vie d'un allié.
 */
public class skillHeal extends Skills{

    private AudioClip attackSound;

    /**
     * Constructeur de skillHeal.
     * @param damage La quantité de points de vie restaurés
     */
    public skillHeal(int damage){
        super(
                3, //mana
                "Give heal", //name
                "Restores heal to a single ally.", //description
                new Image("/assets/SkillHeal.png"), //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    /**
     * Soigne la cible.
     * @param target L'allié à soigner
     * @return La quantité de soin (négatif)
     */
    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/heal.m4a").toURI().toString());
        attackSound.setVolume(0.50);
        attackSound.play();
        target.setHp(target.getHp() + this.damage);
        return -this.damage;
    }
}