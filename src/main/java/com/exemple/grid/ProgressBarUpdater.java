package com.exemple.grid;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe singleton pour mettre à jour les barres de progression des cellules.
 * Utilise une Timeline pour actualiser périodiquement l'affichage.
 */
public class ProgressBarUpdater {
    private static ProgressBarUpdater instance;
    private Timeline timeline;
    private List<Cell> cellsToUpdate = new ArrayList<>();

    /**
     * Constructeur privé (singleton).
     */
    private ProgressBarUpdater() {
        timeline = new Timeline(new KeyFrame(Duration.millis(200), e -> updateAllProgressBars()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    /**
     * Récupère l'instance unique.
     * @return L'instance du ProgressBarUpdater
     */
    public static ProgressBarUpdater getInstance() {
        if (instance == null) {
            instance = new ProgressBarUpdater();
        }
        return instance;
    }

    /**
     * Ajoute une cellule à surveiller.
     * @param cell La cellule à ajouter
     */
    public void addCell(Cell cell) {
        if (!cellsToUpdate.contains(cell)) {
            cellsToUpdate.add(cell);
        }
    }

    /**
     * Retire une cellule de la surveillance.
     * @param cell La cellule à retirer
     */
    public void removeCell(Cell cell) {
        cellsToUpdate.remove(cell);
    }

    /**
     * Met à jour toutes les barres de progression.
     */
    private void updateAllProgressBars() {
        // Créer une copie pour éviter ConcurrentModificationException
        List<Cell> cellsCopy = new ArrayList<>(cellsToUpdate);
        for (Cell cell : cellsCopy) {
            if (cell != null) {
                cell.updateProgressBar();
            }
        }
    }
}