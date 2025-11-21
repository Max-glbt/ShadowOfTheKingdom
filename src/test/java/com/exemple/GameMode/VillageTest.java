package com.exemple.GameMode;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.*;

import com.exemple.character.Ally;
import com.exemple.character.allies.Paladin;
import com.exemple.character.allies.Mage;
import com.exemple.character.allies.Warrior;
import com.exemple.character.allies.Healer;
import com.exemple.tile.Tile;
import com.exemple.tile.production.Mine;
import com.exemple.tile.production.Well;
import com.exemple.tile.production.WheatField;
import com.exemple.tile.production.Forest;
import com.exemple.Main;
import javafx.application.Platform;

import java.util.concurrent.CountDownLatch;
import java.util.ArrayList;

/**
 * Tests unitaires pour la classe Village
 */
class VillageTest {

    private Village village;
    private Main main;

    @BeforeAll
    static void initJavaFX() throws InterruptedException {
        // Initialize JavaFX toolkit only if not already initialized
        try {
            Platform.startup(() -> {});
        } catch (IllegalStateException e) {
            // Platform already initialized, continue
        }
    }

    @BeforeEach
    void setUp() {
        // Créer une nouvelle instance de Village pour chaque test pour garantir l'isolation
        main = null;
        village = new Village(main);
    }

    // ===== Tests des ressources initiales =====

    @Test
    void testInitialResources() {
        assertEquals(10000, village.getWater(), "L'eau initiale devrait être 10000");
        assertEquals(10000, village.getFood(), "La nourriture initiale devrait être 10000");
        assertEquals(10000, village.getWood(), "Le bois initial devrait être 10000");
        assertEquals(10000, village.getStone(), "La pierre initiale devrait être 10000");
        assertEquals(10000, village.getGold(), "L'or initial devrait être 10000");
    }

    @Test
    void testInitialWeek() {
        assertEquals(1, village.getWeek(), "La semaine initiale devrait être 1");
    }

    // ===== Tests des setters de ressources =====

    @Test
    void testSetWater() {
        int initialWater = village.getWater();
        village.setWater(100);
        assertEquals(initialWater + 100, village.getWater(), "L'eau devrait augmenter de 100");
    }

    @Test
    void testSetFood() {
        int initialFood = village.getFood();
        village.setFood(200);
        assertEquals(initialFood + 200, village.getFood(), "La nourriture devrait augmenter de 200");
    }

    @Test
    void testSetWood() {
        int initialWood = village.getWood();
        village.setWood(150);
        assertEquals(initialWood + 150, village.getWood(), "Le bois devrait augmenter de 150");
    }

    @Test
    void testSetStone() {
        int initialStone = village.getStone();
        village.setStone(300);
        assertEquals(initialStone + 300, village.getStone(), "La pierre devrait augmenter de 300");
    }

    @Test
    void testSetGold() {
        int initialGold = village.getGold();
        village.setGold(500);
        assertEquals(initialGold + 500, village.getGold(), "L'or devrait augmenter de 500");
    }

    // ===== Tests de l'inventaire =====

    @Test
    void testInitialInventoryEmpty() {
        assertNotNull(village.getInventory(), "L'inventaire ne devrait pas être null");
        assertEquals(5, village.getInventory().size(), "L'inventaire devrait commencer avec 5 tuiles par défaut");
    }

    @Test
    void testAddInventory() {
        Tile tile = new Mine();
        village.addInventory(tile);

        assertEquals(6, village.getInventory().size(), "L'inventaire devrait contenir 6 tuile");
        assertTrue(village.getInventory().contains(tile), "L'inventaire devrait contenir la tuile ajoutée");
    }

    @Test
    void testAddMultipleTilesToInventory() {
        Tile mine = new Mine();
        Tile well = new Well();
        Tile forest = new Forest();

        village.addInventory(mine);
        village.addInventory(well);
        village.addInventory(forest);

        assertEquals(8, village.getInventory().size(), "L'inventaire devrait contenir 8 tuiles");
    }

    @Test
    void testInventoryMaxCapacity() {
        // Ajouter 12 tuiles (capacité maximale)
        for (int i = 0; i < 12; i++) {
            village.addInventory(new Mine());
        }

        assertEquals(12, village.getInventory().size(), "L'inventaire devrait contenir 12 tuiles");

        // Essayer d'ajouter une 13ème tuile
        village.addInventory(new Well());

        assertEquals(12, village.getInventory().size(), "L'inventaire ne devrait pas dépasser 12 tuiles");
    }

    @Test
    void testRemoveInventory() {
        Tile tile = new Mine();
        village.addInventory(tile);
        assertEquals(6, village.getInventory().size(), "L'inventaire devrait contenir 6 tuiles après ajout");

        village.removeInventory(tile);
        assertEquals(5, village.getInventory().size(), "L'inventaire devrait contenir 5 tuiles après suppression");
    }

    // ===== Tests des alliés =====

    @Test
    void testInitialAlliesEmpty() {
        assertNotNull(village.getAllies(), "La liste des alliés ne devrait pas être null");
        assertEquals(2, village.getAllies().size(), "Le village devrait commencer avec 2 alliés par défaut");
    }

    @Test
    void testAddAlly() {
        Ally paladin = new Paladin(1);
        village.addAlly(paladin);

        assertEquals(3, village.getAllies().size(), "Le village devrait avoir 3 allié");
        assertTrue(village.getAllies().contains(paladin), "Le village devrait contenir le paladin");
    }

    @Test
    void testAddMultipleAllies() {
        Ally paladin = new Paladin(1);
        Ally mage = new Mage(1);
        Ally warrior = new Warrior(1);
        Ally healer = new Healer(1);

        village.addAlly(paladin);
        village.addAlly(mage);
        village.addAlly(warrior);
        village.addAlly(healer);

        assertEquals(6, village.getAllies().size(), "Le village devrait avoir 6 alliés");
    }

    // ===== Tests des taxes =====

    @Test
    void testInitialTaxes() {
        assertNotNull(village.getTaxes(), "La liste des taxes ne devrait pas être null");
    }

    @Test
    void testSetTaxes() {
        ArrayList<Integer> taxes = village.getTaxes();
        if (taxes.isEmpty()) {
            taxes.add(0);
            taxes.add(0);
            taxes.add(0);
            taxes.add(0);
        }

        int waterTaxBefore = taxes.get(0);
        int foodTaxBefore = taxes.get(1);
        int woodTaxBefore = taxes.get(2);
        int stoneTaxBefore = taxes.get(3);

        village.setTaxes();

        assertEquals(waterTaxBefore + 50, village.getTaxes().get(0), "La taxe d'eau devrait augmenter de 50");
        assertEquals(foodTaxBefore + 75, village.getTaxes().get(1), "La taxe de nourriture devrait augmenter de 75");
        assertEquals(woodTaxBefore + 75, village.getTaxes().get(2), "La taxe de bois devrait augmenter de 75");
        assertEquals(stoneTaxBefore + 50, village.getTaxes().get(3), "La taxe de pierre devrait augmenter de 50");
    }

    // ===== Tests des labels et UI =====

    @Test
    void testGetGoldLabel() {
        assertNotNull(village.getGoldLabel(), "Le label d'or ne devrait pas être null");
    }

    @Test
    void testGetInventoryMenu() {
        assertNotNull(village.getInventoryMenu(), "Le menu d'inventaire ne devrait pas être null");
    }

    @Test
    void testGetInventoryCountLabel() {
        assertNotNull(village.getInventoryCountLabel(), "Le label du compteur d'inventaire ne devrait pas être null");
    }

    @Test
    void testGetRessourceBar() {
        assertNotNull(village.getRessourceBar(), "La barre de ressources ne devrait pas être null");
    }

    // ===== Tests de scénarios combinés =====

    @Test
    void testCombinedResourceManagement() {
        village.setWater(100);
        village.setFood(200);
        village.setWood(150);
        village.setStone(50);
        village.setGold(300);

        assertEquals(10100, village.getWater(), "L'eau devrait être 10100");
        assertEquals(10200, village.getFood(), "La nourriture devrait être 10200");
        assertEquals(10150, village.getWood(), "Le bois devrait être 10150");
        assertEquals(10050, village.getStone(), "La pierre devrait être 10050");
        assertEquals(10300, village.getGold(), "L'or devrait être 10300");
    }

    @Test
    void testVillageWithAlliesAndInventory() {
        village.addAlly(new Paladin(1));
        village.addAlly(new Mage(1));

        village.addInventory(new Mine());
        village.addInventory(new Well());

        assertEquals(4, village.getAllies().size(), "Le village devrait avoir 4 alliés");
        assertEquals(7, village.getInventory().size(), "L'inventaire devrait contenir 7 tuiles");
    }

    @Test
    void testResourceDepletion() {
        village.setWater(-15000);
        assertTrue(village.getWater() < 0, "L'eau peut être négative");
    }
}
