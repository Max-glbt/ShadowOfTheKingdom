package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import java.io.File;
import javafx.scene.media.AudioClip;

/**
 * Compétence de boule de feu.
 * Inflige des dégâts magiques élevés à une cible unique.
 */
public class skillFireBall extends Skills{

    private AudioClip attackSound;

    /**
     * Constructeur de skillFireBall.
     * @param damage Les dégâts magiques
     */
    public skillFireBall(int damage){
        super(
                8, //mana
                "Fire Ball", //name
                "Throws a ball of fire that deals magical damage to a single enemy.", //description
                new Image("/assets/SkillFireBall.png"), //icone
                damage, //damage
                1  // nbTarget - monocible
        );
    }

    /**
     * Lance une boule de feu sur la cible.
     * @param target La cible de l'attaque
     * @return Les dégâts infligés
     */
    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/fire ball.m4a").toURI().toString());
        attackSound.setVolume(0.35);
        attackSound.play();
        int damageDealt = this.damage - (this.damage * target.getDefense() / 100);
        if (damageDealt < 0) {
            damageDealt = 0;
        }
        target.setHp(target.getHp() - damageDealt);
        return damageDealt;
    }
}