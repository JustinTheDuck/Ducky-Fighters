package Objects.Projectiles;

import Constants.Damage;
import Entities.PlayerUtil;
import Main.GamePanel;

import java.awt.*;

public class Spike extends Projectile {

    GamePanel gp;

    public Spike(int x, int y, String direction, String user, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.user = user;
        maxLife = 80;
        life = maxLife;
        damage = Damage.spikeDamage;
        hitbox = new Rectangle(0,0, gp.TileSize, gp.TileSize);
        image = getImage("projectiles/spike/Meth");
        this.gp = gp;
    }

    @Override
    public void update() {
        life--;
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
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, x, y, (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }

    @Override
    public int getPercent() {
        return life * 100 / maxLife;
    }
}
