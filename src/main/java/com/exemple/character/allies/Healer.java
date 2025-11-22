package com.exemple.character.allies;

import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant un soigneur.
 * Spécialisé dans les soins et le support d'équipe.
 */
public class Healer extends Ally{

    /**
     * Constructeur de la classe Healer.
     * @param level Le niveau initial du soigneur
     */
    public Healer(int level){
        super(
                "Healer", // name
                100, //cost in shop
                false, // is training
                0, //exp
                23, // hp
                5, // attack
                8, // defense
                8, // mana
                12, // mana max
                new Skills[]{new skillAttack(5),new skillHeal(10), new skillHealZone(8),new skillSwap()}, //sort qui heal une personne, sort qui heal 2 à 3 personnes
                level, // level
                new Image("/assets/sprite-heal-fight.png"), // sprite image
                null, // shop sprite image
                new int[]{50, 0, 20, 0}, // weekly cost
                new int[]{10, 0, 5, 0} // training cost
                );
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor(23 + (2 * level));
        hpMax = hp;
        attack = (int)Math.floor(5 + (level / 2));
        defense = (int)Math.floor(8 + (level / 2));
        defaultDefense = defense;
        skills[0].setDamage((int)Math.floor(5 + (level / 2)));
        skills[1].setDamage((int)Math.floor(10 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(8 + (1 * level) + buffStatEveryFiveLvl));
    }
}