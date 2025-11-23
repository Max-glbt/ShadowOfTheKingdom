package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.image.ImageView;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import com.exemple.GameMode.fightTime;
import com.exemple.character.Ally;
import com.exemple.character.Ennemies;
import java.util.ArrayList;
import java.util.List;

/**
 * Classe pour afficher les sprites des personnages en combat.
 */
public class SpritesDisplay {

    private fightTime combatLogic;
    private Group combatRoot;
    private List<ImageView> allySprites = new ArrayList<>();
    private List<ImageView> enemySprites = new ArrayList<>();
    private List<Text> allyTexts = new ArrayList<>();
    private List<Text> enemyTexts = new ArrayList<>();
    private DisplayCurrentInfoAlly displayInfoAlly;

    /**
     * Constructeur.
     * @param combatLogic La logique de combat
     * @param combatRoot Le groupe racine du combat
     */
    public SpritesDisplay(fightTime combatLogic, Group combatRoot) {
        this.combatLogic = combatLogic;
        this.combatRoot = combatRoot;
    }

    public void setDisplayInfoAlly(DisplayCurrentInfoAlly displayInfoAlly) {
        this.displayInfoAlly = displayInfoAlly;
    }

    /**
     * Affiche tous les sprites des personnages.
     */
    public void displaySprites() {

        hide();

        List<Ally> allies = combatLogic.getPlayerTeam();
        for (int i = 0; i < allies.size(); i++) {
            Ally ally = allies.get(i);
            if (ally.getHp() <= 0) {
                continue;
            }

            int visualIndex = allies.size() - 1 - i;

            ImageView sprite = new ImageView(ally.getSprite());
            sprite.setFitWidth(250);
            sprite.setFitHeight(200);
            sprite.setY(230);
            sprite.setX(20 + (visualIndex * 120));

            sprite.setOnMouseClicked(e -> {
                if (displayInfoAlly != null && displayInfoAlly.isWaitingForSwapTarget()) {
                    displayInfoAlly.onAllyClicked(ally);
                }
            });

            allySprites.add(sprite);
            combatRoot.getChildren().add(sprite);

            Text info = new Text();
            info.setText(ally.getName() + "\nHP: " + ally.getHp() + "\nMana: " + ally.getMana());
            info.setX(120 + (visualIndex * 120));
            info.setY(440);
            info.setFont(Font.font("Arial", FontWeight.BOLD, 12));
            info.setFill(Color.WHITE);
            allyTexts.add(info);
            combatRoot.getChildren().add(info);
        }

        List<Ennemies> enemies = combatLogic.getEnnemiesList();
        for (int i = 0; i < enemies.size(); i++) {
            Ennemies enemy = enemies.get(i);

            if (enemy.getHp() <= 0) {
                continue;
            }

            if (enemy.getSprite() != null) {
                ImageView sprite = new ImageView(enemy.getSprite());
                sprite.setFitWidth(250);
                sprite.setFitHeight(200);
                sprite.setY(230);
                sprite.setX(700 + (i * 120));
                enemySprites.add(sprite);
                combatRoot.getChildren().add(sprite);
            }

            Text info = new Text();
            info.setText(enemy.getClass().getSimpleName() + " Lvl " + enemy.getLevel() + "\nHP: " + enemy.getHp());
            info.setX(790 + (i * 120));
            info.setY(440);
            info.setFont(Font.font("Arial", FontWeight.BOLD, 12));
            info.setFill(Color.WHITE);
            enemyTexts.add(info);
            combatRoot.getChildren().add(info);
        }
    }

    public List<ImageView> getAllySprites() {
        return allySprites;
    }

    public List<ImageView> getEnemySprites() {
        return enemySprites;
    }

    public List<Text> getAllyTexts() {
        return allyTexts;
    }

    public List<Text> getEnemyTexts() {
        return enemyTexts;
    }

    /**
     * Cache tous les sprites.
     */
    public void hide(){
        for (ImageView sprite : allySprites) {
            combatRoot.getChildren().remove(sprite);
        }
        for (ImageView sprite : enemySprites) {
            combatRoot.getChildren().remove(sprite);
        }
        for (Text text : allyTexts) {
            combatRoot.getChildren().remove(text);
        }
        for (Text text : enemyTexts) {
            combatRoot.getChildren().remove(text);
        }
        allySprites.clear();
        enemySprites.clear();
        allyTexts.clear();
        enemyTexts.clear();
    }

    /**
     * Récupère la position X d'un personnage.
     * @param character Le personnage
     * @return La position X
     */
    public int getCharacterX(com.exemple.character.Character character) {
        List<Ally> allies = combatLogic.getPlayerTeam();
        for (int i = 0; i < allies.size(); i++) {
            if (allies.get(i) == character) {
                int visualIndex = allies.size() - 1 - i;
                return 120 + (visualIndex * 120);
            }
        }

        List<Ennemies> enemies = combatLogic.getEnnemiesList();
        for (int i = 0; i < enemies.size(); i++) {
            if (enemies.get(i) == character) {
                return 860 + (i * 120);
            }
        }
        return 0;
    }

}
