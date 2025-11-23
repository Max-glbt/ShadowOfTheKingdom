package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import com.exemple.GameMode.fightTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe pour afficher le tchat des actions de combat.
 */
public class DisplayActionTchat {

    private Group combatRoot;
    private Group tchatPanel;
    private List<String> tchatMessages = new ArrayList<>();
    private static final int MAX_MESSAGES = 10;
    private static final int TCHAT_WIDTH = 180;
    private static final int TCHAT_HEIGHT = 150;
    private static final int TCHAT_X = 1080;
    private static final int TCHAT_Y = 40;
    private static final int PADDING = 10;
    private static final int LINE_HEIGHT = 15;
    private static final int FONT_SIZE = 9;

    /**
     * Constructeur.
     * @param combatRoot Le groupe racine du combat
     */
    public DisplayActionTchat(Group combatRoot) {
        this.combatRoot = combatRoot;
        createTchatPanel();
    }

    private void createTchatPanel() {
        tchatPanel = new Group();

        Rectangle background = new Rectangle(TCHAT_WIDTH, TCHAT_HEIGHT);
        background.setX(TCHAT_X);
        background.setY(TCHAT_Y);
        background.setFill(Color.rgb(0, 0, 0, 0.7));

        tchatPanel.getChildren().add(background);
        combatRoot.getChildren().add(tchatPanel);
    }

    /**
     * Ajoute un message au tchat.
     * @param text Le message à ajouter
     */
    public void addMessage(String text) {
        tchatMessages.add(text);

        if (tchatMessages.size() > MAX_MESSAGES) {
            tchatMessages.remove(0);
        }

        refreshDisplay();
    }

    private void refreshDisplay() {
        while (tchatPanel.getChildren().size() > 1) {
            tchatPanel.getChildren().remove(1);
        }

        int currentY = TCHAT_Y + PADDING;

        for (String message : tchatMessages) {
            Text messageText = new Text(message);
            messageText.setX(TCHAT_X + PADDING);
            messageText.setY(currentY);
            messageText.setFont(Font.font("Arial", FontWeight.NORMAL, FONT_SIZE));
            messageText.setFill(Color.WHITE);
            messageText.setWrappingWidth(TCHAT_WIDTH - (2 * PADDING));

            tchatPanel.getChildren().add(messageText);

            currentY += LINE_HEIGHT;
        }
    }

    /**
     * Efface tous les messages.
     */
    public void clearMessages() {
        tchatMessages.clear();
        refreshDisplay();
    }

    /**
     * Cache le tchat.
     */
    public void hide() {
        tchatPanel.getChildren().clear();
        tchatPanel.setVisible(false);
    }

    public void show() {
        tchatPanel.setVisible(true);
        refreshDisplay();
    }
}