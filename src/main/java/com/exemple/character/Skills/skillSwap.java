package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import com.exemple.GameMode.UiFight.DisplayActionTchat;

/**
 * Compétence d'échange de position.
 * Permet d'échanger de position avec un allié.
 */
public class skillSwap extends Skills {

    private DisplayActionTchat actionChat;

    /**
     * Constructeur de skillSwap.
     */
    public skillSwap() {
        super(
                0, // mana
                "Swap", // name
                "Exchange positions with an ally.", // description
                new Image("/assets/skillSwap.png"), // icone
                0, // damage
                1  // nbTarget
        );
    }

    /**
     * Échange de position avec la cible.
     * @param target L'allié avec qui échanger
     * @return 0
     */
    @Override
    public int skillAction(Character target) {
        return 0;
    }
}
