package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Entity;
import Entities.EntityManager;
import Entities.EntityUtil;
import Entities.Player.Player;
import Entities.tet;
import Main.GamePanel;
import Objects.AssetLoader;
import Objects.Projectiles.ProjectileManager;
import Objects.Projectiles.Yummy;

import java.awt.*;
import java.util.ArrayList;

import static Avatar.CharacterManager.getPlayerImages;

public class Jaydown extends Avatar {
    GamePanel gp;

    public Jaydown(GamePanel gp) {
        this.gp = gp;
        this.name = "Jaydown";
        this.inertia = CharacterAttributes.jaydownInertia;
        this.maxHealth = CharacterAttributes.jaydownHeath;
        this.basicCOOLDOWN = CharacterAttributes.jaydownBasicCooldown;
        this.maxSpeed = CharacterAttributes.jaydownSpeed;
        specialCOOLDOWN = CharacterAttributes.jaydownSpecialCooldown;
        ultimateDELAY = CharacterAttributes.jaydownUltimateDelay;
        AssetLoader.loadYummyImages();
    }

    @Override
    public void updateBasic(Player player) {
        ArrayList<Entity> collidedEntities = EntityUtil.collided(player.x, player.y, player.solidArea);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity : collidedEntities) {
                if (entity.playerNumber != player.playerNumber) {
                    entity.health -= (int) Math.sqrt(player.inertia * (int) Math.round(Math.sqrt(Math.pow(player.xSpeed, 2) + Math.pow(player.ySpeed, 2))));
                }
            }
        }
    }

    public void updateSpecial(Player player) {
        if (player.attackOnePressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            ProjectileManager.attacks.add(new Yummy((int) player.x, (int) player.y, player.direction, player.playerNumber, gp));
            player.specialCOUNTER = 0;
            player.alive = true;

        }
    }
    public void updateSpecialTwo(Player player) {
        if (player.attackTwoPressed && !player.alive && player.specialCOOLDOWN <= player.specialCOUNTER) {
            //EntityManager.Entities.add(new Player(gp, gp.keyH, player.avatar, player.playerNumber, 100 + (int) player.x, 150));
            EntityManager.Entities.add(new Entities.NPC.Jaydown(player, this.gp));
;            /*
            player.solidArea.width += 5;
            player.solidArea.height += 5;
            player.solidArea.y -= 5;
            player.y -= 5;
            player.inertia += 5;
            */
            player.specialCOUNTER = 0;
        }
    }


    ///@Override
    //public void draw(Player player, Graphics2D g2) {}
}
