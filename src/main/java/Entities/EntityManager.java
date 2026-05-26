package Entities;

import Entities.NPC.Andy;
import Entities.Player.Player;
import Main.GamePanel;

import java.awt.*;
import java.util.ArrayList;

public class EntityManager {
    public static ArrayList<Entity> Entities = new ArrayList<>();
    GamePanel gp;

    public EntityManager(GamePanel gp) {
        this.gp = gp;
        Entities.add(new Andy(gp));
    }

    public void update() {
        for (int i = Entities.size() - 1; i >= 0; i--) {
            Entities.get(i).update();
            if(Entities.get(i).health <= 0) {
                Entities.remove(i);
            }
        }
    }

    public void draw(Graphics2D g2) {
        for (int i = Entities.size() - 1; i >= 0; i--) {
            Entities.get(i).draw(g2);
        }
    }
}
