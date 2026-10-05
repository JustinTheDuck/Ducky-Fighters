package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class SeriesBlaster extends Projectile{
    boolean hittable;

    public static BufferedImage left_1, left_2, left_3, left_4, left_5, right_1, right_2, right_3, right_4, right_5, beamLeft, beamRight;

    public SeriesBlaster(int x, int y, String direction, int playerNumber, GamePanel gp){
        super(gp);
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.hitOnce = false;
        maxLife = 100;
        hittable = false;
        life = maxLife;
        damage = Damage.beamDamage;
        spriteNumber = 1;
        hitbox = new Rectangle(0,0, 7 * gp.TileSize, gp.TileSize);
        this.gp = gp;
        if(direction.equals("left")) {hitbox.x = -7* gp.TileSize;}
    }

    @Override
    public void update(){
        life--;
        spriteCounter++;
        if(spriteCounter > 9 && spriteNumber < 5) {
            spriteNumber++;
            spriteCounter = 0;
        }
    }

    public void onHit(Entity entity) {
        if(entity.playerNumber != playerNumber && hittable) {
            entity.health -= Damage.beamDamage;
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
                if(spriteNumber == 5) {
                    image = left_5;
                    hittable = true;
                    g2.drawImage(beamLeft, Math.toIntExact(Math.round(x - hitbox.width + gp.TileSize)), Math.toIntExact(Math.round(y + gp.TileSize / 2)), hitbox.width, hitbox.height, null);
                }
                break;
            case "right":
                if(spriteNumber == 1) {image = right_1;}
                if(spriteNumber == 2) {image = right_2;}
                if(spriteNumber == 3) {image = right_3;}
                if(spriteNumber == 4) {image = right_4;}
                if(spriteNumber == 5) {
                    image = right_5;
                    hittable = true;
                    g2.drawImage(beamRight, Math.toIntExact(Math.round(x + gp.TileSize)), Math.toIntExact(Math.round(y + gp.TileSize / 2)), hitbox.width, hitbox.height, null);
                }
                break;
        }
        g2.drawImage(image, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), 2 * gp.TileSize, 2 * gp.TileSize, null);
    }
}
