package Avatar;

import Constants.CharacterAttributes;
import Entities.Player.Player;
import Main.GamePanel;
import Main.KeyHandler;
import Objects.Projectiles.ProjectileManager;
import Objects.Projectiles.RiceBag;
import Objects.Projectiles.Slash;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Rice extends Avatar {
    GamePanel gp;

    boolean ultimateActivated;

    int ultimateDecrement = 0;

    public BufferedImage ultimateLeft, ultimateRight;
    BufferedImage image;

    public Rice(GamePanel gp) {
        this.gp = gp;
        this.name = "Rice";
        getImages();
    }

    public void getImages() {
        ultimateLeft = getImage("Rice/ultimate/UltimateOverlay_Left");
        ultimateRight = getImage("Rice/ultimate/UltimateOverlay_Right");
    }

    @Override
    public void updateSpecial(Player player) {
        if (player.specialPressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new RiceBag((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            gp.sound.playSFX("rice_bag");
            player.specialCOUNTER = 0;
            player.alive = true;
        }
    }

    @Override
    public void updateUltimate(Player player) {
        if(!ultimateActivated && player.ultimatePressed && player.ultimateProgress == 100) {
            ultimateActivated = true;
            player.ultimateCounting = false;
            player.specialCOOLDOWN = CharacterAttributes.riceSlashCOOLDOWN;
        }

        if(ultimateActivated) {
            ultimateDecrement++;
            if(ultimateDecrement >= 2) {
                player.ultimateProgress--;
                ultimateDecrement = 0;
                if (player.ultimateProgress == 0) {
                    player.ultimateCounting = true;
                    ultimateActivated = false;
                    player.specialCOOLDOWN = CharacterAttributes.riceSpecialCOOLDOWN;
                }
                if(player.specialPressed && !player.alive) {
                  ProjectileManager.attacks.add(new Slash((int) player.x, (int) player.y, player.direction, player.user, gp));
                }
            }
        }
    }

    @Override
    public void draw(Player player, Graphics2D g2) {
        if(ultimateActivated && player.direction.equals("right")) {
            g2.drawImage(ultimateRight, (int) Math.round(player.x), (int) Math.round(player.y - 1), gp.TileSize, gp.TileSize, null);
        } else if (ultimateActivated && player.direction.equals("left")) {
            g2.drawImage(ultimateLeft, (int) Math.round(player.x), (int) Math.round(player.y - 1), gp.TileSize, gp.TileSize, null);
        }
    }
}