package Entities.Player;

import java.awt.*;

import Entities.Entity;
import Entities.EntityManager;
import Main.GamePanel;

import static Objects.Projectiles.ProjectileManager.attacks;

public class Hitboxes {
    GamePanel gp;

    final int borderSize = 2;
    public Hitboxes(GamePanel gp) {
        this.gp = gp;
    }

    public void drawHitboxes(Graphics2D g2) {
        g2.setColor(Color.RED);
        for (int i = attacks.size() - 1; i >= 0; i--) {
            g2.fillRect((int) (attacks.get(i).x + attacks.get(i).hitbox.x), (int) (attacks.get(i).y + attacks.get(i).hitbox.y), attacks.get(i).hitbox.width, borderSize);
            g2.fillRect((int) (attacks.get(i).x + attacks.get(i).hitbox.x), (int) (attacks.get(i).y + attacks.get(i).hitbox.y), borderSize, attacks.get(i).hitbox.height);
            g2.fillRect((int) (attacks.get(i).x + attacks.get(i).hitbox.x + attacks.get(i).hitbox.width - borderSize), (int) (attacks.get(i).y + attacks.get(i).hitbox.y), borderSize, attacks.get(i).hitbox.height);
            g2.fillRect((int) (attacks.get(i).x + attacks.get(i).hitbox.x), (int) (attacks.get(i).y + 2 * attacks.get(i).hitbox.y + attacks.get(i).hitbox.height - borderSize), attacks.get(i).hitbox.width, borderSize);
        }
        for (Entity entity : EntityManager.Entities) {
            g2.fillRect((int) Math.round(entity.x) + entity.solidArea.x, (int) Math.round(entity.y) + entity.solidArea.y, entity.solidArea.width, borderSize);
            g2.fillRect((int) Math.round(entity.x) + entity.solidArea.x, (int) Math.round(entity.y) + entity.solidArea.y, borderSize, entity.solidArea.height);
            g2.fillRect((int) Math.round(entity.x) + entity.solidArea.x + entity.solidArea.width - borderSize, (int) Math.round(entity.y) + entity.solidArea.y, borderSize, entity.solidArea.height);
            g2.fillRect((int) Math.round(entity.x) + entity.solidArea.x, (int) Math.round(entity.y) + entity.solidArea.y + entity.solidArea.height - borderSize, entity.solidArea.width, borderSize);
        }
    }
}
