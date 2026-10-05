package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Player.Player;
import Main.GamePanel;
import Objects.AssetLoader;
import Objects.Projectiles.*;

import java.awt.image.BufferedImage;

public class Guy extends Avatar {
    GamePanel gp;

    public BufferedImage image, meth;

    //Ultimate data
    boolean ultActivated;
    int ultimateDecrement, ultimateDecrement2;
    final int ultimateDecrementCondition = 2;
    int meatball, meatball2;
    final int meatballSpawnCondition = 5;

    public boolean special, special2;
    int x, y, x2, y2;

    //Basic Data

    public Guy(GamePanel gp) {
        this.gp = gp;
        this.name = "Guy";
        this.maxHealth = CharacterAttributes.guyHealth;
        this.inertia = CharacterAttributes.guyInertia;
        this.maxSpeed = CharacterAttributes.guySpeed;
        this.basicCOOLDOWN = CharacterAttributes.guyBasicCooldown;
        specialCOOLDOWN = CharacterAttributes.guySpecialCOOLDOWN;
        ultimateDELAY = CharacterAttributes.guyUltimateDelay;
        AssetLoader.loadSpikeImages();
        AssetLoader.loadMeatballImage();
    }

    @Override
    public void updateSpecial (Player player) {
        if (player.attackOnePressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new Spike((int) player.x, (int) (player.y - 50), player.direction, player.playerNumber, gp));
            gp.sound.playSFX("meth");
            player.specialCOUNTER = 0;
            player.alive = true;
        }
    }

    @Override
    public void updateUltimate(Player player) {
        if(player.ultimateProgress == 100 && player.ultimatePressed & !ultActivated) {
            player.ultimateCounting = false;
            ultActivated = true;
        }

        if(ultActivated) {
            ProjectileManager.attacks.add(new Meatball((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            ultimateDecrement++;
            if(ultimateDecrement >= 2) {
                player.ultimateProgress--;
                ultimateDecrement = 0;
                if (player.ultimateProgress == 0) {
                    player.ultimateCounting = true;
                    ultActivated = false;
                }
            }
        }
    }
}

