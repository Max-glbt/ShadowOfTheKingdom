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

public class DisplayActionTchat {

    private Group combatRoot;
    private Group tchatPanel;
    private List<String> tchatMessages = new ArrayList<>();
    private static final int MAX_MESSAGES = 10;
    private static final int TCHAT_WIDTH = 450;
    private static final int TCHAT_HEIGHT = 250;
    private static final int TCHAT_X = 1280;
    private static final int TCHAT_Y = 54;

    public DisplayActionTchat(Group combatRoot) {
        this.combatRoot = combatRoot;
        createTchatPanel();
    }

    private void createTchatPanel() {
        tchatPanel = new Group();

        Rectangle background = new Rectangle(TCHAT_WIDTH, TCHAT_HEIGHT);
        background.setX(TCHAT_X);
        background.setY(TCHAT_Y);
        background.setFill(Color.rgb(0, 0, 0, 0.3));

        tchatPanel.getChildren().add(background);
        combatRoot.getChildren().add(tchatPanel);
    }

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

        int yOffset = TCHAT_Y + 15;

        for (String message : tchatMessages) {
            Text messageText = new Text(message);
            messageText.setX(TCHAT_X + 15);
            messageText.setY(yOffset);
            messageText.setFont(Font.font("Arial", FontWeight.NORMAL, 14));
            messageText.setFill(Color.WHITE);
            messageText.setWrappingWidth(TCHAT_WIDTH - 30);

            tchatPanel.getChildren().add(messageText);

            yOffset += 25;
        }
    }

    public void clearMessages() {
        tchatMessages.clear();
        refreshDisplay();
    }

    public void hide() {
        tchatPanel.getChildren().clear();
        tchatPanel.setVisible(false);
    }

    public void show() {
        tchatPanel.setVisible(true);
        refreshDisplay();
    }
}