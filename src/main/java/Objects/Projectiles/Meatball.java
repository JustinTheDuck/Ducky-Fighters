package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class Meatball extends Projectile {
    BufferedImage ball_1 = getImage("projectiles/meatball/Meatball_1");
    BufferedImage ball_2 = getImage("projectiles/meatball/Meatball_2");
    BufferedImage ball_3 = getImage("projectiles/meatball/Meatball_3");
    BufferedImage ball_4 = getImage("projectiles/meatball/Meatball_4");

    GamePanel gp;

    public Meatball(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.playerNumber = playerNumber;
        ySpeed = 5;
        g = 0.5;
        maxLife = 80;
        life = maxLife;
        spriteNumber = 1;
        spriteFrequency = 10;
        damage = Damage.meatballDamage;
        hitbox = new Rectangle(0,0, gp.TileSize, gp.TileSize);
        this.gp = gp;
    }

    @Override
    public void update() {
        life--;

        ySpeed += g;
        y += (int) ySpeed;

        spriteCounter++;
        if(spriteCounter >= spriteFrequency) {
            spriteNumber++;
            if(spriteNumber > 4) {
                spriteNumber = 1;
            }
        }
        ArrayList<Entity> collidedEntities = EntityUtil.collided(x, y, hitbox);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity : collidedEntities) {
                if(entity.playerNumber != playerNumber) {
                    entity.health -= Damage.meatballDamage;
                    life = 0;
                    break;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if(spriteNumber == 1) {image = ball_1;}
        if(spriteNumber == 2) {image = ball_2;}
        if(spriteNumber == 3) {image = ball_3;}
        if(spriteNumber == 4) {image = ball_4;}
        g2.drawImage(image, x, y, (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}
