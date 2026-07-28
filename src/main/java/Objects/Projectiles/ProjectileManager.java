package Objects.Projectiles;

import Entities.Entity;
import Entities.EntityUtil;
import Main.GamePanel;

import java.util.ArrayList;
import java.awt.*;

public class ProjectileManager {
    public static ArrayList<Projectile> attacks = new ArrayList<>();
    GamePanel gp;

    public ProjectileManager(GamePanel gp) {
        this.gp = gp;
    }

    public void reset() {
        attacks.clear();
    }

    public void update() {
        //Cycles through Array List to update
        for (int i = attacks.size() - 1; i >= 0; i--) {
            Projectile projectile = attacks.get(i);
            projectile.update();
            ArrayList<Entity> collidedEntities = EntityUtil.collided(projectile.x, projectile.y, projectile.hitbox);
            if(!collidedEntities.isEmpty()) {
                for(Entity entity: collidedEntities) {
                    projectile.onHit(entity);
                    if(projectile.hitOnce && entity.playerNumber != projectile.playerNumber) {
                        projectile.life = 0;
                        break;
                    }
                }
            }
            if(projectile.life <= 0) {
                attacks.remove(i);
            }
        }
    }

    public void draw(Graphics2D g2) {
        for (int i = attacks.size() - 1; i >= 0; i--) {
            attacks.get(i).draw(g2);
        }
    }
}