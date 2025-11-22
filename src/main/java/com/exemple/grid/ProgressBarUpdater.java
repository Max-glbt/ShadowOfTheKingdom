package com.exemple.grid;

import javafx.animation.Timeline;
import javafx.animation.KeyFrame;
import javafx.util.Duration;
import java.util.ArrayList;
import java.util.List;

public class ProgressBarUpdater {
    private static ProgressBarUpdater instance;
    private Timeline timeline;
    private List<Cell> cellsToUpdate = new ArrayList<>();

    private ProgressBarUpdater() {
        timeline = new Timeline(new KeyFrame(Duration.millis(200), e -> updateAllProgressBars()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    public static ProgressBarUpdater getInstance() {
        if (instance == null) {
            instance = new ProgressBarUpdater();
        }
        return instance;
    }

    public void addCell(Cell cell) {
        if (!cellsToUpdate.contains(cell)) {
            cellsToUpdate.add(cell);
        }
    }

    public void removeCell(Cell cell) {
        cellsToUpdate.remove(cell);
    }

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