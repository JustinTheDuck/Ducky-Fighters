package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.util.ArrayList;

public class Fart extends Projectile{
    GamePanel gp;

    public Fart(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        xSpeed = 5;
        maxLife = 120;
        life = maxLife;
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
        ArrayList<Entity> collidedEntities = EntityUtil.collided(x, y, hitbox);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity: collidedEntities) {
                if(entity.playerNumber != playerNumber) {
                    entity.health -= Damage.fartDamage;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, x, y, (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}
