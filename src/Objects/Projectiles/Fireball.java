package Objects.Projectiles;

import Constants.Damage;
import Entities.Player.PlayerUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;

public class Fireball extends Projectile {
    BufferedImage left_1 = getImage("projectiles/fireball/Fireball_Left1");
    BufferedImage left_2 = getImage("projectiles/fireball/Fireball_Left2");
    BufferedImage left_3 = getImage("projectiles/fireball/Fireball_Left3");
    BufferedImage left_4 = getImage("projectiles/fireball/Fireball_Left4");
    BufferedImage right_1 = getImage("projectiles/fireball/Fireball_Right1");
    BufferedImage right_2 = getImage("projectiles/fireball/Fireball_Right2");
    BufferedImage right_3 = getImage("projectiles/fireball/Fireball_Right3");
    BufferedImage right_4 = getImage("projectiles/fireball/Fireball_Right4");

    GamePanel gp;

    public Fireball(int x, int y, String direction, String user, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.user = user;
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
            if(spriteNumber > 4) {
                spriteNumber = 1;
            }
        }
        if(PlayerUtil.collided(x, y, hitbox, user)) {
            if(user.equals("player")) {gp.player2.health -= damage;}
            else if(user.equals("player2")) {gp.player.health -= damage;}
            life = 0;
        }
        if(user.equals("andy")) {
            if(PlayerUtil.collided(x, y, hitbox, "player")) {gp.player2.health -= damage; life = 0;}
            else if(PlayerUtil.collided(x, y, hitbox, "player2")) {gp.player.health -= damage; life = 0;}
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
