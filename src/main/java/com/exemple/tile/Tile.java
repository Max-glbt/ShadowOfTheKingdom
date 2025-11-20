package com.exemple.tile;

import javafx.scene.layout.StackPane;

public abstract class Tile {
    protected String name;
    protected String description;
    protected String imagePath;

    public Tile() {}

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public String getImagePath() {
        return imagePath;
    }

    public void getRessources() {
        // code...
    }

    public abstract StackPane MenuTile(double widthFinal, double height);
}
