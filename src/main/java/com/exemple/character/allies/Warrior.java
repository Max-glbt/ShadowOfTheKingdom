package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant un guerrier.
 * Spécialisé dans les attaques physiques et les compétences de mêlée.
 */
public class Warrior extends Ally{

    /**
     * Constructeur de la classe Warrior.
     * @param level Le niveau initial du guerrier
     */
    public Warrior(int level){
        super(
                "Warrior", // name
                150, // health
                false, // is training
                0, // exp
                30, // hp
                18, // attack
                15, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(18), new skillSlash(10), new skillSlashZone(10), new skillSwap()},
                level,
                new Image("/assets/sprite-warrior-fight.png"), // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{0, 70, 0, 0}, // weekly cost
                new int[]{0, 15, 0, 0} // training cost
        );
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor(30 + (2 * level));
        hpMax = hp;
        attack = (int)Math.floor(8 + (level / 2));
        defense = (int)Math.floor(10 + (level / 2));
        defaultDefense = defense;
        skills[0].setDamage((int)Math.floor(8 + (level / 2)));
        skills[1].setDamage((int)Math.floor(8 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(7 + (1 * level) + buffStatEveryFiveLvl));
    }
}