package com.exemple.grid;

import javafx.scene.control.Button;
import javafx.application.Platform;
import com.exemple.tile.*;
import com.exemple.tile.production.*;

/**
 * Classe représentant une cellule de la grille.
 * Peut contenir une tuile et gère l'affichage associé.
 */
public class Cell {
    private final int row;
    private final int col;
    private Tile tile;
    private Button buttonAttributed;

    /**
     * Constructeur de la cellule.
     * @param row La ligne de la cellule
     * @param col La colonne de la cellule
     */
    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.tile = null;
    }

    /**
     * Vérifie si la cellule est occupée par une tuile.
     * @return true si occupée, false sinon
     */
    public boolean isOccupied() {
        return tile != null;
    }

    /**
     * Définit la tuile de la cellule.
     * @param tile La tuile à placer
     */
    public void setTile(Tile tile) {
        this.tile = tile;
        if (tile instanceof ProductiveTile) {
            ProgressBarUpdater.getInstance().addCell(this);
        }
    }

    /**
     * Associe un bouton à la cellule.
     * @param buttonAttributed Le bouton à associer
     */
    public void setButtonAttributed(Button buttonAttributed) {
        this.buttonAttributed = buttonAttributed;
    }

    /**
     * Récupère la tuile de la cellule.
     * @return La tuile ou null
     */
    public Tile getTile() {
        return tile;
    }

    /**
     * Met à jour le texte du bouton associé.
     */
    public void changeTextButton() {
        if (tile instanceof ProductiveTile){
            Platform.runLater(() -> {
                if (tile instanceof TrainingGround){
                    TrainingGround tg = (TrainingGround) tile;
                    if (tg.getAllyName() == null) {
                        buttonAttributed.setText("Personne s'entraîne");
                    } else {
                        buttonAttributed.setText(tg.getAllyName() + " est en entraînement");
                    }
                } else {
                    buttonAttributed.setText("Ressources\nrestantes: " + ((ProductiveTile) tile).getDurability());
                }
            });
        }
    }

    /**
     * Retire la tuile de la cellule.
     */
    public void removeTile() {
        if (tile instanceof ProductiveTile) {
            ProgressBarUpdater.getInstance().removeCell(this);
        }
        this.tile = null;
        buttonAttributed.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent;  -fx-background-insets: 0;");
        buttonAttributed.setText("");
    }

    /**
     * Met à jour la barre de progression visuelle de la tuile.
     */
    public void updateProgressBar() {
        if (tile instanceof ProductiveTile) {
            ProductiveTile productiveTile = (ProductiveTile) tile;
            double progress = productiveTile.getProductionProgress();

            if (productiveTile.getIsProducing() && !productiveTile.getIsPaused()) {
                Platform.runLater(() -> {
                    String currentStyle = buttonAttributed.getStyle();
                    String baseStyle = currentStyle.replaceAll("-fx-border-width: [^;]*;", "");
                    buttonAttributed.setStyle(baseStyle + "-fx-border-width: " + (20 * progress) + "px; -fx-border-color: #4CAF50;");
                });
            } else {
                Platform.runLater(() -> {
                    String currentStyle = buttonAttributed.getStyle();
                    String baseStyle = currentStyle.replaceAll("-fx-border-width: [^;]*;", "").replaceAll("-fx-border-color: [^;]*;", "");
                    if (20*progress < 2){
                        buttonAttributed.setStyle(baseStyle + "-fx-border-width: 2px; -fx-border-color: red;");
                    } else {
                        buttonAttributed.setStyle(baseStyle + "-fx-border-width: " + (20 * progress) + "px; -fx-border-color: red;");
                    }
                });
            }
        }
    }
}