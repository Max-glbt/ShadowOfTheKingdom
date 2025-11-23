package com.exemple.character.allies;
import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant un mage.
 * Spécialisé dans les attaques magiques et le support en mana.
 */
public class Mage extends Ally{

    /**
     * Constructeur de la classe Mage.
     * @param level Le niveau initial du mage
     */
    public Mage(int level){
        super(
                "Mage", // name
                150, // health
                false, // is training
                0, // exp
                23, // hp
                5, // attack
                5, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(10) , new skillFireBall(10), new skillGiveMana(3), new skillSwap()}, // sort qui fait des degats magiques, sort qui donne du mana
                level, // level
                new Image("/assets/sprite-mage-fight.png"), // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{10, 10, 50, 0}, // weekly cost
                new int[]{0, 5, 10, 0} // training cost
        );
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor(20 + (2 * level));
        hpMax = hp;
        attack = (int)Math.floor(10 + (level / 2));
        defense = (int)Math.floor(6 + (level / 2));
        defaultDefense = defense;
        skills[0].setDamage((int)Math.floor(10 + (level / 2)));
        skills[1].setDamage((int)Math.floor(16 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(7 + (1 * level) + buffStatEveryFiveLvl));
    }
}
