package Entities.Player;

import java.awt.*;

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
            g2.fillRect(attacks.get(i).x + attacks.get(i).hitbox.x, attacks.get(i).y + attacks.get(i).hitbox.y, attacks.get(i).hitbox.width, borderSize);
            g2.fillRect(attacks.get(i).x + attacks.get(i).hitbox.x,attacks.get(i).y + attacks.get(i).hitbox.y, borderSize, attacks.get(i).hitbox.height);
            g2.fillRect(attacks.get(i).x + attacks.get(i).hitbox.x + attacks.get(i).hitbox.width - borderSize, attacks.get(i).y + attacks.get(i).hitbox.y, borderSize, attacks.get(i).hitbox.height);
            g2.fillRect(attacks.get(i).x + attacks.get(i).hitbox.x, attacks.get(i).y + 2 * attacks.get(i).hitbox.y + attacks.get(i).hitbox.height - borderSize, attacks.get(i).hitbox.width, borderSize);
        }
        g2.fillRect((int) Math.round(gp.player.x) + gp.player.solidArea.x, (int) Math.round(gp.player.y) + gp.player.solidArea.y, gp.player.solidArea.width, borderSize);
        g2.fillRect((int) Math.round(gp.player.x) + gp.player.solidArea.x, (int) Math.round(gp.player.y) + gp.player.solidArea.y, borderSize, gp.player.solidArea.height);
        g2.fillRect((int) Math.round(gp.player.x) + gp.player.solidArea.x + gp.player.solidArea.width - borderSize, (int) Math.round(gp.player.y) + gp.player.solidArea.y, borderSize, gp.player.solidArea.height);
        g2.fillRect((int) Math.round(gp.player.x) + gp.player.solidArea.x, (int) Math.round(gp.player.y) + 2 * gp.player.solidArea.y + gp.player.solidArea.height - borderSize,gp.player.solidArea.width, borderSize);
        g2.fillRect((int) Math.round(gp.player2.x) + gp.player2.solidArea.x, (int) Math.round(gp.player2.y) + gp.player2.solidArea.y, gp.player2.solidArea.width, borderSize);
        g2.fillRect((int) Math.round(gp.player2.x) + gp.player2.solidArea.x, (int) Math.round(gp.player2.y) + gp.player2.solidArea.y, borderSize, gp.player2.solidArea.height);
        g2.fillRect((int) Math.round(gp.player2.x) + gp.player2.solidArea.x + gp.player2.solidArea.width - borderSize, (int) Math.round(gp.player2.y) + gp.player2.solidArea.y, borderSize, gp.player2.solidArea.height);
        g2.fillRect((int) Math.round(gp.player2.x) + gp.player2.solidArea.x, (int) Math.round(gp.player2.y) + 2 * gp.player2.solidArea.y + gp.player2.solidArea.height - borderSize,gp.player2.solidArea.width, borderSize);
    }
}
