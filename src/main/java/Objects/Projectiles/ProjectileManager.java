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

    public void attack(String character, int x, int y, String direction, String user) {
        switch(character){
            case "Math":
                if(direction.equals("right")) {attacks.add(new SeriesBlaster(x + 30, y  - gp.TileSize / 2, direction, user, gp));}
                if(direction.equals("left")) {attacks.add(new SeriesBlaster(x - 75, y - gp.TileSize / 2, direction, user, gp));}
                gp.sound.playSFX("gasterBlaster");
                break;
            case "Jaydown":
                attacks.add(new Yummy(x, y, "", user, gp));
        }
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