package com.exemple.character;
import javafx.scene.image.Image;

/**
 * Classe représentant un allié du joueur.
 * Hérite de Character et ajoute des fonctionnalités spécifiques aux alliés.
 */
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

    /**
     * Constructeur de la classe Ally.
     * @param name Nom de l'allié
     * @param price Prix d'achat
     * @param isTraining Indique si l'allié est en entraînement
     * @param exp Points d'expérience
     * @param hp Points de vie
     * @param attack Points d'attaque
     * @param defense Points de défense
     * @param mana Points de mana
     * @param manaMax Points de mana maximum
     * @param skills Compétences
     * @param level Niveau
     * @param sprite Sprite de combat
     * @param shopSprite Sprite de la boutique
     * @param weeklyCost Coût hebdomadaire [nourriture, or, eau, pierre]
     * @param trainingCost Coût d'entraînement [nourriture, or, eau, pierre]
     */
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

    /**
     * Récupère le nom de l'allié.
     * @return Le nom
     */
    public String getName(){
        return name;
    }

    /**
     * Récupère le prix d'achat.
     * @return Le prix
     */
    public int getPrice(){
        return price;
    }

    /**
     * Vérifie si l'allié est en entraînement.
     * @return true si en entraînement, false sinon
     */
    public boolean getIsTraining(){
        return isTraining;
    }

    /**
     * Récupère les points d'expérience.
     * @return Les points d'expérience
     */
    public int getExp(){
        return exp;
    }

    /**
     * Récupère l'expérience maximum pour le niveau actuel.
     * @return L'expérience maximum
     */
    public int getMaxExp(){
        return maxExp;
    }

    /**
     * Définit le niveau de l'allié.
     * @param level Le nouveau niveau
     * @return Le niveau défini
     */
    public int setLevel(int level){
        return this.level = level;
    }

    /**
     * Récupère le niveau de l'allié.
     * @return Le niveau
     */
    public int getLevel(){
        return level;
    }

    /**
     * Définit le prix de l'allié.
     * @param price Le nouveau prix
     */
    public void setPrice(int price){
        this.price = price;
    }

    /**
     * Récupère le coût hebdomadaire.
     * @return Le tableau des coûts [nourriture, or, eau, pierre]
     */
    public int[] getWeeklyCost(){
        return weeklyCost;
    }

    /**
     * Récupère le coût d'entraînement.
     * @return Le tableau des coûts [nourriture, or, eau, pierre]
     */
    public int[] getTrainingCost(){
        return trainingCost;
    }

    /**
     * Définit l'état d'entraînement.
     * @param isTraining true si en entraînement, false sinon
     */
    public void setIsTraining(boolean isTraining){
        this.isTraining = isTraining;
    }

    /**
     * Ajoute de l'expérience à l'allié.
     * Déclenche un level up si l'expérience maximum est atteinte.
     * @param exp L'expérience à ajouter
     */
    public void setExp(int exp){
        this.exp += exp;
        if (this.exp >= this.maxExp){
            levelUp();
        }
    }

    /**
     * Fait monter l'allié d'un niveau.
     */
    public void levelUp(){
        exp = exp - maxExp;
        level++;
        maxExp = 100;
        setAllStats();
    }

    /**
     * Réinitialise les statistiques de l'allié (HP, mana, défense).
     */
    public void resetStats(){
        this.mana = this.manaMax;
        this.hp = this.hpMax;
        this.defense = this.defaultDefense;
    }

    /**
     * Vérifie si l'allié est mort.
     * @return true si mort, false sinon
     */
    public boolean isDead(){
        return isDead;
    }

    /**
     * Définit l'état de mort de l'allié.
     * @param dead true si mort, false sinon
     */
    public void setDead(boolean dead) {
        this.isDead = dead;
        if (dead) {
            this.isTraining = false;
        }
    }

}