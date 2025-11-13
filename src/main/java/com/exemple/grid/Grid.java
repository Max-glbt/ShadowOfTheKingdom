package com.exemple.grid;

import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.input.DragEvent;
import javafx.scene.input.Dragboard;
import javafx.scene.input.TransferMode;

import com.exemple.tile.*;
import com.exemple.tile.permanent.*;
import com.exemple.tile.production.*;
import com.exemple.GameMode.*;

public class Grid {
    private final int rows;
    private final int cols;
    private final Cell[][] cells;
    private static final int CELL_SIZE = 140;  // Augmenté de 100 à 180
    private static final int H_GAP = 46;       // Espacement horizontal
    private static final int V_GAP = 46;       // Espacement vertical
    private static final int LAYOUT_X = 130;   // Position X sur l'écran
    private static final int LAYOUT_Y = 160;   // Position Y sur l'écran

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

    public GridPane setGridPane(Village village){
        GridPane gridPane = new GridPane();
        gridPane.setHgap(H_GAP);
        gridPane.setVgap(V_GAP);

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = getCell(r, c);
                Button btn = new Button();
                cell.setButtonAttributed(btn);
                btn.setMinSize(CELL_SIZE, CELL_SIZE);
                btn.setMaxSize(CELL_SIZE, CELL_SIZE);
                btn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1;");

                // Drag over: indique qu'on peut déposer ici
                btn.setOnDragOver((DragEvent event) -> {
                    if (event.getGestureSource() != btn && event.getDragboard().hasString()) {
                        event.acceptTransferModes(TransferMode.COPY_OR_MOVE);
                    }
                    event.consume();
                });

                // Drop: placer la tuile
                btn.setOnDragDropped((DragEvent event) -> {
                    Dragboard db = event.getDragboard();
                    if (cell.isOccupied()) {
                        return;
                    }
                    if (db.hasString()) {
                        String tileName = db.getString();
                        try {
                            Class<?> tileClass = Class.forName("com.exemple.tile.permanent." + tileName);
                            Tile tile = (Tile) tileClass.getDeclaredConstructor().newInstance();
                            cell.setTile(tile);
                        } catch (Exception ex1) {
                            try {
                                Class<?> tileClass = Class.forName("com.exemple.tile.production." + tileName);
                                Tile tile = (Tile) tileClass.getDeclaredConstructor().newInstance();
                                cell.setTile(tile);
                                if (tile instanceof ProductiveTile) {
                                    ((ProductiveTile) tile).startProduction();
                                    ((ProductiveTile) tile).setVillage(village);
                                    ((ProductiveTile) tile).setCellAttributed(cell);
                                    btn.setWrapText(true);
                                    btn.setText("Ressources restantes: " + ((ProductiveTile) tile).getDurability());
                                }
                            } catch (Exception ex2) {
                                ex2.printStackTrace();
                            }
                        }
                        String finalStyle = "-fx-background-image: url('" + cell.getTile().getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1;";
                        if (cell.getTile() instanceof ProductiveTile) {
                            finalStyle += "; -fx-text-fill: white; -fx-font-size: 20px; -fx-alignment: center; -fx-text-alignment: center; -fx-padding: -15;";
                        }
                        btn.setStyle(finalStyle);
                        village.notifyDropSuccess();
                    }
                });
                btn.setOnAction(e -> {
                    //mettre les actions quand les tuiles sont clické
                });
                gridPane.add(btn, c, r);
            }
        }

        gridPane.setLayoutX(LAYOUT_X);
        gridPane.setLayoutY(LAYOUT_Y);

        return gridPane;
    }

    public void stopAllProduction() {
        System.out.println("stopAllProduction appelée");
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = getCell(r, c);
                if (cell.isOccupied()) {
                    System.out.println("Cellule occupée trouvée: " + cell.getTile().getClass().getSimpleName());
                    if (cell.getTile() instanceof ProductiveTile) {
                        System.out.println("Arrêt de production pour: " + cell.getTile().getClass().getSimpleName());
                        ((ProductiveTile) cell.getTile()).forceStopProduction();
                    }
                }
            }
        }
    }

    public void startAllProduction() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = getCell(r, c);
                if (cell.isOccupied() && cell.getTile() instanceof ProductiveTile) {
                    ((ProductiveTile) cell.getTile()).startProduction();
                }
            }
        }
    }
}
