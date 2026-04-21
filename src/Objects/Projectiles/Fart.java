package Objects.Projectiles;

import Constants.Damage;
import Entities.PlayerUtil;
import Main.GamePanel;

import java.awt.*;

public class Fart extends Projectile{
    GamePanel gp;

    public Fart(int x, int y, String direction, String user, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.user = user;
        xSpeed = 5;
        maxLife = 120;
        life = maxLife;
        damage = Damage.fartDamage;
        hitbox = new Rectangle(0,0, 3 * gp.TileSize, 3 * gp.TileSize);
        this.gp = gp;
        image = getImage("projectiles/fart/Fart");
    }

    @Override
    public void update() {
        life--;
        if(direction.equals("right")) {
            x += xSpeed;
        } else if (direction.equals("left")) {
            x -= xSpeed;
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
