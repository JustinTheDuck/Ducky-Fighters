package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class RiceBag extends Projectile{
    public static BufferedImage bag_1, bag_2, bag_3, bag_4, bag_5, bag_6, bag_7, bag_8;

    public RiceBag(int x, int y, String direction, int playerNumber, GamePanel gp) {
        super(gp);
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.hitOnce = true;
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
    }

    @Override
    public void onHit(Entity entity) {
        if(entity.playerNumber != playerNumber) {
            entity.health -= damage;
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
        g2.drawImage(image, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}