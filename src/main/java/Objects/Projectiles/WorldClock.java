package Objects.Projectiles;

import Entities.Entity;
import Main.GamePanel;
import Objects.ProjectileHelper;

import java.awt.*;
import java.awt.image.BufferedImage;

public class WorldClock extends Projectile {
    public static BufferedImage[] images = new BufferedImage[16];
    public WorldClock(int x, int y, String direction, int playerNumber, GamePanel gp) {
        super(gp);
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.hitOnce = false;
        this.damage = 5;
        spriteNumber = 0;
        spriteFrequency = 1;
        xSpeed = 7;
        maxLife = 120;
        life = maxLife;
        hitbox = new Rectangle(0,0, 2 * gp.TileSize, 2 * gp.TileSize);
        this.gp = gp;
    }

    @Override
    public void update() {
        life--;
        ProjectileHelper.moveProjectile((int) xSpeed, this);
        spriteCounter++;
        if(spriteCounter >= spriteFrequency) {
            spriteNumber++;
            spriteCounter = 0;
            if(spriteNumber > 15) {
                spriteNumber = 0;
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(images[spriteNumber],  Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), 2 * gp.TileSize, 2 * gp.TileSize,null);
    }

    @Override
    public void onHit(Entity entity) {
        if(entity.playerNumber != playerNumber) {
            entity.health -= damage;
        }
    }
}
