package com.exemple.tile;

import java.util.ArrayList;
import java.util.Timer;
import java.util.TimerTask;

public class ProductiveTile extends Tile {
    protected int production;
    protected ArrayList<Integer> cost = new ArrayList<Integer>();
    protected int price;
    protected int durability;
    private Timer productionTimer;
    private boolean isProducing = false;
    private boolean isPaused = false;
    private long lastProductionTime = 0;
    private long pauseTime = 0;

    public ProductiveTile(int production, ArrayList<Integer> cost, int price, int durability, String name) {
        this.production = production;
        this.cost = cost;
        this.price = price;
        this.durability = durability;
        this.name = name;
    }

    //getters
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

    //methode
    @Override
    public void getRessources(){
        System.out.println("Ressources recup");
    }

    public void startProduction() {
        if (!isProducing || isPaused) {
            if (productionTimer != null) {
                productionTimer.cancel();
            }
            isProducing = true;
            isPaused = false;
            
            long delay = 60000; // Délai initial de 60 secondes
            if (pauseTime > 0) {
                long elapsed = pauseTime - lastProductionTime;
                delay = Math.max(0, 60000 - elapsed);
            }
            productionTimer = new Timer();
            productionTimer.scheduleAtFixedRate(new TimerTask() {
                @Override
                public void run() {
                    lastProductionTime = System.currentTimeMillis();
                    getRessources();
                }
            }, delay, 60000);
        }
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

    public void refreshProduction() {
        // code to refresh production
    }

    public void deleteTile() {
        if (productionTimer != null) {
            productionTimer.cancel();
            productionTimer = null;
            isProducing = false;
        }
        // code to delete tile when the durability == 0
    }
}