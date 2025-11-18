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

public class SpritesDisplay {

    private fightTime combatLogic;
    private Group combatRoot;
    private List<ImageView> allySprites = new ArrayList<>();
    private List<ImageView> enemySprites = new ArrayList<>();
    private List<Text> allyTexts = new ArrayList<>();
    private List<Text> enemyTexts = new ArrayList<>();
    private DisplayCurrentInfoAlly displayInfoAlly;

    public SpritesDisplay(fightTime combatLogic, Group combatRoot) {
        this.combatLogic = combatLogic;
        this.combatRoot = combatRoot;
    }

    public void setDisplayInfoAlly(DisplayCurrentInfoAlly displayInfoAlly) {
        this.displayInfoAlly = displayInfoAlly;
    }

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
            sprite.setFitWidth(400);
            sprite.setFitHeight(300);
            sprite.setY(360);
            sprite.setX(20 + (visualIndex * 160));

            sprite.setOnMouseClicked(e -> {
                if (displayInfoAlly != null && displayInfoAlly.isWaitingForSwapTarget()) {
                    displayInfoAlly.onAllyClicked(ally);
                }
            });

            allySprites.add(sprite);
            combatRoot.getChildren().add(sprite);

            Text info = new Text();
            info.setText(ally.getName() + "\nHP: " + ally.getHp() + "\nMana: " + ally.getMana());
            info.setX(90 + (visualIndex * 160) + 110);
            info.setY(680);
            info.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            info.setFill(Color.WHITE);
            info.setStroke(Color.BLACK);
            info.setStrokeWidth(1);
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
                sprite.setFitWidth(400);
                sprite.setFitHeight(300);
                sprite.setY(360);
                sprite.setX(950 + (i * 160));
                enemySprites.add(sprite);
                combatRoot.getChildren().add(sprite);
            } else {
                Rectangle rect = new Rectangle(150, 150);
                rect.setFill(Color.RED);
                rect.setX(950 + (i * 160));
                rect.setY(360);
                combatRoot.getChildren().add(rect);
            }

            Text info = new Text();
            info.setText("Ennemi Lvl " + enemy.getLevel() + "\nHP: " + enemy.getHp());
            info.setX(1100 + (i * 160) + 20);
            info.setY(680);
            info.setFont(Font.font("Arial", FontWeight.BOLD, 14));
            info.setFill(Color.WHITE);
            info.setStroke(Color.BLACK);
            info.setStrokeWidth(1);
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

    /** Récupère la position d'un personnage pour afficher les dégâts **/
    public int getCharacterX(com.exemple.character.Character character) {
        List<Ally> allies = combatLogic.getPlayerTeam();
        for (int i = 0; i < allies.size(); i++) {
            if (allies.get(i) == character) {
                int visualIndex = allies.size() - 1 - i;
                return 150 + (visualIndex * 160);
            }
        }

        List<Ennemies> enemies = combatLogic.getEnnemiesList();
        for (int i = 0; i < enemies.size(); i++) {
            if (enemies.get(i) == character) {
                return 1150 + (i * 160);
            }
        }
        return 0;
    }

}
