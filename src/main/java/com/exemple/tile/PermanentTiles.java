package com.exemple.tile;
import javafx.scene.image.Image;
import javafx.scene.paint.ImagePattern;
import javafx.scene.layout.StackPane;
import javafx.scene.shape.Rectangle;


import javafx.scene.shape.Rectangle;

/**
 * Classe abstraite représentant une tuile permanente.
 * Les tuiles permanentes ne produisent pas de ressources mais offrent des services.
 */
public abstract class PermanentTiles extends Tile {
    /**
     * Constructeur par défaut.
     */
    public PermanentTiles() {
        super();
    }

    public abstract StackPane MenuTile(double widthFinal, double height);

    /**
     * Crée un fond d'image pour le menu.
     * @param imagePath Chemin de l'image
     * @param width Largeur
     * @param height Hauteur
     * @return Le rectangle avec l'image de fond
     */
    protected Rectangle createBackground(String imagePath, double width, double height) {
        Image image = new Image(getClass().getResource(imagePath).toExternalForm());
        Rectangle menuBackground = new Rectangle(width, height);
        menuBackground.setArcWidth(20);
        menuBackground.setArcHeight(20);
        menuBackground.setFill(new ImagePattern(image));
        menuBackground.setStrokeWidth(2);
        return menuBackground;
    }
}