package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant le troisième type d'ennemi.
 * Ennemi défensif avec des capacités de support.
 */
public class Ennemie3 extends Ennemies {

    /**
     * Constructeur de Ennemie3.
     * @param level Le niveau de l'ennemi
     * @param sprite Le sprite de l'ennemi
     */
    public Ennemie3(int level, Image sprite) {
        super(38, 6, 13, 12, new Skills[]{new skillAttack(8), new skillGiveShield(13), new skillGiveMana(3)}, level, sprite);
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor((38 + (2 * level))*1.3);
        attack = (int)Math.floor(6 + (level / 2));
        defense = (int)Math.floor(13 + (level / 2));
        skills[0].setDamage((int)Math.floor(6 + (level / 2)));
        skills[1].setDamage((int)Math.floor(13 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(3 + (1 * level) + buffStatEveryFiveLvl));
    }
}