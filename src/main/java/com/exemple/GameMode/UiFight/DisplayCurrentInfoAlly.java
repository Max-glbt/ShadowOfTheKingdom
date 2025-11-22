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

/**
 * Classe pour afficher les informations et compétences de l'allié actuel.
 */
public class DisplayCurrentInfoAlly {

    private Group combatRoot;
    private Group uiPanel;
    private fightTime combatLogic;
    private Ally currentAlly;
    private Skills pendingSwapSkill;
    private boolean isWaitingForSwapTarget = false;
    private SpritesDisplay spritesDisplay;
    private HighlightAllies highlightAllies;
    private Group descriptionPanel;
    private boolean isUpdating = false;
    private boolean isActionInProgress = false;

    /**
     * Constructeur.
     * @param combatRoot Le groupe racine du combat
     * @param combatLogic La logique de combat
     */
    public DisplayCurrentInfoAlly(Group combatRoot, fightTime combatLogic) {
        this.combatRoot = combatRoot;
        this.combatLogic = combatLogic;
        this.highlightAllies = new HighlightAllies();
    }

    public void setSpritesDisplay(SpritesDisplay spritesDisplay) {
        this.spritesDisplay = spritesDisplay;
    }

    /**
     * Affiche les informations d'un allié.
     * @param ally L'allié à afficher
     */
    public void displayInfoAlly(Ally ally) {
        isUpdating = true;
        hideDescription();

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
                    // Empêcher les clics multiples pendant qu'une action est en cours
                    if (isActionInProgress) {
                        System.out.println("Action déjà en cours, veuillez attendre...");
                        return;
                    }

                    if (skill.getName().equals("Swap") || skill.getName().equals("Give mana")) {
                        currentAlly = ally;
                        pendingSwapSkill = skill;
                        isWaitingForSwapTarget = true;
                        highlightAllies.highlightClickableAllies(spritesDisplay.getAllySprites());
                    }
                    else if (!combatLogic.getEnnemiesList().isEmpty()) {
                        // Vérifier le mana AVANT de verrouiller
                        if (ally.getMana() < skill.getManaNeed()) {
                            return;
                        }

                        isActionInProgress = true;
                        combatLogic.executeAction(ally, skill, combatLogic.getEnnemiesList());
                    }
                });

                icon.setOnMouseEntered(e -> {
                    if (!isUpdating) {
                        showDescription(skill);
                    }
                });

                icon.setOnMouseExited(e -> {
                    if (!isUpdating) {
                        hideDescription();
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
        isUpdating = false;
    }

    /**
     * Cache le panneau de compétences.
     */
    public void hideSkillPanel() {
        isUpdating = true;
        hideDescription();
        if (uiPanel != null) {
            combatRoot.getChildren().remove(uiPanel);
            uiPanel = null;
        }
        isUpdating = false;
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

                isActionInProgress = true;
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

    public void unlockActions() {
        isActionInProgress = false;
    }

    private void showDescription(Skills skill) {
        hideDescription();

        descriptionPanel = new Group();

        Rectangle descBg = new Rectangle(200, 100);
        descBg.setX(550);
        descBg.setY(400);
        descBg.setFill(Color.rgb(0, 0, 0, 0.85));
        descriptionPanel.getChildren().add(descBg);

        Text skillName = new Text(skill.getName());
        skillName.setX(565);
        skillName.setY(415);
        skillName.setFont(Font.font("Arial", FontWeight.BOLD, 14));
        skillName.setFill(Color.web("#E3CBA3"));
        descriptionPanel.getChildren().add(skillName);

        Text manaCost = new Text("Mana: " + skill.getManaNeed());
        manaCost.setX(565);
        manaCost.setY(435);
        manaCost.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        manaCost.setFill(Color.LIGHTBLUE);
        descriptionPanel.getChildren().add(manaCost);

        Text damage = new Text("Dégâts: " + skill.getDamage());
        damage.setX(565);
        damage.setY(455);
        damage.setFont(Font.font("Arial", FontWeight.NORMAL, 12));
        damage.setFill(Color.RED);
        descriptionPanel.getChildren().add(damage);

        Text desc = new Text(skill.getDescription());
        desc.setX(565);
        desc.setY(475);
        desc.setFont(Font.font("Arial", FontWeight.NORMAL, 11));
        desc.setFill(Color.WHITE);
        desc.setWrappingWidth(220);
        descriptionPanel.getChildren().add(desc);

        combatRoot.getChildren().add(descriptionPanel);
    }

    private void hideDescription() {
        if (descriptionPanel != null) {
            try {
                if (combatRoot.getChildren().contains(descriptionPanel)) {
                    combatRoot.getChildren().remove(descriptionPanel);
                }
            } catch (Exception e) {
            }
            descriptionPanel = null;
        }
    }
}
