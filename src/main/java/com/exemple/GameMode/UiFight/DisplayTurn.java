package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import com.exemple.GameMode.fightTime;
import com.exemple.character.Character;
import com.exemple.character.Ally;
import java.util.List;

/**
 * Classe pour afficher l'ordre des tours de combat.
 */
public class DisplayTurn {

    private Group turnPanel;
    private fightTime combatLogic;

    /**
     * Constructeur.
     * @param combatRoot Le groupe racine du combat
     * @param combatLogic La logique de combat
     */
    public DisplayTurn(Group combatRoot, fightTime combatLogic) {
        this.combatLogic = combatLogic;
        this.turnPanel = new Group();
        combatRoot.getChildren().add(turnPanel);
        updateDisplay();
    }

    /**
     * Met à jour l'affichage de l'ordre des tours.
     */
    public void updateDisplay() {
        turnPanel.getChildren().clear();
        turnPanel.setVisible(true);

        List<Character> fightOrder = combatLogic.getFightOrder();
        if (fightOrder == null || fightOrder.isEmpty()) return;

        int panelHeight = 150;

        Rectangle bg = new Rectangle(20, 40, 180, panelHeight);
        bg.setFill(Color.rgb(0, 0, 0, 0.7));
        turnPanel.getChildren().add(bg);

        Character currentChar = combatLogic.getCurrentCharacterTurn();

        for (int i = 0; i < fightOrder.size(); i++) {
            Character character = fightOrder.get(i);
            boolean isCurrent = (character == currentChar);
            int y = 60 + (i * 15);

            String name = character instanceof Ally ? ((Ally) character).getName() : character.getClass().getSimpleName();
            Text nameText = new Text((isCurrent ? "➤ " : "   ") + name);
            nameText.setX(35);
            nameText.setY(y);
            nameText.setFont(Font.font("Arial", isCurrent ? FontWeight.BOLD : FontWeight.NORMAL, 9));
            nameText.setFill(Color.WHITE);
            turnPanel.getChildren().add(nameText);

            Text levelText = new Text("Niv." + character.getLevel());
            levelText.setX(150);
            levelText.setY(y);
            levelText.setFont(Font.font("Arial", 9));
            levelText.setFill(Color.LIGHTGRAY);
            turnPanel.getChildren().add(levelText);
        }

    }

    /**
     * Cache l'affichage.
     */
    public void hide() {
        turnPanel.getChildren().clear();
        turnPanel.setVisible(false);
    }
}