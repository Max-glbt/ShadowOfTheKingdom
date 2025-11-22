package com.exemple.GameMode.UiFight;

import javafx.animation.Animation;
import javafx.animation.ScaleTransition;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.ImageView;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import java.util.List;

/**
 * Classe pour mettre en surbrillance les alliés cliquables.
 */
public class HighlightAllies {

    /**
     * Highlight a list of ImageView sprites to indicate they are clickable.
     * Adds a green glow effect and pulsing animation.
     */
    public void highlightClickableAllies(List<ImageView> allySprites) {
        DropShadow glow = new DropShadow();
        glow.setColor(Color.GOLD);
        glow.setWidth(30);
        glow.setHeight(30);

        for (ImageView sprite : allySprites) {
            sprite.setEffect(glow);
        }
    }

    /**
     * Remove highlight effect from a list of ImageView sprites.
     */
    public void removeHighlight(List<ImageView> allySprites) {
        for (ImageView sprite : allySprites) {
            sprite.setEffect(null);
        }
    }
}

