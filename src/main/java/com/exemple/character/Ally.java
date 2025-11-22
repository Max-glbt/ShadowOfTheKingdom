package com.exemple.character;
import javafx.scene.image.Image;

public class Ally extends Character{
    protected String name;
    protected int price;
    protected boolean isTraining;
    protected int exp;
    protected int maxExp = 100;
    protected Image shopSprite;
    protected int[] weeklyCost;
    protected int[] trainingCost;
    protected boolean isDead = false;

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

    public boolean getIsTraining(){
        return isTraining;
    }

    public int getExp(){
        return exp;
    }

    public int getMaxExp(){
        return maxExp;
    }

    public int setLevel(int level){
        return this.level = level;
    }

    public int getLevel(){
        return level;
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

    public void setIsTraining(boolean isTraining){
        this.isTraining = isTraining;
    }

    public void setExp(int exp){
        this.exp += exp;
        if (this.exp >= this.maxExp){
            levelUp();
        }
    }

    public void levelUp(){
        exp = exp - maxExp;
        level++;
        maxExp = 100;
        setAllStats();
    }

    public void resetStats(){
        this.mana = this.manaMax;
        this.hp = this.hpMax;
        this.defense = this.defaultDefense;
    }

    public boolean isDead(){
        return isDead;
    }

    public void setDead(boolean dead) {
        this.isDead = dead;
        if (dead) {
            this.isTraining = false;
        }
    }

}