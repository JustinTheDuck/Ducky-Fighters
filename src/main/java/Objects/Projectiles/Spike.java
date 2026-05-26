package Objects.Projectiles;

import Constants.Damage;
import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.util.ArrayList;

public class Spike extends Projectile {

    GamePanel gp;

    public Spike(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.playerNumber = playerNumber;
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
        ArrayList<Entity> collidedEntities = EntityUtil.collided(x, y, hitbox);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity: collidedEntities) {
                if(entity.playerNumber != playerNumber) {
                    entity.health -= Damage.spikeDamage;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(image, x, y, (int) hitbox.getWidth(), (int) hitbox.getHeight(), null);
    }
}
