package com.exemple.character;
import javafx.scene.image.Image;

/**
 * Classe représentant un ennemi.
 * Hérite de Character.
 */
public class Ennemies extends Character{

    /**
     * Constructeur de la classe Ennemies.
     * @param hp Points de vie
     * @param attack Points d'attaque
     * @param defense Points de défense
     * @param mana Points de mana
     * @param skills Compétences
     * @param level Niveau
     * @param sprite Sprite de l'ennemi
     */
    public Ennemies(int hp,
                    int attack,
                    int defense,
                    int mana,
                    Skills[] skills,
                    int level,
                    Image sprite){
        super(hp, attack, defense, mana, mana, skills, level, sprite);
    }

}