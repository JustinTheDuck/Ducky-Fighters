package Avatar;

import Constants.CharacterAttributes;
import Main.GamePanel;

public class Lee extends Avatar{
    GamePanel gp;

    public Lee(GamePanel gp) {
        this.gp = gp;
        this.name = "Lee";
        this.maxHealth = CharacterAttributes.leeHealth;
        this.maxSpeed = CharacterAttributes.leeSpeed;
    }
}
