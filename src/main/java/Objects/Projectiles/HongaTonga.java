package Objects.Projectiles;

import Entities.Entity;
import Main.GamePanel;

import java.awt.*;

public class HongaTonga extends Projectile{
    public HongaTonga(int x, int y, String direction, int playerNumber, GamePanel gp) {
        this.x = x;
        this.y = y;
        this.direction = direction;
        this.playerNumber = playerNumber;
        this.gp = gp;
    }

    @Override
    public void update() {

    }

    @Override
    public void draw(Graphics2D g2) {

    }

    @Override
    public void onHit(Entity entity) {

    }
}
