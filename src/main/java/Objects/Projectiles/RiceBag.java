package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class RiceBag extends Projectile{

    GamePanel gp;

    BufferedImage bag_1 = getImage("projectiles/rice_bag/RiceBag_1");
    BufferedImage bag_2 = getImage("projectiles/rice_bag/RiceBag_2");
    BufferedImage bag_3 = getImage("projectiles/rice_bag/RiceBag_3");
    BufferedImage bag_4 = getImage("projectiles/rice_bag/RiceBag_4");
    BufferedImage bag_5 = getImage("projectiles/rice_bag/RiceBag_5");
    BufferedImage bag_6 = getImage("projectiles/rice_bag/RiceBag_6");
    BufferedImage bag_7 = getImage("projectiles/rice_bag/RiceBag_7");
    BufferedImage bag_8 = getImage("projectiles/rice_bag/RiceBag_8");

    public RiceBag(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        xSpeed = 10;
        ySpeed = 0;
        g = 0.5;
        maxLife = 60;
        life = maxLife;
        spriteNumber = 1;
        spriteFrequency = 10;
        damage = 0;
        this.gp = gp;
        hitbox = new Rectangle(0,0, gp.TileSize, gp.TileSize);
    }
    @Override
    public void update() {
        life--;

        ySpeed += g;
        y += (int) ySpeed;
        if(direction.equals("right")) {
            x += xSpeed;
        } else if (direction.equals("left")) {
            x -= xSpeed;
        }

        spriteCounter++;
        if(spriteCounter >= spriteFrequency) {
            spriteNumber++;
            if(spriteNumber > 8) {
                spriteNumber = 1;
            }
        }

        damage = (int) ySpeed * Damage.riceBagDamageMultiplier;
        ArrayList<Entity> collidedEntities = EntityUtil.collided(x, y, hitbox);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity: collidedEntities) {
                if(entity.playerNumber != playerNumber) {
                    entity.health -= damage;
                    life = 0;
                    break;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if(spriteNumber == 1) {image = bag_1;}
        if(spriteNumber == 2) {image = bag_2;}
        if(spriteNumber == 3) {image = bag_3;}
        if(spriteNumber == 4) {image = bag_4;}
        if(spriteNumber == 5) {image = bag_5;}
        if(spriteNumber == 6) {image = bag_6;}
        if(spriteNumber == 7) {image = bag_7;}
        if(spriteNumber == 8) {image = bag_8;}
        g2.drawImage(image, x, y, (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}