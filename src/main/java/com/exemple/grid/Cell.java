package com.exemple.grid;

import javafx.scene.control.Button;
import javafx.application.Platform;
import com.exemple.tile.*;
import com.exemple.tile.production.*;

public class Cell {
    private final int row;
    private final int col;
    private Tile tile;
    private Button buttonAttributed;

    public Cell(int row, int col) {
        this.row = row;
        this.col = col;
        this.tile = null;
    }

    public boolean isOccupied() {
        return tile != null;
    }

    public void setTile(Tile tile) {
        this.tile = tile;
        if (tile instanceof ProductiveTile) {
            ProgressBarUpdater.getInstance().addCell(this);
        }
    }

    public void setButtonAttributed(Button buttonAttributed) {
        this.buttonAttributed = buttonAttributed;
    }

    public Tile getTile() {
        return tile;
    }

    public void changeTextButton() {
        if (tile instanceof ProductiveTile){
            Platform.runLater(() -> {
                if (tile instanceof TrainingGround){
                    TrainingGround tg = (TrainingGround) tile;
                    if (tg.getAllyName() == null) {
                        buttonAttributed.setText("ahhhhhhhhhhhh");
                    } else {
                        buttonAttributed.setText(tg.getAllyName() + " est en entraînement");
                    }
                } else {
                    buttonAttributed.setText("Ressources restantes: " + ((ProductiveTile) tile).getDurability());
                }
            });
        }
    }

    public void removeTile() {
        if (tile instanceof ProductiveTile) {
            ProgressBarUpdater.getInstance().removeCell(this);
        }
        this.tile = null;
        buttonAttributed.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent;  -fx-background-insets: 0;");
        buttonAttributed.setText("");
        System.out.println("Tile removed from cell at row " + row + ", column " + col);
    }

    public void updateProgressBar() {
        if (tile instanceof ProductiveTile) {
            ProductiveTile productiveTile = (ProductiveTile) tile;
            double progress = productiveTile.getProductionProgress();
            
            if (tile instanceof TrainingGround) {
                System.out.println("TrainingGround update: isProducing=" + productiveTile.getIsProducing() + ", isPaused=" + productiveTile.getIsPaused() + ", progress=" + progress);
            }
            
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