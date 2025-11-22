package com.exemple.character;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.BeforeAll;
import static org.junit.jupiter.api.Assertions.*;

import com.exemple.character.allies.Paladin;
import com.exemple.character.allies.Mage;
import com.exemple.character.allies.Warrior;
import com.exemple.character.allies.Healer;
import com.exemple.character.enemies.Ennemie1;
import com.exemple.character.enemies.Ennemie2;
import com.exemple.character.enemies.Ennemie3;
import com.exemple.character.enemies.Ennemie4;
import javafx.application.Platform;

import java.util.concurrent.CountDownLatch;
import java.util.List;
import java.util.ArrayList;

/**
 * Tests unitaires pour les personnages (Character et Ally)
 */
class CharacterTest {

    private Paladin paladin;
    private Mage mage;
    private Warrior warrior;
    private Healer healer;
    private Ennemie1 ennemie1;
    private Ennemie2 ennemie2;
    private Ennemie3 ennemie3;
    private Ennemie4 ennemie4;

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
        paladin = new Paladin(1);
        mage = new Mage(1);
        warrior = new Warrior(1);
        healer = new Healer(1);
        ennemie1 = new Ennemie1(1, null);
        ennemie2 = new Ennemie2(1, null);
        ennemie3 = new Ennemie3(1, null);
        ennemie4 = new Ennemie4(1, null);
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

        assertEquals(150, paladin.getPrice(), "Les HP devraient être restaurés au maximum");

        paladin.setExp(50);
        assertEquals(50, paladin.getExp(), "Le Paladin devrait avoir 50 d'expérience");

        assertEquals(100, paladin.getMaxExp(), "Le Paladin devrait avoir un max d'expérience de 100");

        assertFalse(paladin.getIsTraining(), "Il doit être en false");

        paladin.setIsTraining(true);
        assertTrue(paladin.getIsTraining(), "Il doit être en true");

        paladin.setPrice(200);
        assertEquals(200, paladin.getPrice(), "Le prix devrait être mis à jour");

        paladin.setLevel(5);
        assertEquals(5, paladin.getLevel(), "Le niveau devrait être mis à jour");

        assertArrayEquals(new int[]{20, 50, 0, 0}, paladin.getWeeklyCost(), "Le coût hebdomadaire devrait être correct");

        assertArrayEquals(new int[]{5, 10, 0, 0}, paladin.getTrainingCost(), "Le coût d'entraînement devrait être correct");
    }


    @Test
    void testResetStats() {
        paladin.setHp(10);
        paladin.setMana(2);

        int hpMaxBefore = paladin.getHpMax();
        int manaMaxBefore = paladin.getManaMax();

        paladin.resetStats();

        assertEquals(hpMaxBefore, paladin.getHp(), "Les HP devraient être restaurés au maximum");
        assertEquals(manaMaxBefore, paladin.getMana(), "Le mana devrait être restauré au maximum");
    }

    @Test
    void testLevelUp() {
        int levelBefore = paladin.getLevel();
        int hpBefore = paladin.getHp();

        paladin.setExp(100);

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
        assertEquals(paladin.getHp(), paladin.getHpMax(), "HP et HPMax devraient être égaux à la création");
        assertEquals(mage.getHp(), mage.getHpMax(), "HP et HPMax devraient être égaux pour le Mage");
        assertEquals(warrior.getHp(), warrior.getHpMax(), "HP et HPMax devraient être égaux pour le Warrior");
        assertEquals(healer.getHp(), healer.getHpMax(), "HP et HPMax devraient être égaux pour le Healer");
    }

    @Test
    void testManaMaxSynchronization() {
        assertTrue(paladin.getMana() <= paladin.getManaMax(), "Le mana devrait être <= manaMax");
        assertTrue(mage.getMana() <= mage.getManaMax(), "Le mana devrait être <= manaMax pour le Mage");
    }

    @Test
    void testDefenseReset() {
        int defaultDefense = paladin.getDefense();

        paladin.setDefense(defaultDefense + 50);
        assertEquals(defaultDefense + 50, paladin.getDefense(), "La défense devrait être modifiée");

        paladin.resetStats();
        assertEquals(defaultDefense, paladin.getDefense(), "La défense devrait être restaurée");
    }

    @Test
    void testGetSkills() {
        Skills[] skills = paladin.getSkills();
        assertNotNull(skills, "Le tableau de compétences ne devrait pas être null");
        assertTrue(skills.length > 0, "Le Paladin devrait avoir au moins une compétence");

        for (Skills skill : skills) {
            assertNotNull(skill, "Chaque compétence devrait être non-null");
        }

        assertEquals(4, skills.length, "Le Paladin devrait avoir 4 compétences");
    }

    @Test
    void testgetDescription(){
        Skills[] skills = paladin.getSkills();
        for (Skills skill : skills) {
            String description = skill.getDescription();
            assertNotNull(description, "La description de la compétence ne devrait pas être null");
            assertFalse(description.isEmpty(), "La description de la compétence ne devrait pas être vide");
        }
    }

    @Test
    void testgetDamage(){
        Skills[] skills = paladin.getSkills();
        for (Skills skill : skills) {
            int damage = skill.getDamage();
            assertEquals(damage, skill.getDamage(), "Le dommage de la compétence devrait être correct");
        }
    }

    @Test
    void testUseSkillSuccess() {
        List<Character> targets = new ArrayList<>();
        targets.add(new Mage(1));

        Skills skill = paladin.getSkills()[0];
        int manaAvant = paladin.getMana();
        int hpCibleAvant = targets.get(0).getHp();

        boolean success = paladin.useSkill(skill, targets);

        assertTrue(success, "L'utilisation de la compétence devrait réussir");

        assertEquals(manaAvant - skill.getManaNeed(), paladin.getMana(), "Le mana devrait être réduit");

        if (skill.getManaNeed() == 0 && skill.getName().equals("Attack")) {
            assertTrue(targets.get(0).getHp() < hpCibleAvant, "La cible devrait avoir perdu des HP");
        }
    }

    @Test
    void testUseSkillInsufficientMana() {
        paladin.setMana(0);

        List<Character> targets = new ArrayList<>();
        targets.add(new Mage(1));

        Skills skill = null;
        for (Skills s : paladin.getSkills()) {
            if (s.getManaNeed() > 0) {
                skill = s;
                break;
            }
        }

        if (skill != null) {
            boolean success = paladin.useSkill(skill, targets);

            assertFalse(success, "L'utilisation de la compétence devrait échouer avec mana insuffisant");
        }
    }

    @Test
    void testUseSkillMultipleTargets() {
        List<Character> targets = new ArrayList<>();
        targets.add(new Mage(1));
        targets.add(new Warrior(1));
        targets.add(new Healer(1));

        Skills multiTargetSkill = null;
        for (Skills s : warrior.getSkills()) {
            if (s.getNbTarget() > 1) {
                multiTargetSkill = s;
                break;
            }
        }

        if (multiTargetSkill != null) {
            warrior.setMana(warrior.getManaMax());

            int nbTargetsToHit = Math.min(multiTargetSkill.getNbTarget(), targets.size());

            boolean success = warrior.useSkill(multiTargetSkill, targets);

            assertTrue(success, "L'utilisation de la compétence multi-cible devrait réussir");

            assertTrue(nbTargetsToHit <= multiTargetSkill.getNbTarget(),
                "Le nombre de cibles touchées ne devrait pas dépasser le nbTarget de la compétence");
            assertTrue(nbTargetsToHit <= targets.size(),
                "Le nombre de cibles touchées ne devrait pas dépasser le nombre de cibles disponibles");
        }
    }

    @Test
    void testUseSkillEmptyTargetList() {
        List<Character> targets = new ArrayList<>();

        Skills skill = paladin.getSkills()[0];

        paladin.setMana(paladin.getManaMax());

        boolean success = paladin.useSkill(skill, targets);

        assertTrue(success, "L'utilisation devrait réussir même avec une liste vide");
    }

}
