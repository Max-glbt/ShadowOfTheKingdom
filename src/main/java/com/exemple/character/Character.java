package com.exemple.character;
import javafx.scene.image.Image;
import java.util.List;

public abstract class Character {

    protected int hp;
    protected int hpMax;
    protected int attack;
    protected int defense;
    protected int mana;
    protected int manaMax;
    protected Skills[] skills;
    protected int level;
    protected Image sprite;
    protected int defaultDefense;
    protected boolean isStunned;
    protected int buffStatEveryFiveLvl = 0;

    public Character(int hp,
                     int attack,
                     int defense,
                     int mana,
                     int manaMax,
                     Skills[] skills,
                     int level,
                     Image sprite){
        this.hp = hp;
        this.hpMax = hp;
        this.attack = attack;
        this.defense = defense;
        this.mana = mana;
        this.manaMax = manaMax;
        this.skills = skills;
        this.level = level;
        this.sprite = sprite;
        this.defaultDefense = defense;
        this.isStunned = false;
    }

    public int getHp(){
        return hp;
    }

    public void setHp(int hp) {
        this.hp = hp;
    }

    public int getHpMax(){
        return hpMax;
    }

    public void setHpMax(int hpMax) {
        this.hpMax = hpMax;
    }

    public int getAttack(){
        return attack;
    }

    public int getDefense(){
        return defense;
    }

    public void setDefense(int defense) {
        this.defense = defense;
    }

    public int getMana(){
        return mana;
    }

    public void setMana(int mana){
        this.mana = mana;
    }

    public int getManaMax(){
        return manaMax;
    }

    public void setManaMax(int manaMax){
        this.manaMax = manaMax;
    }

    public Skills[] getSkills() {
        return skills;
    }

    public boolean useSkill(Skills skill, List<? extends Character> targets) {
        if (this.mana < skill.getManaNeed()) {
            return false;
        }

        this.mana -= skill.getManaNeed();

        int nbTargetsToHit = Math.min(skill.getNbTarget(), targets.size());
        for (int i = 0; i < nbTargetsToHit; i++) {
            skill.skillAction(targets.get(i));
        }
        return true;
    }

    public int getLevel(){
        return level;
    }

    public Image getSprite(){
        return sprite;
    }

    public boolean isStunned() {
        return isStunned;
    }

    public void setStunned(boolean stunned) {
        this.isStunned = stunned;
    }

    public void setAllStats(){}
}