package com.exemple.tile;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;
import com.exemple.GameMode.Village;
import com.exemple.grid.Cell;
import javafx.scene.image.Image;
import javafx.scene.layout.StackPane;
import javafx.scene.paint.ImagePattern;
import javafx.scene.shape.Rectangle;
import javafx.application.Platform;

public abstract class ProductiveTile extends Tile {
    protected int production;
    protected ArrayList<Integer> cost = new ArrayList<Integer>();
    protected int price;
    protected int durability;
    protected Timer productionTimer;
    protected Timer resourceCheckTimer;
    protected boolean isProducing = false;
    protected boolean isPaused = false;
    protected long lastProductionTime = 0;
    protected long pauseTime = 0;
    protected long productionStartTime = 0;
    protected double lastProgress;
    protected static final long productionCycle = 30000;
    protected Village village;
    protected Cell cellAttributed;

    public ProductiveTile(int production, ArrayList<Integer> cost, int price, int durability, String name) {
        this.production = production;
        this.cost = cost;
        this.price = price;
        this.durability = durability;
        this.name = name;
    }

    //--- Getters ---
    public int getProduction() {
        return production;
    }
    public ArrayList<Integer> getCost() {
        return cost;
    }
    public int getPrice() {
        return price;
    }
    public int getDurability() {
        return durability;
    }
    public boolean getIsProducing() {
        return isProducing;
    }
    public boolean getIsPaused() {
        return isPaused;
    }
    //--- Fin Getters ---

    @Override
    public void getRessources(){
        synchronized (village) {
            if (!hasEnoughResources()) {
                return;
            }
            village.consumeRessources(cost);
            lastProgress = 0.0;
        }
    }

    @Override
    public abstract StackPane MenuTile(double widthFinal, double height);

    protected Rectangle createBackground(String imagePath, double width, double height) {
        Image image = new Image(getClass().getResource(imagePath).toExternalForm());
        Rectangle menuBackground = new Rectangle(width, height);
        menuBackground.setArcWidth(20);
        menuBackground.setArcHeight(20);
        menuBackground.setFill(new ImagePattern(image));
        menuBackground.setStrokeWidth(2);
        return menuBackground;
    }

    public void startProduction() {
        if (!isProducing || isPaused) {
            if (productionTimer != null) {
                productionTimer.cancel();
            }
            if (resourceCheckTimer != null) {
                resourceCheckTimer.cancel();
            }
            isProducing = true;
            isPaused = false;

            long delay = productionCycle;
            if (isPaused && pauseTime > 0 && productionStartTime > 0) {
                long elapsed = pauseTime - productionStartTime;
                delay = Math.max(0, productionCycle - elapsed);
                productionStartTime = System.currentTimeMillis() - elapsed;
            } else {
                productionStartTime = System.currentTimeMillis();
            }

            productionStartTime = System.currentTimeMillis() - (productionCycle - delay);

            isPaused = false;
            pauseTime = 0;

            productionTimer = new Timer();
            productionTimer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    productionStartTime = System.currentTimeMillis();
                    getRessources();
                }
            }, delay, productionCycle);
        }
        resourceCheckTimer = new Timer();
        resourceCheckTimer.scheduleAtFixedRate(new TimerTask() {
            @Override
            public void run() {
                if (!hasEnoughResources()) {
                    stopProduction();
                } else if (isPaused && hasEnoughResources()) {
                    startProduction();
                }
            }
        }, 10, 10);
    }

    public void stopProduction() {
        if (isProducing && !isPaused) {
            isPaused = true;
            pauseTime = System.currentTimeMillis();
            if (productionTimer != null) {
                productionTimer.cancel();
                productionTimer = null;
            }
        }
    }

    public void forceStopProduction() {
        if (productionTimer != null) {
            productionTimer.cancel();
            productionTimer = null;
        }
        if (resourceCheckTimer != null) {
            resourceCheckTimer.cancel();
            resourceCheckTimer = null;
        }
        isPaused = true;
        pauseTime = System.currentTimeMillis();

        System.out.println("Production stopped for " + name);
    }

    public void deleteTile() {
        if (productionTimer != null) {
            productionTimer.cancel();
            productionTimer = null;
        }
        if (resourceCheckTimer != null) {
            resourceCheckTimer.cancel();
            resourceCheckTimer = null;
        }
        isProducing = false;
        cellAttributed.removeTile();
    }

    public void diminishDurability(int durabilityLoose) {
        durability-= durabilityLoose;
        if (durability <= 0) {
            Platform.runLater(() -> deleteTile());
        }
    }

    public void setVillage(Village village) {
        this.village = village;
    }

    public void setCellAttributed(Cell cell) {
        this.cellAttributed = cell;
    }

    public double getProductionProgress() {
        if (!isProducing || isPaused) {
            return lastProgress;
        }

        long currentTime = System.currentTimeMillis();
        long elapsed = currentTime - productionStartTime;
        double progress = (double) elapsed / productionCycle;
        lastProgress = progress;

        return Math.min(progress, 1.0);
    }

    private boolean hasEnoughResources() {
        if (village == null) return true;
        synchronized (village) {
            return village.getWater() >= cost.get(0) &&
                    village.getFood() >= cost.get(1) &&
                    village.getWood() >= cost.get(2);
        }
    }
}