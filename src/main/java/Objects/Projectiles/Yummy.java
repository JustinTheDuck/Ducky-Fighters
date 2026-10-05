package Objects.Projectiles;

import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Random;

public class Yummy extends Projectile{
    BufferedImage food;
    final int numberFood = 4;
    public static BufferedImage food_1, food_2, food_3, food_4;

    public Yummy(int x, int y, String direction, int playerNumber, GamePanel gp) {
        super(gp);
        this.x = (int) (x + 100 * (0.5 - Math.random()));
        this.y = (int) (y - 100 * Math.random());
        this.playerNumber = playerNumber;
        this.gp = gp;
        this.hitOnce = true;
        life = 80;
        Random random = new Random();
        int z = random.nextInt(numberFood);
        if(z == 0) {food = food_1;}
        else if (z == 1) {food = food_2;}
        else if (z == 2) {food = food_3;}
        else {food = food_4;}
    }
    @Override
    public void update() {
        life--;
    }

    @Override
    public void onHit(Entity entity) {
        if(entity.playerNumber == playerNumber) {
            entity.solidArea.width += 5;
            entity.solidArea.height += 5;
            entity.solidArea.y -= 5;
            entity.y -= 5;
            entity.inertia += 5;
            life = 0;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(food, Math.toIntExact(Math.round(x)), Math.toIntExact(Math.round(y)), gp.TileSize, gp.TileSize, null);
    }
}
