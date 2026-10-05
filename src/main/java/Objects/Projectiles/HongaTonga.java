package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityManager;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class HongaTonga extends Projectile{
    public static BufferedImage volcano_1, volcano_2, volcano_3;
    int imageSize;
    public HongaTonga(int x, int y, String direction, int playerNumber, GamePanel gp) {
        super(gp);
        imageSize = 2 * gp.TileSize;
        this.x = x;
        for(y -= gp.TileSize; y > gp.ScreenHeight; y++) {
            int tileNum1 = gp.tileM.mapTileNum[(int) this.x][y + 7 * gp.TileSize / 8]; int tileNum2 = gp.tileM.mapTileNum[(int) this.x + imageSize][y + 7 * gp.TileSize / 8];
            if(gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {break;}
        }
        this.y = y + gp.TileSize / 4;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.gp = gp;
        damage = 1;
        maxLife = 120;
        life = maxLife;
        spriteCounter = 0;
        spriteNumber = 1;
        spriteFrequency = 20;
    }

    @Override
    public void update() {
        life--;
        spriteCounter++;
        if(spriteCounter >= spriteFrequency && spriteNumber < 3) {
            spriteNumber++;
            spriteCounter = 0;
        }
        if (spriteNumber == 2) {
            hitbox = new Rectangle(0, 0, imageSize, imageSize);
        } else if (spriteNumber == 3) {
            hitbox = new Rectangle(0, -imageSize, imageSize, 2 * imageSize);
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        if(spriteNumber == 1) {
            g2.drawImage(volcano_1, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), imageSize, imageSize, null);
        } else if (spriteNumber == 2) {
            g2.drawImage(volcano_2, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), imageSize, imageSize, null);
        } else if (spriteNumber == 3) {
            g2.drawImage(volcano_3, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y - imageSize)), imageSize, imageSize * 2, null);
        }
    }

    @Override
    public void onHit(Entity entity) {
        if(entity.playerNumber != this.playerNumber) {
            entity.health -= damage;
        }
    }
}
