package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import com.exemple.GameMode.fightTime;
import com.exemple.character.Ally;
import com.exemple.character.Ennemies;
import com.exemple.character.Character;

public class IndicatorTurnUpdate {

    private fightTime combatLogic;
    private Group combatRoot;
    private Rectangle turnIndicator;
    private DisplayCurrentInfoAlly displayInfoAlly;

    public IndicatorTurnUpdate(fightTime combatLogic, Group combatRoot, Rectangle turnIndicator, DisplayCurrentInfoAlly displayInfoAlly) {
        this.combatLogic = combatLogic;
        this.combatRoot = combatRoot;
        this.turnIndicator = turnIndicator;
        this.displayInfoAlly = displayInfoAlly;
    }

    public void updateTurnIndicator() {
        Character current = combatLogic.getCurrentCharacterTurn();
        if (current == null) {
            return;
        }

        if (current instanceof Ally) {
            int index = combatLogic.getPlayerTeam().indexOf((Ally) current);
            if (index >= 0) {
                int visualIndex = combatLogic.getPlayerTeam().size() - 1 - index;
                turnIndicator.setX(160 + (visualIndex * 160));
                turnIndicator.setY(660);
                turnIndicator.setWidth(120);
                turnIndicator.setHeight(3);
                turnIndicator.setVisible(true);
            }
            displayInfoAlly.displayInfoAlly((Ally) current);
        } else if (current instanceof Ennemies) {
            int index = combatLogic.getEnnemiesList().indexOf((Ennemies) current);
            if (index >= 0) {
                turnIndicator.setX(1100 + (index * 160));
                turnIndicator.setY(665);
                turnIndicator.setWidth(120);
                turnIndicator.setVisible(true);
            }
            displayInfoAlly.hideSkillPanel();
        }
    }

    public void hide() {
        turnIndicator.setVisible(false);
    }
}
