package Avatar;

import Main.GamePanel;
import Main.KeyHandler;

import java.awt.*;

public class JaydownUltimate extends Ultimate{
    GamePanel gp;
    KeyHandler keyH;

    public JaydownUltimate(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
    }

    @Override
    public void ultimateAttack(String player) {

    }

    @Override
    public void updateP1() {
        if(PlayerUtil.collided(gp.player.x, gp.player.y, gp.player.solidArea, "player") && Math.sqrt(Math.pow(gp.player.xSpeed, 2) + Math.pow(gp.player.ySpeed, 2)) > 0) {
            gp.player2.health -= (int) Math.sqrt(gp.player.inertia * (int) Math.round(Math.sqrt(Math.pow(gp.player.xSpeed, 2) + Math.pow(gp.player.ySpeed, 2))));
        }
    }

    @Override
    public void updateP2() {
        if(PlayerUtil.collided(gp.player2.x, gp.player2.y, gp.player2.solidArea, "player2") && Math.sqrt(Math.pow(gp.player2.xSpeed, 2) + Math.pow(gp.player2.ySpeed, 2)) > 0) {
            gp.player.health -= (int) Math.sqrt(gp.player2.inertia * (int) Math.round(Math.sqrt(Math.pow(gp.player2.xSpeed, 2) + Math.pow(gp.player2.ySpeed, 2))));
        }
    }

    @Override
    public void drawP1(Graphics2D g2) {

    }

    @Override
    public void drawP2(Graphics2D g2) {

    }
}
