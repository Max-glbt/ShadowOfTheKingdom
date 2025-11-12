package com.exemple.grid;

import com.exemple.tile.*;

public class Cell {
    private final int row;
    private final int col;
    private Tile tile; // peut être null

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

    public Tile getTile() {
        return tile;
    }
}