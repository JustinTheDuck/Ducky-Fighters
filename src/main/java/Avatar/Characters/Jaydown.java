package Avatar.Characters;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Entities.Entity;
import Entities.EntityManager;
import Entities.EntityUtil;
import Entities.Player.Player;
import Main.GamePanel;
import Objects.AssetLoader;
import Objects.Projectiles.ProjectileManager;
import Objects.Projectiles.Yummy;

import java.awt.*;
import java.util.ArrayList;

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

    @Override
    public void draw(Player player, Graphics2D g2) {}
}
