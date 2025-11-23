package com.exemple.character.enemies;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.skills.*;
import javafx.scene.image.Image;

/**
 * Classe représentant le deuxième type d'ennemi.
 * Ennemi orienté attaque physique avec des compétences de zone.
 */
public class Ennemie2 extends Ennemies {

    /**
     * Constructeur de Ennemie2.
     * @param level Le niveau de l'ennemi
     * @param sprite Le sprite de l'ennemi
     */
    public Ennemie2(int level, Image sprite) {
        super(33, 7, 11, 10, new Skills[]{new skillAttack(9), new skillSlash(9), new skillSlashZone(8)}, level, sprite);
        setAllStats();
    }

    /**
     * Met à jour toutes les statistiques en fonction du niveau.
     */
    @Override
    public void setAllStats(){
        buffStatEveryFiveLvl = (int)Math.floor(level / 5) * 2;
        hp = (int)Math.floor((33 + (2 * level))*1.3);
        attack = (int)Math.floor(7 + (level / 2));
        defense = (int)Math.floor(11 + (level / 2));
        skills[0].setDamage((int)Math.floor(7 + (level / 2)));
        skills[1].setDamage((int)Math.floor(9 + (1 * level) + buffStatEveryFiveLvl));
        skills[2].setDamage((int)Math.floor(8 + (1 * level) + buffStatEveryFiveLvl));
    }
}