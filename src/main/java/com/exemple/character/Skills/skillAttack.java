package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

/**
 * Compétence d'attaque basique.
 * Inflige des dégâts physiques à une cible unique sans coût en mana.
 */
public class skillAttack extends Skills{

    private AudioClip attackSound;

    /**
     * Constructeur de skillAttack.
     * @param damage Les dégâts de base
     */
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

    /**
     * Exécute l'attaque sur la cible.
     * @param target La cible de l'attaque
     * @return Les dégâts infligés
     */
    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/attackBase.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        System.out.println("Attaque basique ! " + damageDealt + " dégâts infligés !");
        return damageDealt;
    }
}
