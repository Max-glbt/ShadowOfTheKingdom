package com.exemple.GameMode;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Random;
import com.exemple.character.Ally;
import com.exemple.character.Ennemies;
import com.exemple.character.enemies.Ennemie1;
import com.exemple.character.enemies.Ennemie2;
import com.exemple.character.enemies.Ennemie3;
import com.exemple.character.enemies.Ennemie4;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import com.exemple.Main;
import javafx.application.Platform;
import javafx.animation.PauseTransition;
import javafx.util.Duration;
import com.exemple.GameMode.UiFight.DisplayActionTchat;
import com.exemple.GameMode.UiFight.DamageDisplay;
import com.exemple.GameMode.UiFight.SpritesDisplay;
import javafx.scene.media.Media;
import javafx.scene.media.MediaPlayer;
import javafx.scene.image.Image;
import java.io.File;

public class fightTime {

    private final List<Ally> playerTeam = new ArrayList<>();
    private final List<Ennemies> ennemiesList = new ArrayList<>();
    private final List<Character> fightOrder = new ArrayList<>();
    private int currentTurn = 0;
    private CombatState combatState = CombatState.PLAYER_TURN;
    private Main mainApp;
    private DisplayActionTchat actionChat;
    private DamageDisplay damageDisplay;
    private SpritesDisplay spritesDisplay;
    private MediaPlayer MusicPlayer;

    public enum CombatState { PLAYER_TURN, ENEMY_TURN }

    public void setMainApp(Main mainApp) { this.mainApp = mainApp; }
    public void setActionChat(DisplayActionTchat actionChat) { this.actionChat = actionChat; }
    public void setDamageDisplay(DamageDisplay damageDisplay) { this.damageDisplay = damageDisplay; }
    public void setSpritesDisplay(SpritesDisplay spritesDisplay) { this.spritesDisplay = spritesDisplay; }

    public List<Ally> getPlayerTeam() { return playerTeam; }
    public List<Ennemies> getEnnemiesList() { return ennemiesList; }
    public List<Character> getFightOrder() { return fightOrder; }
    public CombatState getCombatState() { return combatState; }

    public Character getCurrentCharacterTurn() {
        return (fightOrder.isEmpty() || currentTurn >= fightOrder.size()) ? null : fightOrder.get(currentTurn);
    }

    public void setPLayerTeam(List<Ally> playerTeam) {
        this.playerTeam.clear();
        this.playerTeam.addAll(playerTeam);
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
            if (i < sortedPlayers.size()) fightOrder.add(sortedPlayers.get(i));
            if (i < sortedEnemies.size()) fightOrder.add(sortedEnemies.get(i));
        }
    }

    /** Passe au tour suivant et vérifie victoire/défaite **/
    public void nextTurn() {

        Character current = getCurrentCharacterTurn();
        if (current != null && current.isStunned()) {
            current.setStunned(false);
            nextTurn();
        }

        if (++currentTurn >= fightOrder.size()) currentTurn = 0;

        if (playerTeam.isEmpty()) {
            Platform.runLater(() -> mainApp.switchToDefeat());
            return;
        }
        if (ennemiesList.isEmpty()) {
            Platform.runLater(() -> mainApp.switchToVictory());
            return;
        }

        current = getCurrentCharacterTurn();
        combatState = (current instanceof Ally) ? CombatState.PLAYER_TURN : CombatState.ENEMY_TURN;

        if (current != null && current.isStunned()) {
            String name = current instanceof Ally ? ((Ally) current).getName() : current.getClass().getSimpleName();
            actionChat.addMessage(name + " est étourdi et ne peut pas agir !");

            PauseTransition pause = new PauseTransition(Duration.seconds(1));
            pause.setOnFinished(event -> nextTurn());
            pause.play();
        }
    }

    /** Exécute une action de combat **/
    public void executeAction(Character actor, Skills skill, List<? extends Character> targets) {
        if (actor == null || targets == null || targets.isEmpty() || skill == null) return;

        if (skill.getName().equals("Swap")) {
            if (actor instanceof Ally && !targets.isEmpty() && targets.get(0) instanceof Ally) {
                executeSwap((Ally) actor, (Ally) targets.get(0));
                String musicFile = "src/main/resources/assets/sound/swap3.m4a";
                Media sound = new Media(new File(musicFile).toURI().toString());
                MusicPlayer = new MediaPlayer(sound);
                MusicPlayer.play();
                System.out.println("Play music swap");
            }
            return;
        }

        if (skill.getName().equals("Give mana")){

        }

        String actorName = actor instanceof Ally ? ((Ally) actor).getName() : actor.getClass().getSimpleName();

        List<? extends Character> actualTargets = targets;
        if (skill.getName().equals("Give mana") || skill.getName().equals("Give heal") ||
                skill.getName().equals("Give shield") || skill.getName().equals("Give heal zone")) {
            actualTargets = (actor instanceof Ally) ? playerTeam : ennemiesList;
        }

        List<Integer> hpBefore = new ArrayList<>();
        int nbTargets = Math.min(skill.getNbTarget(), actualTargets.size());
        for (int i = 0; i < nbTargets; i++) {
            hpBefore.add(actualTargets.get(i).getHp());
        }

        if (!actor.useSkill(skill, actualTargets)) {
            actionChat.addMessage(actorName + " n'a pas assez de mana pour " + skill.getName() + " !");
            return;
        }

        for (int i = 0; i < nbTargets; i++) {
            int hpDiff = hpBefore.get(i) - actualTargets.get(i).getHp();
            if (hpDiff != 0 && damageDisplay != null && spritesDisplay != null) {
                damageDisplay.showDamage(hpDiff, spritesDisplay.getCharacterX(actualTargets.get(i)), 240);
            }
        }

        actionChat.addMessage(actorName + " utilise " + skill.getName());
        checkDeaths();
        actor.setMana(actor.getMana() + 2);
        Platform.runLater(() -> mainApp.updateCombat());
    }

    /** Swap les 2 alliés **/
    private void executeSwap(Ally ally1, Ally ally2) {
        int idx1 = playerTeam.indexOf(ally1);
        int idx2 = playerTeam.indexOf(ally2);
        if (idx1 == -1 || idx2 == -1) return;

        playerTeam.set(idx1, ally2);
        playerTeam.set(idx2, ally1);

        int fIdx1 = fightOrder.indexOf(ally1);
        int fIdx2 = fightOrder.indexOf(ally2);
        if (fIdx1 != -1 && fIdx2 != -1) {
            fightOrder.set(fIdx1, ally2);
            fightOrder.set(fIdx2, ally1);
        }

        Platform.runLater(() -> mainApp.updateCombat());
    }

    /** Retire les personnages morts **/
    private void checkDeaths() {
        playerTeam.removeIf(ally -> {
            if (ally.getHp() <= 0) {
                ally.setDead(true); // MODIFICATION : Marquer l'allié comme mort définitivement
                actionChat.addMessage(ally.getName() + " est mort !");
                fightOrder.remove(ally);
                return true;
            }
            return false;
        });

        ennemiesList.removeIf(enemy -> {
            if (enemy.getHp() <= 0) {
                actionChat.addMessage(enemy.getClass().getSimpleName() + " est mort !");
                fightOrder.remove(enemy);
                return true;
            }
            return false;
        });
    }

    /** IA simple pour le tour des ennemis **/
    public void autoPlayEnemyTurn() {
        PauseTransition pause = new PauseTransition(Duration.seconds(2));
        pause.setOnFinished(event -> {
            Character enemy = getCurrentCharacterTurn();
            if (!(enemy instanceof Ennemies) || enemy.getSkills() == null) return;

            List<Skills> availableSkills = new ArrayList<>();
            for (Skills skill : enemy.getSkills()) {
                if (skill != null && enemy.getMana() >= skill.getManaNeed()) {
                    availableSkills.add(skill);
                }
            }

            if (!availableSkills.isEmpty() && !playerTeam.isEmpty()) {
                Skills chosenSkill = availableSkills.get(new java.util.Random().nextInt(availableSkills.size()));
                List<Character> targets = new ArrayList<>();
                targets.add(playerTeam.get(0));
                executeAction(enemy, chosenSkill, targets);
            }
        });
        pause.play();
    }

    public List<Ennemies> getLevelEnemies(int week) {
        List<Ennemies> levelEnemies = new ArrayList<>();
        Random random = new Random();

        int level1 = week + random.nextInt(4) + 2;
        int level2 = week + random.nextInt(4) + 2;
        int level3 = week + random.nextInt(4) + 2;
        int level4 = week + random.nextInt(4) + 2;

        levelEnemies.add(new Ennemie1(level1, new Image("/assets/ennemie1.png")));
        levelEnemies.add(new Ennemie2(level2, new Image("/assets/ennemie2.png")));
        levelEnemies.add(new Ennemie3(level3, new Image("/assets/ennemie3.png")));
        levelEnemies.add(new Ennemie4(level4, new Image("/assets/ennemie4.png")));

        return levelEnemies;
    }

    /** Lance le combat **/
    public void startFight() {
        currentTurn = 0;
        setFightOrder();
        Character current = getCurrentCharacterTurn();
        combatState = (current instanceof Ally) ? CombatState.PLAYER_TURN : CombatState.ENEMY_TURN;
    }

    public void clearFight() {
        playerTeam.clear();
        ennemiesList.clear();
        fightOrder.clear();
        currentTurn = 0;
        combatState = CombatState.PLAYER_TURN;
    }
}