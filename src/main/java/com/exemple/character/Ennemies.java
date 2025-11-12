package com.exemple.character;
import javafx.scene.image.Image;

public class Ennemies extends Character{

    public Ennemies(int hp,
                   int attack,
                   int defense,
                   int mana,
                   Skills[] skills,
                   int level,
                   Image sprite){
        super(hp, attack, defense, mana, mana, skills, level, sprite); // manaMax = mana pour les ennemis
    }

    public void chooseAction(){

    }

}