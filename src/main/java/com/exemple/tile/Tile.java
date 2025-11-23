package com.exemple.tile;

import javafx.scene.layout.StackPane;

/**
 * Classe abstraite représentant une tuile du jeu.
 * Classe de base pour toutes les tuiles (permanentes et productives).
 */
public abstract class Tile {
    protected String name;
    protected String description;
    protected String imagePath;

    /**
     * Constructeur par défaut.
     */
    public Tile() {}

    /**
     * Récupère le nom de la tuile.
     * @return Le nom
     */
    public String getName() {
        return name;
    }

    /**
     * Récupère la description de la tuile.
     * @return La description
     */
    public String getDescription() {
        return description;
    }

    /**
     * Récupère le chemin de l'image de la tuile.
     * @return Le chemin de l'image
     */
    public String getImagePath() {
        return imagePath;
    }

    /**
     * Méthode pour obtenir des ressources (peut être surchargée).
     */
    public void getRessources() {
        // code...
    }

    /**
     * Crée le menu de la tuile.
     * @param widthFinal Largeur du menu
     * @param height Hauteur du menu
     * @return Le conteneur du menu
     */
    public abstract StackPane MenuTile(double widthFinal, double height);
}