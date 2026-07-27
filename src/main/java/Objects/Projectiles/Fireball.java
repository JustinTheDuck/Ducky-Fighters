package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Fireball extends Projectile {
    BufferedImage left_1, left_2, left_3, left_4, right_1, right_2, right_3, right_4;

    GamePanel gp;

    public Fireball(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        xSpeed = 10;
        maxLife = 80;
        life = maxLife;
        spriteNumber = 1;
        spriteFrequency = 10;
        damage = Damage.fireballDamage;
        hitbox = new Rectangle(0,0, gp.TileSize, gp.TileSize);
        this.gp = gp;
        left_1 = getImage("projectiles/fireball/Fireball_Left1");
        left_2 = getImage("projectiles/fireball/Fireball_Left2");
        left_3 = getImage("projectiles/fireball/Fireball_Left3");
        left_4 = getImage("projectiles/fireball/Fireball_Left4");
        right_1 = getImage("projectiles/fireball/Fireball_Right1");
        right_2 = getImage("projectiles/fireball/Fireball_Right2");
        right_3 = getImage("projectiles/fireball/Fireball_Right3");
        right_4 = getImage("projectiles/fireball/Fireball_Right4");
    }

    @Override
    public void update() {
        life--;
        if(direction.equals("right")) {
            x += xSpeed;
        } else if (direction.equals("left")) {
            x -= xSpeed;
        }
        spriteCounter++;
        if(spriteCounter >= spriteFrequency) {
            spriteNumber++;
            spriteCounter = 0;
            if(spriteNumber > 4) {
                spriteNumber = 1;
            }
        }
        ArrayList<Entity> collidedEntities = EntityUtil.collided(x, y, hitbox);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity: collidedEntities) {
                if(entity.playerNumber != playerNumber) {
                    entity.health -= Damage.fireballDamage;
                    life = 0;
                    break;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        switch(direction) {
            case "left":
                if(spriteNumber == 1) {image = left_1;}
                if(spriteNumber == 2) {image = left_2;}
                if(spriteNumber == 3) {image = left_3;}
                if(spriteNumber == 4) {image = left_4;}
                break;
            case "right":
                if(spriteNumber == 1) {image = right_1;}
                if(spriteNumber == 2) {image = right_2;}
                if(spriteNumber == 3) {image = right_3;}
                if(spriteNumber == 4) {image = right_4;}
                break;
        }
        g2.drawImage(image, x, y, (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}
