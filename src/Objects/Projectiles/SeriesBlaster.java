package Objects.Projectiles;

import Constants.Damage;
import Entities.PlayerUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class SeriesBlaster extends Projectile{
    GamePanel gp;

    BufferedImage left_1 = getImage("projectiles/series_blaster/BlasterLeft_1");
    BufferedImage left_2 = getImage("projectiles/series_blaster/BlasterLeft_2");
    BufferedImage left_3 = getImage("projectiles/series_blaster/BlasterLeft_3");
    BufferedImage left_4 = getImage("projectiles/series_blaster/BlasterLeft_4");
    BufferedImage left_5 = getImage("projectiles/series_blaster/BlasterLeft_5");
    BufferedImage right_1 = getImage("projectiles/series_blaster/BlasterRight_1");
    BufferedImage right_2 = getImage("projectiles/series_blaster/BlasterRight_2");
    BufferedImage right_3 = getImage("projectiles/series_blaster/BlasterRight_3");
    BufferedImage right_4 = getImage("projectiles/series_blaster/BlasterRight_4");
    BufferedImage right_5 = getImage("projectiles/series_blaster/BlasterRight_5");
    BufferedImage beam;
    BufferedImage beamLeft = getImage("projectiles/series_blaster/Beam_Left");
    BufferedImage beamRight = getImage("projectiles/series_blaster/Beam_Right");

    public SeriesBlaster(int x, int y, String direction, String user, GamePanel gp){
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.user = user;
        maxLife = 120;
        life = maxLife;
        damage = Damage.beamDamage;
        spriteNumber = 1;
        hitbox = new Rectangle(0,0, 7 * gp.TileSize, gp.TileSize);
        this.gp = gp;
    }

    @Override
    public void update(){
        life--;
        if((PlayerUtil.collided(x - hitbox.width + gp.TileSize, y + gp.TileSize / 2, hitbox, user) && direction.equals("left")) || (PlayerUtil.collided(x + gp.TileSize, y + gp.TileSize / 2, hitbox, user) && direction.equals("right")) && spriteNumber == 5) {
            if(user.equals("player")) {gp.player2.health -= damage;}
            else if(user.equals("player2")) {gp.player.health -= damage;}
        }
        spriteCounter++;
        if(spriteCounter > 9 && spriteNumber < 5) {
            spriteNumber++;
            spriteCounter = 0;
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
                    g2.drawImage(beamLeft, x - hitbox.width + gp.TileSize, y + gp.TileSize / 2, hitbox.width, hitbox.height, null);
                }
                break;
            case "right":
                if(spriteNumber == 1) {image = right_1;}
                if(spriteNumber == 2) {image = right_2;}
                if(spriteNumber == 3) {image = right_3;}
                if(spriteNumber == 4) {image = right_4;}
                if(spriteNumber == 5) {
                    image = right_5;
                    g2.drawImage(beamRight, x + gp.TileSize, y + gp.TileSize / 2, hitbox.width, hitbox.height, null);
                }
                break;
        }
        g2.drawImage(image, x, y, 2 * gp.TileSize, 2 * gp.TileSize, null);
    }

    @Override
    public int getPercent() {
        return life * 100 / maxLife;
    }
}
