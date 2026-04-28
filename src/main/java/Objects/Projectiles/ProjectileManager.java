package Objects.Projectiles;

import Main.GamePanel;

import java.util.ArrayList;
import java.awt.*;

import Ultimate.UltimateManager;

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
            case"Duck":
                attacks.add(new Fireball(x, y, direction, user, gp)); gp.sound.playSFX("fireball");
                break;
            case"Rice":
                if(!UltimateManager.playerInfo[1] && user.equals("player")) {attacks.add(new RiceBag(x, y, direction, user, gp)); gp.sound.playSFX("rice_bag");}
                if(UltimateManager.playerInfo[1] && user.equals("player")) {attacks.add(new Slash(x, y, direction, user, gp));}
                if(!UltimateManager.player2Info[1] && user.equals("player2")) {attacks.add(new RiceBag(x, y, direction, user, gp)); gp.sound.playSFX("rice_bag");}
                if(UltimateManager.player2Info[1] && user.equals("player2")) {attacks.add(new Slash(x, y, direction, user, gp));}
                break;
            case "Zombie":
                if(direction.equals("right")) {attacks.add(new Fart(x, y - 50, direction, user, gp));}
                if(direction.equals("left")) {attacks.add(new Fart(x - 60, y - 50, direction, user, gp));}
                gp.sound.playSFX("fart");
                break;
            case "Guy":
                if(user.equals("player") || user.equals("player2")) {attacks.add(new Spike(x, y, direction, user, gp)); gp.sound.playSFX("meth");}
                if(user.equals("playerUlt")) {attacks.add(new Meatball(x, y, direction, user, gp));}
                if(user.equals("player2Ult")) {attacks.add(new Meatball(x, y, direction, user, gp));}
                break;
            case "Math":
                if(direction.equals("right")) {attacks.add(new SeriesBlaster(x + 30, y  - gp.TileSize / 2, direction, user, gp));}
                if(direction.equals("left")) {attacks.add(new SeriesBlaster(x - 75, y - gp.TileSize / 2, direction, user, gp));}
                gp.sound.playSFX("gasterBlaster");
                break;
        }
        if(user.equals("player")) {gp.player.alive = true;}
        if(user.equals("player2")) {gp.player2.alive = true;}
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