package com.exemple;

import com.exemple.GameMode.Village;

public class Game {

    private boolean isInCombat;
    private boolean isPaused;
    private Village village;

    public Game() {
        this.isInCombat = false;
        this.isPaused = false;
    }

    public void startScene() {
        System.out.println("Game scene started");
    }

    public void pauseGame() {
        isPaused = true;
        System.out.println("Game paused");
        // Ajoutez ici la logique pour mettre en pause votre jeu
    }

    public void resumeGame() {
        isPaused = false;
        System.out.println("Game resumed");
    }

    public boolean isPaused() {
        return isPaused;
    }

    /**
     * Démarre la production de ressources
     */
    public void startProduction() {
        System.out.println("Production started");
        // TODO: Implémenter la logique de production
    }

    /**
     * Démarre le mode combat
     */
    public void startCombat() {
        this.isInCombat = true;
        System.out.println("Combat started");
        // TODO: Implémenter la logique de début de combat
    }

    /**
     * Met à jour l'état du combat (appelé à chaque frame)
     */
    public void updateCombat() {
        if (isInCombat) {
            // TODO: Implémenter la logique de mise à jour du combat
            // (déplacement des unités, attaques, etc.)
        }
    }

    /**
     * Termine le mode combat
     */
    public void endCombat() {
        this.isInCombat = false;
        System.out.println("Combat ended");
        // TODO: Implémenter la logique de fin de combat
    }

    public boolean isInCombat() {
        return isInCombat;
    }

    public Village getVillage() {
        return village;
    }

    public void setVillage(Village village) {
        this.village = village;
    }
}