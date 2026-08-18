package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Player.Player;
import Main.GamePanel;

public class Lee extends Avatar {
    GamePanel gp;

    public Lee(GamePanel gp) {
        this.gp = gp;
        this.name = "Lee";
        this.maxHealth = CharacterAttributes.leeHealth;
        this.maxSpeed = CharacterAttributes.leeSpeed;
    }

    @Override
    public void updateSpecial(Player player) {}

    @Override
    public void updateBasic(Player player) {}

    @Override
    public void updateUltimate(Player player) {}
}
