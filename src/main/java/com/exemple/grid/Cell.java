package com.exemple.grid;

import javafx.scene.control.Button;
import com.exemple.tile.*;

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
    }

    public void setButtonAttributed(Button buttonAttributed) {
        this.buttonAttributed = buttonAttributed;
    }

    public Tile getTile() {
        return tile;
    }

    public void removeTile() {
        this.tile = null;
        buttonAttributed.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1;");
        System.out.println("Tile removed from cell at row " + row + ", column " + col);
    }
}