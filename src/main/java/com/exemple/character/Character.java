package com.exemple.character;
import javafx.scene.image.Image;
import java.util.List;

/**
 * Classe abstraite représentant un personnage du jeu.
 * Contient les attributs et méthodes communs à tous les personnages (alliés et ennemis).
 */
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

    /**
     * Constructeur de la classe Character.
     * @param hp Points de vie du personnage
     * @param attack Points d'attaque
     * @param defense Points de défense
     * @param mana Points de mana actuels
     * @param manaMax Points de mana maximum
     * @param skills Compétences du personnage
     * @param level Niveau du personnage
     * @param sprite Image du sprite du personnage
     */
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

    /**
     * Récupère les points de vie actuels.
     * @return Les points de vie
     */
    public int getHp(){
        return hp;
    }

    /**
     * Définit les points de vie.
     * @param hp Les nouveaux points de vie
     */
    public void setHp(int hp) {
        this.hp = hp;
    }

    /**
     * Récupère les points de vie maximum.
     * @return Les points de vie maximum
     */
    public int getHpMax(){
        return hpMax;
    }

    /**
     * Définit les points de vie maximum.
     * @param hpMax Les nouveaux points de vie maximum
     */
    public void setHpMax(int hpMax) {
        this.hpMax = hpMax;
    }

    /**
     * Récupère les points d'attaque.
     * @return Les points d'attaque
     */
    public int getAttack(){
        return attack;
    }

    /**
     * Récupère les points de défense.
     * @return Les points de défense
     */
    public int getDefense(){
        return defense;
    }

    /**
     * Définit les points de défense.
     * @param defense Les nouveaux points de défense
     */
    public void setDefense(int defense) {
        this.defense = defense;
    }

    /**
     * Récupère les points de mana actuels.
     * @return Les points de mana
     */
    public int getMana(){
        return mana;
    }

    /**
     * Définit les points de mana.
     * @param mana Les nouveaux points de mana
     */
    public void setMana(int mana){
        this.mana = mana;
        if (this.mana > this.manaMax) {
            this.mana = this.manaMax;
        }
    }

    /**
     * Récupère les points de mana maximum.
     * @return Les points de mana maximum
     */
    public int getManaMax(){
        return manaMax;
    }

    /**
     * Définit les points de mana maximum.
     * @param manaMax Les nouveaux points de mana maximum
     */
    public void setManaMax(int manaMax){
        this.manaMax = manaMax;
    }

    /**
     * Récupère les compétences du personnage.
     * @return Le tableau de compétences
     */
    public Skills[] getSkills() {
        return skills;
    }

    /**
     * Utilise une compétence sur des cibles.
     * @param skill La compétence à utiliser
     * @param targets La liste des cibles
     * @return true si la compétence a été utilisée, false sinon
     */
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

    /**
     * Récupère le niveau du personnage.
     * @return Le niveau
     */
    public int getLevel(){
        return level;
    }

    /**
     * Récupère le sprite du personnage.
     * @return L'image du sprite
     */
    public Image getSprite(){
        return sprite;
    }

    /**
     * Vérifie si le personnage est étourdi.
     * @return true si étourdi, false sinon
     */
    public boolean isStunned() {
        return isStunned;
    }

    /**
     * Définit l'état d'étourdissement du personnage.
     * @param stunned true pour étourdir, false sinon
     */
    public void setStunned(boolean stunned) {
        this.isStunned = stunned;
    }

    /**
     * Met à jour toutes les statistiques du personnage.
     */
    public void setAllStats(){}
}