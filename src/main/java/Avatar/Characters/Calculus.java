package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Player.Player;
import Main.GamePanel;
import Objects.Projectiles.ProjectileManager;
import Objects.Projectiles.SeriesBlaster;
import Tile.Domains.DomainExpansion;
import Tile.TileManager;

import java.awt.image.BufferedImage;

public class Calculus extends Avatar {
    GamePanel gp;

    int ultimateDecrement = 0;
    public boolean ultimateActivated;

    public static BufferedImage domain;
    public Calculus(GamePanel gp) {
        this.name = "Math";
        this.gp = gp;
        this.maxHealth = CharacterAttributes.mathHealth;
        this.maxSpeed = CharacterAttributes.mathSpeed;
        basicCOOLDOWN = CharacterAttributes.mathBasicCooldown;
        inertia = CharacterAttributes.mathInertia;
        specialCOOLDOWN = CharacterAttributes.mathSpecialCOOLDOWN;
        ultimateDELAY = CharacterAttributes.mathUltimateDelay;
    }

    @Override
    public void updateUltimate(Player player) {
        if(!ultimateActivated && player.ultimatePressed && player.ultimateProgress == 100) {
            ultimateActivated = true;
            DomainExpansion.expandDomain(player);
            player.ultimateCounting = false;
        }

        if(ultimateActivated) {
            DomainExpansion.domainState();
            ultimateDecrement++;
            if(ultimateDecrement >= 5) {
                player.ultimateProgress--;
                ultimateDecrement = 0;
                if (player.ultimateProgress == 0) {
                    DomainExpansion.endDomain(player);
                    player.ultimateCounting = true;
                    ultimateActivated = false;
                }
            }
        }
    }

    @Override
    public void updateSpecial(Player player) {
        if (player.specialPressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new SeriesBlaster((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            gp.sound.playSFX("gasterBlaster");
            player.specialCOUNTER = 0;
            player.alive = true;
        }
    }
}
