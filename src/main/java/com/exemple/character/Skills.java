package com.exemple.character;

public abstract class Skills{

    protected int manaNeed;
    protected String name;
    protected String description;
    protected String icone; // Changed from Image to String for now
    protected int damage;

    public Skills(int manaNeed, String name, String description, String icone, int damage){
        this.manaNeed = manaNeed;
        this.name = name;
        this.description = description;
        this.icone = icone;
        this.damage = damage;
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

    public abstract void skillAction(Character target);

    public String getIcone(){
        return icone;
    }
}