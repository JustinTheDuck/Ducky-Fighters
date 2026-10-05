package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Main.GamePanel;

import java.awt.*;

public class Fart extends Projectile{
    public Fart(int x, int y, String direction, int playerNumber, GamePanel gp) {
        super(gp);
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.hitOnce = false;
        xSpeed = 5;
        maxLife = 120;
        life = maxLife;
        hitbox = new Rectangle(0,0, 3 * gp.TileSize, 3 * gp.TileSize);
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
    }

    @Override
    public void onHit(Entity entity) {
        if(entity.playerNumber != playerNumber) {
            entity.health -= Damage.fartDamage;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}
