package Entities.NPC;

import Entities.Entity;
import Main.GamePanel;

import java.awt.*;
import java.util.ArrayList;

public class NPCManager {
    public static ArrayList<Entity> NPC = new ArrayList<>();
    GamePanel gp;

    public NPCManager(GamePanel gp) {
        this.gp = gp;
        NPC.add(new Andy(gp));
    }

    public void update() {
        for (int i = NPC.size() - 1; i >= 0; i--) {
            NPC.get(i).update();
            if(NPC.get(i).health <= 0) {
                NPC.remove(i);
            }
        }
    }

    public void draw(Graphics2D g2) {
        for (int i = NPC.size() - 1; i >= 0; i--) {
            NPC.get(i).draw(g2);
        }
    }
}
