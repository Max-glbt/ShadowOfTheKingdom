package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import com.exemple.GameMode.fightTime;
import com.exemple.character.Ally;
import com.exemple.character.Ennemies;
import com.exemple.character.Character;

/**
 * Classe pour mettre à jour l'indicateur de tour.
 */
public class IndicatorTurnUpdate {

    private fightTime combatLogic;
    private Group combatRoot;
    private Rectangle turnIndicator;
    private DisplayCurrentInfoAlly displayInfoAlly;

    /**
     * Constructeur.
     * @param combatLogic La logique de combat
     * @param combatRoot Le groupe racine du combat
     * @param turnIndicator L'indicateur de tour
     * @param displayInfoAlly L'affichage des infos d'allié
     */
    public IndicatorTurnUpdate(fightTime combatLogic, Group combatRoot, Rectangle turnIndicator, DisplayCurrentInfoAlly displayInfoAlly) {
        this.combatLogic = combatLogic;
        this.combatRoot = combatRoot;
        this.turnIndicator = turnIndicator;
        this.displayInfoAlly = displayInfoAlly;
    }

    /**
     * Met à jour l'indicateur de tour.
     */
    public void updateTurnIndicator() {
        Character current = combatLogic.getCurrentCharacterTurn();
        if (current == null) {
            return;
        }

        if (current instanceof Ally) {
            int index = combatLogic.getPlayerTeam().indexOf((Ally) current);
            if (index >= 0) {
                int visualIndex = combatLogic.getPlayerTeam().size() - 1 - index;
                turnIndicator.setX(110 + (visualIndex * 120));
                turnIndicator.setY(425);
                turnIndicator.setWidth(70);
                turnIndicator.setHeight(2.5);
                turnIndicator.setVisible(true);
            }
            displayInfoAlly.displayInfoAlly((Ally) current);
        } else if (current instanceof Ennemies) {
            int index = combatLogic.getEnnemiesList().indexOf((Ennemies) current);
            if (index >= 0) {
                turnIndicator.setX(800 + (index * 120));
                turnIndicator.setY(425);
                turnIndicator.setWidth(60);
                turnIndicator.setHeight(2.5);
                turnIndicator.setVisible(true);
            }
            displayInfoAlly.hideSkillPanel();
        }
    }

    /**
     * Cache l'indicateur.
     */
    public void hide() {
        turnIndicator.setVisible(false);
    }
}
