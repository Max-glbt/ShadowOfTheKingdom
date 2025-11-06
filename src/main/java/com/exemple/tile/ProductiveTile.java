package com.exemple.tile;

import java.util.ArrayList;

public class ProductiveTile extends Tile {
    protected int production;
    protected ArrayList<Integer> cost = new ArrayList<Integer>();
    protected int price;
    protected int durability;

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
    public void getRessources(){
        // code to getRessources when a cycle is done
    }

    public void startProduction() {
        // code to start production
    }

    public void stopProduction() {
        // code to stop production
    }

    public void refreshProduction() {
        // code to refresh production
    }

    public void deleteTile() {
        // code to delete tile when the durability == 0
    }
}