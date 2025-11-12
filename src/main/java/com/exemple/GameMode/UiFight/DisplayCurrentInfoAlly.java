package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.shape.Rectangle;
import javafx.scene.shape.Circle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import com.exemple.character.Ally;
import com.exemple.character.Skills;
import com.exemple.GameMode.fightTime;

public class DisplayCurrentInfoAlly {

    private Group combatRoot;
    private Group uiPanel;
    private fightTime combatLogic;

    public DisplayCurrentInfoAlly(Group combatRoot, fightTime combatLogic) {
        this.combatRoot = combatRoot;
        this.combatLogic = combatLogic;
    }

    public void displayInfoAlly(Ally ally) {
        if (uiPanel != null) {
            combatRoot.getChildren().remove(uiPanel);
        }
        uiPanel = new Group();

        ImageView panelBackground = new ImageView(new Image("/assets/interface-combat.png"));
        panelBackground.setFitWidth(1000);
        panelBackground.setFitHeight(220);
        panelBackground.setX(390);
        panelBackground.setY(820);
        uiPanel.getChildren().add(panelBackground);

        Text nameText = new Text(ally.getName());
        nameText.setX(650);
        nameText.setY(898);
        nameText.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        nameText.setFill(Color.WHITE);
        uiPanel.getChildren().add(nameText);

        Text hpText = new Text("HP: " + ally.getHp());
        hpText.setX(650);
        hpText.setY(933);
        hpText.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        hpText.setFill(Color.WHITE);
        uiPanel.getChildren().add(hpText);

        Text manaText = new Text("Mana: " + ally.getMana() + " / 12");
        manaText.setX(650);
        manaText.setY(968);
        manaText.setFont(Font.font("Arial", FontWeight.BOLD, 16));
        manaText.setFill(Color.WHITE);
        uiPanel.getChildren().add(manaText);

        Skills[] skills = ally.getSkills();
        int startX = 779;
        int skillY = 882;
        int skillSize = 99;
        double spacing = 135.5;

        for (int i = 0; i < skills.length; i++) {
            Skills skill = skills[i];
            double skillX = startX + (i * spacing);

            if (i == 0 && skill.getName().equals("Attack")) {
                Circle skillCircle = new Circle(skillX + skillSize/2, skillY + skillSize/2, skillSize/2);
                skillCircle.setFill(Color.rgb(60, 60, 60));
                skillCircle.setOnMouseClicked(e -> {
                    if (!combatLogic.getEnnemiesList().isEmpty()) {
                        combatLogic.executeAction(ally, skill, combatLogic.getEnnemiesList());
                    }
                });
                uiPanel.getChildren().add(skillCircle);

                if (skill.getIcone() != null) {
                    ImageView icon = new ImageView(skill.getIcone());
                    icon.setFitWidth(99);
                    icon.setFitHeight(99);
                    icon.setX(skillX);
                    icon.setY(skillY);

                    uiPanel.getChildren().add(icon);
                }

            } else {
                Rectangle skillRect = new Rectangle(skillSize, skillSize);
                skillRect.setX(skillX);
                skillRect.setY(skillY);
                skillRect.setFill(Color.rgb(60, 60, 60));
                skillRect.setOnMouseClicked(e -> {
                    if (!combatLogic.getEnnemiesList().isEmpty()) {
                        combatLogic.executeAction(ally, skill, combatLogic.getEnnemiesList());
                    }
                });
                uiPanel.getChildren().add(skillRect);

                if (skill.getIcone() != null) {
                    ImageView icon = new ImageView(skill.getIcone());
                    icon.setFitWidth(99);
                    icon.setFitHeight(99);
                    icon.setX(skillX);
                    icon.setY(skillY);

                    Circle clip = new Circle(49.5, 49.5, 49.5);
                    icon.setClip(clip);

                    uiPanel.getChildren().add(icon);
                }
            }

            Text manaCost = new Text(String.valueOf(skill.getManaNeed()));
            manaCost.setX(skillX + skillSize - 12);
            manaCost.setY(skillY + skillSize - 5);
            manaCost.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            manaCost.setFill(Color.WHITE);
            uiPanel.getChildren().add(manaCost);
        }

        combatRoot.getChildren().add(uiPanel);
    }

    public void hideSkillPanel() {
        if (uiPanel != null) {
            combatRoot.getChildren().remove(uiPanel);
            uiPanel = null;
        }
    }

    public Group getSkillPanel() {
        return uiPanel;
    }
}
