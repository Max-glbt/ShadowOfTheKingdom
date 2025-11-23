package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant le premier type d'ennemi.
 * Ennemi équilibré avec des capacités de magie et de soin.
 */
public class Ennemie1 extends Ennemies {

    /**
     * Constructeur de Ennemie1.
     * @param level Le niveau de l'ennemi
     * @param sprite Le sprite de l'ennemi
     */
    public Ennemie1(int level, Image sprite) {
        super(25, 4, 8, 8, new Skills[] { new skillAttack(6), new skillFireBall(10), new skillHeal(2) }, level, sprite);
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor((25 + (2 * level))*1.3);
        attack = (int)Math.floor(4 + (level / 2));
        defense = (int)Math.floor(8 + (level / 2));
        skills[0].setDamage((int)Math.floor(4 + (level / 2)));
        skills[1].setDamage((int)Math.floor(10 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(2 + (1 * level) + buffStatEveryFiveLvl));
    }
}