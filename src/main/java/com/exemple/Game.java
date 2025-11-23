package com.exemple;

import com.exemple.GameMode.Village;

/**
 * Classe représentant l'état global du jeu.
 * Gère les modes de jeu (combat/gestion) et l'état de pause.
 */
public class Game {

    private boolean isInCombat;
    private boolean isPaused;
    private Village village;

    /**
     * Constructeur de la classe Game.
     * Initialise le jeu en mode non-combat et non-pause.
     */
    public Game() {
        this.isInCombat = false;
        this.isPaused = false;
    }

    /**
     * Démarre la scène de jeu.
     */
    public void startScene() {
        System.out.println("Game scene started");
    }

    /**
     * Met le jeu en pause.
     */
    public void pauseGame() {
        isPaused = true;
        System.out.println("Game paused");
    }

    /**
     * Reprend le jeu après une pause.
     */
    public void resumeGame() {
        isPaused = false;
        System.out.println("Game resumed");
    }

    /**
     * Vérifie si le jeu est en pause.
     * @return true si le jeu est en pause, false sinon
     */
    public boolean isPaused() {
        return isPaused;
    }

    /**
     * Démarre la production de ressources.
     */
    public void startProduction() {
        System.out.println("Production started");
    }

    /**
     * Démarre le mode combat.
     */
    public void startCombat() {
        this.isInCombat = true;
        System.out.println("Combat started");
    }

    /**
     * Met à jour l'état du combat (appelé à chaque frame).
     */
    public void updateCombat() {
        if (isInCombat) {
        }
    }

    /**
     * Termine le mode combat.
     */
    public void endCombat() {
        this.isInCombat = false;
        System.out.println("Combat ended");
    }

    /**
     * Vérifie si le jeu est en mode combat.
     * @return true si en combat, false sinon
     */
    public boolean isInCombat() {
        return isInCombat;
    }

    /**
     * Récupère le village associé au jeu.
     * @return Le village
     */
    public Village getVillage() {
        return village;
    }

    /**
     * Définit le village associé au jeu.
     * @param village Le village à associer
     */
    public void setVillage(Village village) {
        this.village = village;
    }
}