package com.exemple.character;
import javafx.scene.image.Image;

public class Ally extends Character{
    protected String name;
    protected int price;
    protected boolean isTraining;
    protected int exp;
    protected Image shopSprite;
    protected int[] weeklyCost;
    protected int[] trainingCost;

    public Ally(String name,
                int price,
                boolean isTraining,
                int exp,
                int hp,
                int attack,
                int defense,
                int mana,
                int manaMax,
                Skills[] skills,
                int level,
                Image sprite,
                Image shopSprite,
                int[] weeklyCost,
                int[] trainingCost){
        super(hp, attack, defense, mana, manaMax, skills, level, sprite);
        this.name = name;
        this.price = price;
        this.isTraining = isTraining;
        this.exp = exp;
        this.shopSprite = shopSprite;
        this.weeklyCost = weeklyCost;
        this.trainingCost = trainingCost;
    }

    public String getName(){
        return name;
    }

    public int getPrice(){
        return price;
    }

    public void move(){

    }

    public boolean getIsTraining(){
        return isTraining;
    }

    public int getExp(){
        return exp;
    }

    public int setLevel(int level){
        return this.level = level;
    }

    public void setPrice(int price){
        this.price = price;
    }

    public int[] getWeeklyCost(){
        return weeklyCost;
    }

    public int[] getTrainingCost(){
        return trainingCost;
    }

}