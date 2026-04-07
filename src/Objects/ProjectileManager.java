package Objects;

import Constants.Damage;
import Entities.Entity;
import Main.GamePanel;

import java.util.ArrayList;
import java.awt.*;
import java.awt.image.BufferedImage;

import Ultimate.Ultimate;

public class ProjectileManager extends Entity {
    public static ArrayList<Projectile> attacks = new ArrayList<>();

    public Object[] fireball = new Object[8];
    public Object[] sprites = new Object[8];
    public Object[] rice_bag = new Object[8];
    public Object[] slash = new Object[8];
    public Object[] fart = new Object[8];
    public Object[] meatball = new Object[8];

    public ProjectileManager(GamePanel gp) {
        super(gp);
        this.gp = gp;
    }

    public void reset() {
        attacks.clear();
    }

    public void getCharacter(String character, int x, int y, String direction, String user) {
        switch(character){
            case"Duck":
                attacks.add(new Fireball(x, y, direction, user, gp)); gp.sound.playSFX("fireball");
                break;
            case"Rice":
                if(!Ultimate.playerInfo[1] && user.equals("player")) {attacks.add(new RiceBag(x, y, direction, user, gp)); gp.sound.playSFX("rice_bag");}
                if(Ultimate.playerInfo[1] && user.equals("player")) {attacks.add(new Slash(x, y, direction, user, gp));}
                if(!Ultimate.player2Info[1] && user.equals("player2")) {attacks.add(new RiceBag(x, y, direction, user, gp)); gp.sound.playSFX("rice_bag");}
                if(Ultimate.player2Info[1] && user.equals("player2")) {attacks.add(new Slash(x, y, direction, user, gp));}
                break;
            case "Zombie":
                if(direction.equals("right")) {attacks.add(new Fart(x, y - 50, direction, user, gp));}
                if(direction.equals("left")) {attacks.add(new Fart(x - 60, y - 50, direction, user, gp));}
                gp.sound.playSFX("fart");
                break;
            case "Guy":
                attacks.add(new Meatball(x, y, direction, user, gp));
        }
        if(user.equals("player")) {gp.player.alive = true;}
        if(user.equals("player2")) {gp.player2.alive = true;}
    }

    public void update() {
        //Cycles through Array List to update
        for (int i = attacks.size() - 1; i >= 0; i--) {
            attacks.get(i).update();
            if(attacks.get(i).life <= 0) {attacks.remove(i);}
        }
    }

public void draw(Graphics2D g2) {
    for (int i = attacks.size() - 1; i >= 0; i--) {
        attacks.get(i).draw(g2);
    }
}
}