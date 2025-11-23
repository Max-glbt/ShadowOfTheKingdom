package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant un paladin.
 * Spécialisé dans la défense et le contrôle d'ennemis.
 */
public class Paladin extends Ally{

    /**
     * Constructeur de la classe Paladin.
     * @param level Le niveau initial du paladin
     */
    public Paladin(int level){
        super(
                "Paladin", // name
                150, // cost in shop
                false, // is training
                0, // exp
                40, // hp
                10, // attack
                20, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(15), new skillGiveShield(10), new skillStunt(0), new skillSwap()}, //  sort qui stunt l'ennemi,  sort qui augmente la défense
                level, // level
                new Image("/assets/sprite-paladin-fight.png"), // placeholder for sprite image
                null, // placeholder for shop sprite image
                new int[]{20, 50, 0, 0}, // weekly cost
                new int[]{5, 10, 0, 0} // training cost
        );
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor(35 + (2 * level));
        hpMax = hp;
        attack = (int)Math.floor(7 + (level / 2));
        defense = (int)Math.floor(12 + (level / 2));
        defaultDefense = defense;
        skills[0].setDamage((int)Math.floor(7 + (level / 2)));
        skills[1].setDamage((int)Math.floor(12 + (1 * level) + buffStatEveryFiveLvl));
    }

}
