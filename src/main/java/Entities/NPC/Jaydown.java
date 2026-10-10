package Entities.NPC;

import Constants.CharacterAttributes;
import Entities.Entity;
import Entities.EntityManager;
import Entities.EntityUtil;
import Entities.Player.Player;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Jaydown extends Entity {
    double x, y;
    //TODO Andy has skill issues
    Player leader;
    BufferedImage[] images = new BufferedImage[8];
    public Jaydown(Player player, GamePanel gp) {
        super(gp);
        for(Entity entity : EntityManager.Entities) {
            if(entity.playerNumber == player.playerNumber) {
                this.maxHealth = entity.health;
                    this.images = entity.characterImages;
            }
        }
        this.leader = player;
        this.x = player.x;
        this.y = player.y - 60;
        this.playerNumber = leader.playerNumber;
        this.direction = leader.direction;
        health = maxHealth;
        upDown = "null";
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 0;
        solidArea.width = 32;
        solidArea.height = 32;
        this.inertia = CharacterAttributes.jaydownInertia;
        this.maxSpeed = CharacterAttributes.jaydownSpeed;

        this.gp = gp;
    }

    public void update() {
        ArrayList<Entity> collidedEntities = EntityUtil.collided(this.x, this.y, this.solidArea);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity : collidedEntities) {
                if (entity.playerNumber != this.playerNumber) {
                    entity.health -= (int) Math.hypot(this.xSpeed, this.ySpeed);
                }
            }
        }

        //Movement
        gp.cChecker.checkTile(this);
        entityUtil.updatePhysics(this);
        if(leader.upPressed && this.ySpeed <= 0) {
            entityUtil.jump(this);
        }
        if(leader.leftPressed) {
            entityUtil.moveLeft(this);
            spriteCounter++;
        } else if(leader.rightPressed) {
            entityUtil.moveRight(this);
            spriteCounter++;
        } else {entityUtil.noMove(this);}
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, (int) Math.round(x), (int) Math.round(y) + solidArea.y, solidArea.width + 2 * solidArea.x, solidArea.width + 2 * solidArea.x, null);    }
}
