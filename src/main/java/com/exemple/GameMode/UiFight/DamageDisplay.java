package com.exemple.GameMode.UiFight;

import javafx.scene.Group;
import javafx.scene.text.Text;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.paint.Color;
import javafx.animation.PauseTransition;
import javafx.util.Duration;

/**
 * Classe pour afficher les dégâts/soins au-dessus des personnages.
 */
public class DamageDisplay {

    private Group combatRoot;

    /**
     * Constructeur.
     * @param combatRoot Le groupe racine du combat
     */
    public DamageDisplay(Group combatRoot) {
        this.combatRoot = combatRoot;
    }

    /**
     * Affiche les dégâts au-dessus d'un personnage.
     * @param damage Les dégâts (positif) ou soins (négatif)
     * @param x Position X
     * @param y Position Y
     */
    public void showDamage(int damage, double x, int y) {
        Text damageText = new Text();

        if (damage > 0) {
            damageText.setText("-" + damage);
            damageText.setFill(Color.RED);
        } else if (damage < 0) {
            damageText.setText("+" + Math.abs(damage));
            damageText.setFill(Color.GREEN);
        } else {
            return;
        }

        damageText.setFont(Font.font("Arial", FontWeight.BOLD, 30));
        damageText.setX(x);
        damageText.setY(y);

        if (!combatRoot.getChildren().contains(damageText)) {
            combatRoot.getChildren().add(damageText);
        }

        PauseTransition pause = new PauseTransition(Duration.seconds(1));
        pause.setOnFinished(e -> {
            if (combatRoot.getChildren().contains(damageText)) {
                combatRoot.getChildren().remove(damageText);
            }
        });
        pause.play();
    }
}
