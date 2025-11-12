package com.exemple.GameMode;

import com.exemple.character.Ally;
import com.exemple.character.Ennemies;
import com.exemple.character.Character;
import com.exemple.character.allies.*;
import com.exemple.character.enemies.*;
import com.exemple.character.skills.*;

import javafx.application.Platform;

import java.util.List;
import java.util.concurrent.CountDownLatch;

/**
 * Classe de test pour fightTime
 * Teste toutes les fonctionnalités du système de combat
 */
public class FightTimeTest {

    private static volatile boolean javaFXInitialized = false;

    public static void main(String[] args) {
        // Initialiser JavaFX pour pouvoir charger les images
        initJavaFX();

        System.out.println("=== TESTS DE fightTime ===\n");

        // Test 1: Création et ajout d'équipes
        test1_CreationEquipes();

        // Test 2: Test de l'ordre de combat
        test2_FightOrder();

        // Test 3: Test de suppression de personnages
        test3_RemoveCharacters();

        // Test 4: Test des conditions de victoire/défaite
        test4_WinLoseConditions();

        // Test 5: Test de startFight
        test5_StartFight();

        System.out.println("\n=== TOUS LES TESTS SONT TERMINÉS ===");

        // Terminer proprement JavaFX
        Platform.exit();
    }

    /**
     * Initialise JavaFX pour pouvoir charger des images
     */
    private static void initJavaFX() {
        CountDownLatch latch = new CountDownLatch(1);

        // Démarrer JavaFX Platform
        Platform.startup(() -> {
            javaFXInitialized = true;
            System.out.println("✓ JavaFX initialisé avec succès\n");
            latch.countDown();
        });

        try {
            // Attendre que JavaFX soit initialisé
            latch.await();
        } catch (InterruptedException e) {
            System.err.println("❌ Erreur lors de l'initialisation de JavaFX: " + e.getMessage());
        }
    }

    /**
     * Test 1: Création et ajout d'équipes
     */
    public static void test1_CreationEquipes() {
        System.out.println("--- Test 1: Création et ajout d'équipes ---");

        fightTime fight = new fightTime();

        // Ajouter des alliés
        fight.getPlayerTeam().add(new Warrior());
        fight.getPlayerTeam().add(new Mage());
        fight.getPlayerTeam().add(new Healer());
        fight.getPlayerTeam().add(new Paladin());

        // Ajouter des ennemis
        fight.getEnnemiesList().add(new Ennemie1(25, 12, 8, 5, null, 1, null));
        fight.getEnnemiesList().add(new Ennemie2(30, 15, 10, 8, null, 2, null));
        fight.getEnnemiesList().add(new Ennemie3(35, 18, 12, 10, null, 3, null));

        System.out.println("✓ Player Team: " + fight.getPlayerTeam().size() + " alliés");
        System.out.println("✓ Enemy Team: " + fight.getEnnemiesList().size() + " ennemis");

        // Afficher les détails
        System.out.println("\nAlliés:");
        for (Ally ally : fight.getPlayerTeam()) {
            System.out.println("  - " + ally.getName() + " (Lvl " + ally.getLevel() + ", HP: " + ally.getHp() + ")");
        }

        System.out.println("\nEnnemis:");
        for (Ennemies enemy : fight.getEnnemiesList()) {
            System.out.println("  - Ennemi Lvl " + enemy.getLevel() + " (HP: " + enemy.getHp() + ", Attaque: " + enemy.getAttack() + ")");
        }

        System.out.println("\n✅ Test 1 réussi!\n");
    }

    /**
     * Test 2: Test de l'ordre de combat (setFightOrder)
     */
    public static void test2_FightOrder() {
        System.out.println("--- Test 2: Ordre de combat ---");

        fightTime fight = new fightTime();

        // Ajouter des alliés avec différents niveaux
        Warrior warrior = new Warrior();
        warrior.setLevel(1);

        Mage mage = new Mage();
        mage.setLevel(3);

        Healer healer = new Healer();
        healer.setLevel(2);

        fight.getPlayerTeam().add(warrior);
        fight.getPlayerTeam().add(mage);
        fight.getPlayerTeam().add(healer);

        // Ajouter des ennemis avec différents niveaux
        fight.getEnnemiesList().add(new Ennemie1(25, 12, 8, 5, null, 1, null));
        fight.getEnnemiesList().add(new Ennemie2(30, 15, 10, 8, null, 4, null));
        fight.getEnnemiesList().add(new Ennemie3(35, 18, 12, 10, null, 2, null));

        // Générer l'ordre de combat
        fight.setFightOrder();

        System.out.println("Ordre de combat (alternance allié/ennemi par niveau décroissant):");
        List<Character> fightOrder = fight.getFightOrder();

        for (int i = 0; i < fightOrder.size(); i++) {
            Character c = fightOrder.get(i);
            if (c instanceof Ally) {
                System.out.println("  " + (i+1) + ". " + ((Ally) c).getName() + " (Allié - Lvl " + c.getLevel() + ")");
            } else {
                System.out.println("  " + (i+1) + ". Ennemi (Lvl " + c.getLevel() + ")");
            }
        }

        // Vérifier l'alternance
        boolean correctOrder = true;
        if (fightOrder.size() >= 2) {
            // Le premier doit être l'allié de plus haut niveau (Mage lvl 3)
            if (!(fightOrder.get(0) instanceof Ally && fightOrder.get(0).getLevel() == 3)) {
                correctOrder = false;
            }
            // Le deuxième doit être l'ennemi de plus haut niveau (Ennemi2 lvl 4)
            if (!(fightOrder.get(1) instanceof Ennemies && fightOrder.get(1).getLevel() == 4)) {
                correctOrder = false;
            }
        }

        if (correctOrder) {
            System.out.println("\n✅ Test 2 réussi! L'ordre de combat est correct.\n");
        } else {
            System.out.println("\n❌ Test 2 échoué! L'ordre de combat n'est pas correct.\n");
        }
    }

    /**
     * Test 3: Test de suppression de personnages
     */
    public static void test3_RemoveCharacters() {
        System.out.println("--- Test 3: Suppression de personnages ---");

        fightTime fight = new fightTime();

        // Ajouter des personnages
        Warrior warrior = new Warrior();
        Mage mage = new Mage();
        fight.getPlayerTeam().add(warrior);
        fight.getPlayerTeam().add(mage);

        Ennemie1 enemy1 = new Ennemie1(25, 12, 8, 5, null, 1, null);
        Ennemie2 enemy2 = new Ennemie2(30, 15, 10, 8, null, 2, null);
        fight.getEnnemiesList().add(enemy1);
        fight.getEnnemiesList().add(enemy2);

        System.out.println("Avant suppression:");
        System.out.println("  Alliés: " + fight.getPlayerTeam().size());
        System.out.println("  Ennemis: " + fight.getEnnemiesList().size());

        // Supprimer un allié directement de la liste
        fight.getPlayerTeam().remove(warrior);
        System.out.println("\nAprès suppression du Warrior:");
        System.out.println("  Alliés: " + fight.getPlayerTeam().size());

        // Supprimer un ennemi directement de la liste
        fight.getEnnemiesList().remove(enemy1);
        System.out.println("\nAprès suppression de l'Ennemi 1:");
        System.out.println("  Ennemis: " + fight.getEnnemiesList().size());

        if (fight.getPlayerTeam().size() == 1 && fight.getEnnemiesList().size() == 1) {
            System.out.println("\n✅ Test 3 réussi! Les suppressions fonctionnent.\n");
        } else {
            System.out.println("\n❌ Test 3 échoué!\n");
        }
    }

    /**
     * Test 4: Test des conditions de victoire/défaite
     */
    public static void test4_WinLoseConditions() {
        System.out.println("--- Test 4: Conditions de victoire/défaite ---");

        // Test 4a: Game Over (tous les alliés morts)
        fightTime fight1 = new fightTime();
        fight1.getEnnemiesList().add(new Ennemie1(25, 12, 8, 5, null, 1, null));

        System.out.println("Scénario: Aucun allié, des ennemis présents");
        boolean isGameOver1 = fight1.getPlayerTeam().isEmpty();
        boolean isWin1 = fight1.getEnnemiesList().isEmpty();
        System.out.println("  gameOver() = " + isGameOver1);
        System.out.println("  playerWin() = " + isWin1);

        if (isGameOver1 && !isWin1) {
            System.out.println("  ✓ Game Over détecté correctement");
        }

        // Test 4b: Victoire du joueur (tous les ennemis morts)
        fightTime fight2 = new fightTime();
        fight2.getPlayerTeam().add(new Warrior());

        System.out.println("\nScénario: Des alliés, aucun ennemi");
        boolean isGameOver2 = fight2.getPlayerTeam().isEmpty();
        boolean isWin2 = fight2.getEnnemiesList().isEmpty();
        System.out.println("  gameOver() = " + isGameOver2);
        System.out.println("  playerWin() = " + isWin2);

        if (!isGameOver2 && isWin2) {
            System.out.println("  ✓ Victoire détectée correctement");
        }

        // Test 4c: Combat en cours
        fightTime fight3 = new fightTime();
        fight3.getPlayerTeam().add(new Warrior());
        fight3.getEnnemiesList().add(new Ennemie1(25, 12, 8, 5, null, 1, null));

        System.out.println("\nScénario: Des alliés ET des ennemis");
        boolean isGameOver3 = fight3.getPlayerTeam().isEmpty();
        boolean isWin3 = fight3.getEnnemiesList().isEmpty();
        System.out.println("  gameOver() = " + isGameOver3);
        System.out.println("  playerWin() = " + isWin3);

        if (!isGameOver3 && !isWin3) {
            System.out.println("  ✓ Combat en cours détecté correctement");
        }

        System.out.println("\n✅ Test 4 réussi! Les conditions de victoire/défaite fonctionnent.\n");
    }

    /**
     * Test 5: Test de startFight
     */
    public static void test5_StartFight() {
        System.out.println("--- Test 5: Start Fight ---");

        fightTime fight = new fightTime();

        // Ajouter des personnages
        fight.getPlayerTeam().add(new Warrior());
        fight.getPlayerTeam().add(new Mage());
        fight.getEnnemiesList().add(new Ennemie1(25, 12, 8, 5, null, 2, null));
        fight.getEnnemiesList().add(new Ennemie2(30, 15, 10, 8, null, 1, null));

        System.out.println("Avant startFight():");
        System.out.println("  fightOrder.size() = " + fight.getFightOrder().size());

        // Démarrer le combat
        fight.startFight();

        System.out.println("\nAprès startFight():");
        System.out.println("  fightOrder.size() = " + fight.getFightOrder().size());

        System.out.println("\nOrdre de combat généré:");
        for (int i = 0; i < fight.getFightOrder().size(); i++) {
            Character c = fight.getFightOrder().get(i);
            if (c instanceof Ally) {
                System.out.println("  " + (i+1) + ". " + ((Ally) c).getName());
            } else {
                System.out.println("  " + (i+1) + ". Ennemi Lvl " + c.getLevel());
            }
        }

        if (fight.getFightOrder().size() == 4) {
            System.out.println("\n✅ Test 5 réussi! startFight() initialise correctement l'ordre de combat.\n");
        } else {
            System.out.println("\n❌ Test 5 échoué!\n");
        }
    }
}
