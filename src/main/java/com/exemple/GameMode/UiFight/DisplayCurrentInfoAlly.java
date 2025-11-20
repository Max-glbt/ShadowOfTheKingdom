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
import java.util.ArrayList;
import java.util.List;

public class DisplayCurrentInfoAlly {

    private Group combatRoot;
    private Group uiPanel;
    private fightTime combatLogic;
    private Ally currentAlly;
    private Skills pendingSwapSkill;
    private boolean isWaitingForSwapTarget = false;
    private SpritesDisplay spritesDisplay;
    private HighlightAllies highlightAllies;

    public DisplayCurrentInfoAlly(Group combatRoot, fightTime combatLogic) {
        this.combatRoot = combatRoot;
        this.combatLogic = combatLogic;
        this.highlightAllies = new HighlightAllies();
    }

    public void setSpritesDisplay(SpritesDisplay spritesDisplay) {
        this.spritesDisplay = spritesDisplay;
    }

    public void displayInfoAlly(Ally ally) {
        if (uiPanel != null) {
            combatRoot.getChildren().remove(uiPanel);
        }
        uiPanel = new Group();

        ImageView panelBackground = new ImageView(new Image("/assets/interface-combat.png"));
        panelBackground.setFitWidth(640);
        panelBackground.setFitHeight(144);
        double centerX = (1280 - 640) / 2;
        panelBackground.setX(centerX);
        panelBackground.setY(500);
        uiPanel.getChildren().add(panelBackground);

        Text nameText = new Text(ally.getName());
        nameText.setX(centerX + 170);
        nameText.setY(553);
        nameText.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        nameText.setFill(Color.web("#E3CBA3"));
        uiPanel.getChildren().add(nameText);

        Text hpText = new Text(ally.getHp() + "");
        hpText.setX(centerX + 170);
        hpText.setY(570);
        hpText.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        hpText.setFill(Color.web("#E3CBA3"));
        uiPanel.getChildren().add(hpText);

        Text manaText = new Text(ally.getMana() + " / 12");
        manaText.setX(centerX + 170);
        manaText.setY(587);
        manaText.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        manaText.setFill(Color.web("#E3CBA3"));
        uiPanel.getChildren().add(manaText);

        Text DefenseText = new Text(ally.getDefense() + "");
        DefenseText.setX(centerX + 170);
        DefenseText.setY(605);
        DefenseText.setFont(Font.font("Arial", FontWeight.BOLD, 11));
        DefenseText.setFill(Color.web("#E3CBA3"));
        uiPanel.getChildren().add(DefenseText);

        Skills[] skills = ally.getSkills();
        double startX = (double)(centerX + 249);
        double skillY = 541.8;
        double skillSize = 63.5;
        double spacing = 87;

        for (int i = 0; i < skills.length; i++) {
            Skills skill = skills[i];
            double skillX = startX + (i * spacing);

            if (skill.getIcone() != null) {
                ImageView icon = new ImageView(skill.getIcone());
                icon.setFitWidth(skillSize);
                icon.setFitHeight(skillSize);
                icon.setLayoutX(skillX);
                icon.setLayoutY(skillY);
                icon.setPreserveRatio(false);

                Circle clip = new Circle(skillSize / 2.0, skillSize / 2.0, skillSize / 2.0);
                icon.setClip(clip);

                icon.setOnMouseClicked(e -> {
                    if (skill.getName().equals("Swap") || skill.getName().equals("Give mana")) {
                        currentAlly = ally;
                        pendingSwapSkill = skill;
                        isWaitingForSwapTarget = true;
                        highlightAllies.highlightClickableAllies(spritesDisplay.getAllySprites());
                    }
                    else if (!combatLogic.getEnnemiesList().isEmpty()) {
                        combatLogic.executeAction(ally, skill, combatLogic.getEnnemiesList());
                    }
                });

                uiPanel.getChildren().add(icon);
            }

            Text manaCost = new Text(String.valueOf(skill.getManaNeed()));
            manaCost.setX(skillX + skillSize - 12);
            manaCost.setY(skillY + skillSize - 5);
            manaCost.setFont(Font.font("Arial", FontWeight.BOLD, 12));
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

    public void onAllyClicked(Ally clickedAlly) {
        System.out.println("Ally cliqué: " + clickedAlly.getName());
        if (isWaitingForSwapTarget && currentAlly != null && pendingSwapSkill != null) {
            if (clickedAlly != currentAlly) {
                List<com.exemple.character.Character> target = new ArrayList<>();
                target.add(clickedAlly);

                combatLogic.executeAction(currentAlly, pendingSwapSkill, target);

                System.out.println("Swap exécuté entre " + currentAlly.getName() + " et " + clickedAlly.getName());
            } else {
                System.out.println("Vous ne pouvez pas swap avec vous-même !");
            }
            highlightAllies.removeHighlight(spritesDisplay.getAllySprites());
            isWaitingForSwapTarget = false;
            currentAlly = null;
            pendingSwapSkill = null;
        }
    }

    public boolean isWaitingForSwapTarget() {
        return isWaitingForSwapTarget;
    }
}
