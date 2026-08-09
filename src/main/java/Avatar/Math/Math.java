package Avatar.Math;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Entity;
import Entities.EntityManager;
import Entities.Player.Player;
import Main.GamePanel;
import Objects.Projectiles.ProjectileManager;
import Objects.Projectiles.SeriesBlaster;

import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Math extends Avatar {
    GamePanel gp;

    int ultimateDecrement = 0;
    public boolean ultimateActivated;
    ArrayList<LastPlayerData> lastPlayerData = new ArrayList<>();

    public static BufferedImage domain;
    public Math(GamePanel gp) {
        this.gp = gp;
        this.maxHealth = CharacterAttributes.mathHealth;
        this.maxSpeed = CharacterAttributes.mathSpeed;
        basicCOOLDOWN = CharacterAttributes.mathBasicCooldown;
        inertia = CharacterAttributes.mathInertia;
        specialCOOLDOWN = CharacterAttributes.mathSpecialCOOLDOWN;
        ultimateDELAY = CharacterAttributes.mathUltimateDelay;
        domain = getImage("Math/ultimate/DomainExpansion");
    }

    @Override
    public void updateUltimate(Player player) {
        if(!ultimateActivated && player.ultimatePressed && player.ultimateProgress == 100) {
            ultimateActivated = true;
            gp.tileM.domainExpansion = true;
            player.ultimateCounting = false;
            lastPlayerData.clear();
            for(Entity entity : EntityManager.Entities) {
                if(entity.playerNumber != player.playerNumber) {
                    LastPlayerData playerData = new LastPlayerData();
                    playerData.x = entity.x;
                    playerData.y = entity.y;
                    playerData.specialProgress = entity.specialCOUNTER - 1;
                    playerData.ultimateProgress = entity.ultimateProgress - 1;
                    playerData.entity = entity;
                    lastPlayerData.add(playerData);
                }
            }
        }

        if(ultimateActivated) {
            ultimateDecrement++;
            for(LastPlayerData playerData : lastPlayerData) {
                playerData.entity.x = playerData.x;
                playerData.entity.y = playerData.y;
                playerData.entity.specialCOUNTER = playerData.specialProgress;
                playerData.entity.ultimateProgress = playerData.ultimateProgress;
                playerData.entity.xSpeed = 0;
                playerData.entity.ySpeed = 0;
            }
            if(ultimateDecrement >= 5) {
                player.ultimateProgress--;
                ultimateDecrement = 0;
                if (player.ultimateProgress == 0) {
                    player.ultimateCounting = true;
                    ultimateActivated = false;
                    gp.tileM.domainExpansion = false;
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
