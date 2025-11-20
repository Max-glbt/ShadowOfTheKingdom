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
import com.exemple.Main;

public class Grid {
    private final int rows;
    private final int cols;
    private final Cell[][] cells;
    private static final int CELL_SIZE = 80;
    private static final int H_GAP = 15;
    private static final int V_GAP = 10;
    private static final int LAYOUT_X = 94;
    private static final int LAYOUT_Y = 15;

    private Main mainApp; // Référence vers Main

    public Grid(int rows, int cols, Main mainApp) {
        this.rows = rows;
        this.cols = cols;
        this.cells = new Cell[rows][cols];
        this.mainApp = mainApp;

        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                cells[r][c] = new Cell(r, c);
            }
        }
    }

    // AJOUT : setter pour Main
    public void setMainApp(Main mainApp) {
        this.mainApp = mainApp;
    }

    public boolean placeTile(Tile tile, int row, int col) {
        if (!isInBounds(row, col) || cells[row][col].isOccupied()) {
            return false;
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

        int index = 0;
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = getCell(r, c);
                Button btn = new Button();
                cell.setButtonAttributed(btn);
                btn.setMinSize(CELL_SIZE, CELL_SIZE);
                btn.setMaxSize(CELL_SIZE, CELL_SIZE);
                btn.setStyle("-fx-background-color: rgba(255,255,255,0.1); -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;");
                switch (index) {
                    case 0:
                        cell.setTile(new CityHall(village, btn));
                        btn.setStyle("-fx-background-image: url('" + cell.getTile().getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;");
                        break;
                    case 1:
                        cell.setTile(new Tavern());
                        if (cell.getTile() instanceof Tavern) {
                            ((Tavern) cell.getTile()).setVillage(village);
                        }
                        btn.setStyle("-fx-background-image: url('" + cell.getTile().getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;");
                        break;
                    case 2:
                        cell.setTile(new Shop());
                        if (cell.getTile() instanceof Shop) {
                            ((Shop) cell.getTile()).setVillage(village);
                        }

                        btn.setStyle("-fx-background-image: url('" + cell.getTile().getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;");
                        break;
                }

                // Drag over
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
                        Tile tile = null;

                        try {
                            // Essayer permanent d'abord
                            Class<?> tileClass = Class.forName("com.exemple.tile.permanent." + tileName);
                            tile = (Tile) tileClass.getDeclaredConstructor().newInstance();
                            cell.setTile(tile);

                            if (tile instanceof PermanentTiles) {
                                PermanentTiles permTile = (PermanentTiles) tile;

                                if (permTile instanceof Tavern) {
                                    ((Tavern) permTile).setVillage(village);
                                }
                                btn.setOnMouseClicked(e -> {
                                    if (mainApp != null) {
                                        mainApp.afficherMenuTile(permTile);
                                    }
                                });
                            }

                        } catch (Exception ex1) {
                            try {
                                // Sinon essayer production
                                Class<?> tileClass = Class.forName("com.exemple.tile.production." + tileName);
                                tile = (Tile) tileClass.getDeclaredConstructor().newInstance();
                                cell.setTile(tile);

                                if (tile instanceof ProductiveTile) {
                                    if (tile instanceof TrainingGround){
                                        ((TrainingGround) tile).setVillage(village);
                                        btn.setText(((TrainingGround) tile).getAllyName() + "est en entraînement");
                                    } else {
                                        ((ProductiveTile) tile).startProduction();
                                        btn.setText("Ressources restantes: " + ((ProductiveTile) tile).getDurability());
                                    }
                                    ((ProductiveTile) tile).setVillage(village);
                                    ((ProductiveTile) tile).setCellAttributed(cell);
                                    btn.setWrapText(true);
                                }
                            } catch (Exception ex2) {
                                ex2.printStackTrace();
                            }
                        }
                        String finalStyle = "-fx-background-image: url('" + cell.getTile().getImagePath() + "'); -fx-background-position : 50% 50%; -fx-background-repeat : no-repeat; -fx-background-size : contain; -fx-border-color: black; -fx-border-width: 1; -fx-focus-color: transparent; -fx-faint-focus-color: transparent; -fx-background-insets: 0;";
                        if (cell.getTile() instanceof ProductiveTile) {
                            finalStyle += "; -fx-text-fill: white; -fx-font-size: 18px; -fx-alignment: center; -fx-text-alignment: center; -fx-padding: -15;";
                        }
                        btn.setStyle(finalStyle);
                        village.notifyDropSuccess();
                    }
                });
                btn.setOnAction(e -> {
                    if (cell.getTile() instanceof CityHall){
                        mainApp.openHallMenu();
                    } else if (cell.getTile() instanceof TrainingGround) {
                        ((TrainingGround) cell.getTile()).setAllyInTraining(village.getAllies().get(0));
                        System.out.println("Ally in training: " + ((TrainingGround) cell.getTile()).getAllyName());
                    } else if (cell.getTile() instanceof Tavern) {
                        mainApp.openTavernMenu();
                    } else if (cell.getTile() instanceof Shop) {
                        mainApp.openShopMenu();
                    }
                });

                gridPane.add(btn, c, r);
                index++;
            }
        }

        return gridPane;
    }

    public void stopAllProduction() {
        for (int r = 0; r < rows; r++) {
            for (int c = 0; c < cols; c++) {
                Cell cell = getCell(r, c);
                if (cell.isOccupied()) {
                    if (cell.getTile() instanceof ProductiveTile) {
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
