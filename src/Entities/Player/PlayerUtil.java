package Entities.Player;

import Entities.Entity;

import java.awt.*;

import Main.GamePanel;

public class PlayerUtil {
    GamePanel gp;
    public PlayerUtil(GamePanel gp) {
        this.gp = gp;
    }

    public static int[] playerHitbox = new int[4];
    public static int[] player2Hitbox = new int[4];

    public static boolean collided(double x, double y, Rectangle hitbox, String user) {
        double xLeft = x + hitbox.x;
        double xRight = x + hitbox.x + hitbox.width;
        double yBottom = y + hitbox.y + hitbox.height;
        double yTop = y + hitbox.y;
        if (user.equals("player2") || user.equals("player2Ult")) {
            return PlayerUtil.playerHitbox[1] >= xLeft && PlayerUtil.playerHitbox[0] <= xRight && PlayerUtil.playerHitbox[3] >= yTop && PlayerUtil.playerHitbox[2] <= yBottom;
        } else if (user.equals("player") || user.equals("playerUlt")) {
            return PlayerUtil.player2Hitbox[1] >= xLeft && PlayerUtil.player2Hitbox[0] <= xRight && PlayerUtil.player2Hitbox[3] >= yTop && PlayerUtil.player2Hitbox[2] <= yBottom;
        }
        return false;
    }

    public void updateSpecial(Entity entity) {
        if(entity.alive) {
            entity.specialCOUNTER++;
            if(entity.specialCOUNTER >= entity.specialCOOLDOWN) {
                entity.alive = false;
                entity.specialCOUNTER = 0;
            }
        }
    }
}
