package Ultimate;

import Entities.Player.CharacterManager;
import Main.GamePanel;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class GuyUltimate extends Ultimate {
    GamePanel gp;
    KeyHandler keyH;

    public BufferedImage image, meth;

    //Ultimate data
    int ultimateDecrement, ultimateDecrement2;
    final int ultimateDecrementCondition = 2;
    int meatball, meatball2;
    final int meatballSpawnCondition = 5;

    public boolean special, special2;
    int x, y, x2, y2;

    //Basic Data

    public GuyUltimate(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
    }

    @Override
    public void ultimateAttack(String player) {
        if (player.equals("player") && gp.player.Character.equals("Guy")) {
            UltimateManager.playerInfo[1] = true; ultimateDecrement = 0; gp.player.ultimateCounting = false;}
        if (player.equals("player2") && gp.player2.Character.equals("Guy")) {
            UltimateManager.player2Info[1] = true; ultimateDecrement2 = 0; gp.player2.ultimateCounting = false;}
    }

    @Override
    public void updateP1() {
        if (UltimateManager.playerInfo[1]) {
            ultimateDecrement++;
            if (ultimateDecrement >= ultimateDecrementCondition) {
                meatball++; ultimateDecrement = 0; gp.player.ultimateProgress--;
                if (meatball >= meatballSpawnCondition) {gp.projectiles.attack("Guy", (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), "right", "playerUlt"); meatball = 0;}
                if (gp.player.ultimateProgress <= 0) {gp.player.ultimateCounting = true; UltimateManager.playerInfo[1] = false;}}}
    }

    @Override
    public void updateP2() {
        if (UltimateManager.player2Info[1]) {
            ultimateDecrement2++;
            if (ultimateDecrement2 >= ultimateDecrementCondition) {
                meatball2++; ultimateDecrement2 = 0; gp.player2.ultimateProgress--;
                if (meatball2 >= meatballSpawnCondition) {gp.projectiles.attack("Guy", (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), "right", "player2Ult"); meatball2 = 0;}
                if (gp.player2.ultimateProgress <= 0) {gp.player2.ultimateCounting = true; UltimateManager.player2Info[1] = false;}
            }
        }
    }

    @Override
    public void drawP1(Graphics2D g2) {
        if(special) {g2.drawImage(meth, x, y, gp.TileSize, gp.TileSize, null);}
    }

    @Override
    public void drawP2(Graphics2D g2) {
        if(special2) {g2.drawImage(meth, x2, y2, gp.TileSize, gp.TileSize, null);}
    }
}

