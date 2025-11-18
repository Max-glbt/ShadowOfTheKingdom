package com.exemple.character.skills;
import com.exemple.character.Skills;
import com.exemple.character.Character;
import javafx.scene.image.Image;
import com.exemple.GameMode.UiFight.DisplayActionTchat;

public class skillSwap extends Skills {

    private DisplayActionTchat actionChat;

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

    @Override
    public int skillAction(Character target) {
        return 0;
    }
}
