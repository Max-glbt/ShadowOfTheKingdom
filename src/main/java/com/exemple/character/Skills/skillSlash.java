package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import java.io.File;
import javafx.scene.media.AudioClip;
import javafx.scene.image.Image;

/**
 * Compétence de tranchage.
 * Inflige des dégâts physiques à un ennemi.
 */
public class skillSlash extends Skills{

    private AudioClip attackSound;

    /**
     * Constructeur de skillSlash.
     * @param damage Les dégâts infligés
     */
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

    /**
     * Tranche l'ennemi cible.
     * @param target L'ennemi à attaquer
     * @return Les dégâts infligés
     */
    @Override
    public int skillAction(Character target) {
        attackSound = new AudioClip(new File("src/main/resources/assets/sound/slash.m4a").toURI().toString());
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