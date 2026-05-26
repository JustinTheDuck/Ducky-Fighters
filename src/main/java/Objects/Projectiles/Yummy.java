package Objects.Projectiles;

import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.Random;

public class Yummy extends Projectile{

    GamePanel gp;

    BufferedImage food;
    final int numberFood = 4;

    public Yummy(int x, int y, String direction, String user, GamePanel gp) {
        this.x = (int) (x + 100 * (0.5 - Math.random()));
        this.y = (int) (y - 100 * Math.random());
        this.user = user;
        this.gp = gp;
        life = 80;
        Random random = new Random();
        food = getImage("projectiles/yummy/food_" + random.nextInt(numberFood));
    }
    @Override
    public void update() {
        life--;
        if(user.equals("player") && PlayerUtil.collided(x, y, hitbox, "player2")) {
            gp.player.solidArea.width += 5;
            gp.player.solidArea.height += 5;
            gp.player.solidArea.y -= 5;
            gp.player.y -= 5;
            gp.player.inertia += 5;
            life = 0;
        } else if (user.equals("player2") && PlayerUtil.collided(x, y, hitbox, "player")) {
            gp.player2.solidArea.width += 5;
            gp.player2.solidArea.height += 5;
            gp.player2.solidArea.y -= 5;
            gp.player2.y -= 5;
            gp.player2.inertia += 5;
            life = 0;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        g2.drawImage(food, x, y, gp.TileSize, gp.TileSize, null);
    }
}
