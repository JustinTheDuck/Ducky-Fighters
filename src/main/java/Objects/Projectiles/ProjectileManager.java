package Objects.Projectiles;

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
            attacks.get(i).update();
            if(attacks.get(i).life <= 0) {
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