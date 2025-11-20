package com.exemple.character;
import javafx.scene.image.Image;

public abstract class Skills{

    protected int manaNeed;
    protected String name;
    protected String description;
    protected Image icone;
    protected int damage;
    protected int nbTarget;

    public Skills(int manaNeed, String name, String description, Image icone, int damage, int nbTarget){
        this.manaNeed = manaNeed;
        this.name = name;
        this.description = description;
        this.icone = icone;
        this.damage = damage;
        this.nbTarget = nbTarget;
    }

    public int getManaNeed(){
        return manaNeed;
    }

    public String getName(){
        return name;
    }

    public String getDescription(){
        return description;
    }

    public int getDamage(){
        return damage;
    }

    public int getNbTarget(){
        return nbTarget;
    }

    public abstract int skillAction(Character target);

    public Image getIcone(){
        return icone;
    }

    public void setDamage(int damage) {
        this.damage = damage;
    }
}