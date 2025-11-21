package com.exemple.character;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.*;

import com.exemple.character.allies.Paladin;
import com.exemple.character.allies.Mage;
import com.exemple.character.allies.Warrior;
import com.exemple.character.allies.Healer;
import javafx.application.Platform;

import java.util.concurrent.CountDownLatch;

/**
 * Tests unitaires pour les personnages (Character et Ally)
 */
class CharacterTest {

    private Paladin paladin;
    private Mage mage;
    private Warrior warrior;
    private Healer healer;

    @BeforeAll
    static void initJavaFX() throws InterruptedException {
        // Initialize JavaFX toolkit
        CountDownLatch latch = new CountDownLatch(1);

        // Start JavaFX Platform
        Platform.startup(() -> {
            latch.countDown();
        });

        latch.await();
    }

    @BeforeEach
    void setUp() {
        // Initialiser les personnages avant chaque test
        paladin = new Paladin(1);
        mage = new Mage(1);
        warrior = new Warrior(1);
        healer = new Healer(1);
    }

    @Test
    void testPaladinCreation() {
        assertNotNull(paladin, "Le Paladin devrait être créé");
        assertEquals("Paladin", paladin.getName(), "Le nom devrait être Paladin");
        assertTrue(paladin.getHp() > 0, "Le Paladin devrait avoir des HP");
        assertTrue(paladin.getHpMax() > 0, "Le Paladin devrait avoir un HP max");

        paladin.setManaMax(15);
        assertEquals(15, paladin.getManaMax(), "Le Paladin devrait avoir un mana max de 15");

        paladin.setHpMax(40);
        assertEquals(40, paladin.getHpMax(), "Le Paladin devrait avoir un HP max de 40");

        assertEquals(7, paladin.getAttack(), "Le Paladin devrait avoir une attaque de 10");
    }


    @Test
    void testResetStats() {
        // Réduire les HP et le mana
        paladin.setHp(10);
        paladin.setMana(2);

        int hpMaxBefore = paladin.getHpMax();
        int manaMaxBefore = paladin.getManaMax();

        // Reset
        paladin.resetStats();

        // Vérifier que tout est restauré
        assertEquals(hpMaxBefore, paladin.getHp(), "Les HP devraient être restaurés au maximum");
        assertEquals(manaMaxBefore, paladin.getMana(), "Le mana devrait être restauré au maximum");
    }

    @Test
    void testLevelUp() {
        int levelBefore = paladin.getLevel();
        int hpBefore = paladin.getHp();

        // Ajouter de l'XP pour monter de niveau
        paladin.setExp(100);

        // Vérifier que le niveau a augmenté
        assertEquals(levelBefore + 1, paladin.getLevel(), "Le niveau devrait augmenter de 1");
        assertTrue(paladin.getHp() >= hpBefore, "Les HP devraient augmenter ou rester égaux");
    }

    @Test
    void testStunned() {
        assertFalse(paladin.isStunned(), "Le personnage ne devrait pas être étourdi au départ");

        paladin.setStunned(true);
        assertTrue(paladin.isStunned(), "Le personnage devrait être étourdi");

        paladin.setStunned(false);
        assertFalse(paladin.isStunned(), "Le personnage ne devrait plus être étourdi");
    }

    @Test
    void testHpMaxSynchronization() {
        // Vérifier que hpMax est synchronisé avec hp à la création
        assertEquals(paladin.getHp(), paladin.getHpMax(), "HP et HPMax devraient être égaux à la création");
        assertEquals(mage.getHp(), mage.getHpMax(), "HP et HPMax devraient être égaux pour le Mage");
        assertEquals(warrior.getHp(), warrior.getHpMax(), "HP et HPMax devraient être égaux pour le Warrior");
        assertEquals(healer.getHp(), healer.getHpMax(), "HP et HPMax devraient être égaux pour le Healer");
    }

    @Test
    void testManaMaxSynchronization() {
        // Vérifier que le mana est <= manaMax
        assertTrue(paladin.getMana() <= paladin.getManaMax(), "Le mana devrait être <= manaMax");
        assertTrue(mage.getMana() <= mage.getManaMax(), "Le mana devrait être <= manaMax pour le Mage");
    }

    @Test
    void testDefenseReset() {
        int defaultDefense = paladin.getDefense();

        // Modifier la défense
        paladin.setDefense(defaultDefense + 50);
        assertEquals(defaultDefense + 50, paladin.getDefense(), "La défense devrait être modifiée");

        // Reset
        paladin.resetStats();
        assertEquals(defaultDefense, paladin.getDefense(), "La défense devrait être restaurée");
    }
}
