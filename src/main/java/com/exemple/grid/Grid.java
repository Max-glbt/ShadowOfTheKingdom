package com.exemple.grid;

import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import com.exemple.tile.*;
import com.exemple.tile.permanent.*;
import com.exemple.tile.production.*;

public class Grid {
    private final int rows;
    private final int cols;
    private final Cell[][] cells;
    private static final int cellSize = 100;

    public Grid(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new Cell[rows][cols];

        // Initialiser chaque cellule
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = new Cell(r, c);
            }
        }
    }

    public boolean placeTile(Tile tile, int row, int col) {
        if (!isInBounds(row, col) || cells[row][col].isOccupied()) {
            return false; // impossible de placer ici
        }
        cells[row][col].setTile(tile);
        return true;
    }

    public boolean isInBounds(int r, int c) {
        return r >= 0 && r < rows && c >= 0 && c < cols;
    }

    public Cell getCell(int row, int col) {
        if (!isInBounds(row, col)) {
            return null;
        }
        return cells[row][col];
    }

    public GridPane setGridPane(){
        GridPane gridPane = new GridPane();
        gridPane.setHgap(12);
        gridPane.setVgap(25);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = getCell(r, c);
                Button btn = new Button();
                btn.setMinSize(cellSize, cellSize);
                btn.setMaxSize(cellSize, cellSize);
                btn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1;");

                // Interaction
                btn.setOnAction(e -> {
                    if (cell.isOccupied()) {
                        cell.setTile(null);
                        btn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1;");
                    } else {
                        cell.setTile(new Well());
                        btn.setStyle("-fx-background-image: url('" + cell.getTile().getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1;");
                    }
                });
                gridPane.add(btn, c, r);
            }
        }

        gridPane.setLayoutX(50);
        gridPane.setLayoutY(100);

        return gridPane;
    }
}
