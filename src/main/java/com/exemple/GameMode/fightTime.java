package com.exemple.GameMode;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import com.exemple.character.Ally;
import com.exemple.character.Ennemies;
import com.exemple.character.Skills;
import com.exemple.character.Skills.*;
import com.exemple.character.Character;
import com.exemple.Main;
import javafx.application.Platform;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

public class fightTime {

    protected List<Ally> playerTeam = new ArrayList<>();
    protected List<Ennemies> ennemiesList = new ArrayList<>();
    protected List<Character> fightOrder = new ArrayList<>();
    protected int currentTurn = 0;
    protected CombatState combatState = CombatState.IN_PROGRESS;
    private Main mainApp;

    public void setMainApp(Main mainApp) {
        this.mainApp = mainApp;
    }

    public enum CombatState {
        PLAYER_TURN,
        ENEMY_TURN,
        PLAYER_WIN,
        PLAYER_LOSE,
        IN_PROGRESS
    }
    /** Get la liste des alliés **/
    public List<Ally> getPlayerTeam() {
        return playerTeam;
    }
    /** Get la liste des ennemies **/
    public List<Ennemies> getEnnemiesList() {
        return ennemiesList;
    }
    /** Get la liste de l'ordre du tours par tours **/
    public List<Character> getFightOrder() {
        return fightOrder;
    }
    /** Get l'état du combat **/
    public CombatState getCombatState() {
        return combatState;
    }
    /** Get celui qui doit jouer (alliés / ennemies) **/
    public Character getCurrentCharacterTurn() {
        if (fightOrder.isEmpty()) {
            return null;
        }
        if (currentTurn >= fightOrder.size()) {
            return null;
        }
        return fightOrder.get(currentTurn);
    }

    /** Défini l'ordre de jeu en alternant alliés et ennemis par niveau **/
    public void setFightOrder() {
        List<Ally> sortedPlayers = new ArrayList<>(playerTeam);
        List<Ennemies> sortedEnemies = new ArrayList<>(ennemiesList);
        sortedPlayers.sort(Comparator.comparingInt(Character::getLevel).reversed());
        sortedEnemies.sort(Comparator.comparingInt(Character::getLevel).reversed());

        fightOrder.clear();
        int maxSize = Math.max(sortedPlayers.size(), sortedEnemies.size());

        for (int i = 0; i < maxSize; i++) {
            if (i < sortedPlayers.size()) {
                fightOrder.add(sortedPlayers.get(i));
            }
            if (i < sortedEnemies.size()) {
                fightOrder.add(sortedEnemies.get(i));
            }
        }
    }

    /** Passe au tour suivant et vérifie victoire/défaite **/
    public void nextTurn() {
        currentTurn++;
        if (currentTurn >= fightOrder.size()) {
            currentTurn = 0;
        }

        if (playerTeam.isEmpty()) {
            combatState = CombatState.PLAYER_LOSE;
            return;
        }
        if (ennemiesList.isEmpty()) {
            combatState = CombatState.PLAYER_WIN;
            return;
        }

        // Déterminer l'état en fonction du personnage actuel
        Character current = getCurrentCharacterTurn();
        if (current instanceof Ally) {
            combatState = CombatState.PLAYER_TURN;
        } else {
            combatState = CombatState.ENEMY_TURN;
        }
    }

    /** Exécute une action de combat **/
    public void executeAction(Character actor, Skills skill, List<? extends Character> targets) {
        if (actor == null || targets == null || targets.isEmpty() || skill == null) return;
        actor.useSkill(skill, targets);
        checkDeaths();
        actor.setMana(actor.getMana() + 2);

        if (mainApp != null) {
            Platform.runLater(() -> mainApp.updateCombat());
        }
    }

    /** Retire les personnages morts **/
    public void checkDeaths() {
        List<Ally> deadAllies = new ArrayList<>();
        List<Ennemies> deadEnemies = new ArrayList<>();

        for (Ally ally : playerTeam) {
            if (ally.getHp() <= 0) {
                deadAllies.add(ally);
            }
        }
        for (Ennemies enemy : ennemiesList) {
            if (enemy.getHp() <= 0) {
                deadEnemies.add(enemy);
            }
        }

        for (Ally ally : deadAllies) {
            playerTeam.remove(ally);
            fightOrder.remove(ally);
        }
        for (Ennemies enemy : deadEnemies) {
            ennemiesList.remove(enemy);
            fightOrder.remove(enemy);
        }
    }

    /** IA simple pour le tour des ennemis **/
    public void autoPlayEnemyTurn() {
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {
            Character currentEnemy = getCurrentCharacterTurn();

            if (!(currentEnemy instanceof Ennemies)) {
                return;
            }

            if (playerTeam.isEmpty()) {
                return;
            }

            Skills[] skills = currentEnemy.getSkills();
            List<Skills> availableSkills = new ArrayList<>();

            // Parcourir tous les skills pour trouver ceux utilisables
            if (skills != null) {
                for (Skills skill : skills) {
                    if (skill != null && currentEnemy.getMana() >= skill.getManaNeed()) {
                        availableSkills.add(skill);
                    }
                }
            }

            if (availableSkills.isEmpty()) {
                return;
            }

            java.util.Random random = new java.util.Random();
            Skills chosenSkill = availableSkills.get(random.nextInt(availableSkills.size()));

            List<Character> targets = new ArrayList<>();
            Ally targetAlly = playerTeam.get(0);
            targets.add(targetAlly);

            executeAction(currentEnemy, chosenSkill, targets);
        });
        pause.play();
    }

    /** Lance le combat et initialise tout **/
    public void startFight() {
        currentTurn = 0;
        combatState = CombatState.IN_PROGRESS;
        setFightOrder();

        Character current = getCurrentCharacterTurn();
        if (current instanceof Ally) {
            combatState = CombatState.PLAYER_TURN;
        } else {
            combatState = CombatState.ENEMY_TURN;
        }
    }


}