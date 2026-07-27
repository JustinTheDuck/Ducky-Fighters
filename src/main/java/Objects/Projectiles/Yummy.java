package Objects.Projectiles;

import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Random;

public class Yummy extends Projectile{

    GamePanel gp;

    BufferedImage food;
    final int numberFood = 4;

    public Yummy(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = (int) (x + 100 * (0.5 - Math.random()));
        this.y = (int) (y - 100 * Math.random());
        this.playerNumber = playerNumber;
        this.gp = gp;
        life = 80;
        Random random = new Random();
        food = getImage("projectiles/yummy/food_" + random.nextInt(numberFood));
    }
    @Override
    public void update() {
        life--;
        ArrayList<Entity> collidedEntities = EntityUtil.collided(x, y, hitbox);
        if(!collidedEntities.isEmpty()) {
            for(Entity entity: collidedEntities) {
                if(entity.playerNumber == playerNumber) {
                    entity.solidArea.width += 5;
                    entity.solidArea.height += 5;
                    entity.solidArea.y -= 5;
                    entity.y -= 5;
                    entity.inertia += 5;
                    life = 0;
                    break;
                }
            }
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(food, x, y, gp.TileSize, gp.TileSize, null);
    }
}
