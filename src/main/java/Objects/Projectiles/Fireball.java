package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Fireball extends Projectile {
    public static BufferedImage left_1, left_2, left_3, left_4, right_1, right_2, right_3, right_4;

    public Fireball(int x, int y, String direction, int playerNumber, GamePanel gp) {
        super(gp);
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.hitOnce = true;
        xSpeed = 10;
        maxLife = 80;
        life = maxLife;
        spriteNumber = 1;
        spriteFrequency = 10;
        damage = Damage.fireballDamage;
        hitbox = new Rectangle(0,0, gp.TileSize, gp.TileSize);
        this.gp = gp;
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
    }

    @Override
    public void onHit(Entity entity) {
        if(entity.playerNumber != playerNumber) {
            entity.health -= Damage.fireballDamage;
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
        g2.drawImage(image, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}
