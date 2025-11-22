package com.exemple.character;
import javafx.scene.image.Image;

/**
 * Classe abstraite représentant une compétence.
 * Définit les propriétés communes à toutes les compétences du jeu.
 */
public abstract class Skills{

    protected int manaNeed;
    protected String name;
    protected String description;
    protected Image icone;
    protected int damage;
    protected int nbTarget;

    /**
     * Constructeur de la classe Skills.
     * @param manaNeed Coût en mana de la compétence
     * @param name Nom de la compétence
     * @param description Description de la compétence
     * @param icone Icône de la compétence
     * @param damage Dégâts infligés
     * @param nbTarget Nombre de cibles
     */
    public Skills(int manaNeed, String name, String description, Image icone, int damage, int nbTarget){
        this.manaNeed = manaNeed;
        this.name = name;
        this.description = description;
        this.icone = icone;
        this.damage = damage;
        this.nbTarget = nbTarget;
    }

    /**
     * Récupère le coût en mana.
     * @return Le coût en mana
     */
    public int getManaNeed(){
        return manaNeed;
    }

    /**
     * Récupère le nom de la compétence.
     * @return Le nom
     */
    public String getName(){
        return name;
    }

    /**
     * Récupère la description.
     * @return La description
     */
    public String getDescription(){
        return description;
    }

    /**
     * Récupère les dégâts.
     * @return Les dégâts
     */
    public int getDamage(){
        return damage;
    }

    /**
     * Récupère le nombre de cibles.
     * @return Le nombre de cibles
     */
    public int getNbTarget(){
        return nbTarget;
    }

    /**
     * Exécute l'action de la compétence sur une cible.
     * @param target La cible de la compétence
     * @return Le résultat de l'action
     */
    public abstract int skillAction(Character target);

    /**
     * Récupère l'icône de la compétence.
     * @return L'icône
     */
    public Image getIcone(){
        return icone;
    }

    /**
     * Définit les dégâts de la compétence.
     * @param damage Les nouveaux dégâts
     */
    public void setDamage(int damage) {
        this.damage = damage;
    }
}