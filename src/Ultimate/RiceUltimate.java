package Ultimate;

import javax.imageio.ImageIO;

import Main.GamePanel;
import Main.KeyHandler;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class RiceUltimate extends Ultimate {
    GamePanel gp;
    KeyHandler keyH;

    int ultimateDecrement = 0;
    int ultimateDecrement2 = 0;

    public BufferedImage ultimateLeft, ultimateRight;
    BufferedImage image;

    public RiceUltimate(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        getImages();
    }

    public void getImages() {
        ultimateLeft = getImage("Rice/ultimate/UltimateOverlay_Left");
        ultimateRight = getImage("Rice/ultimate/UltimateOverlay_Right");
    }

    @Override
    public void updateP1(){
        ultimateDecrement++;
        if(UltimateManager.playerInfo[1] && ultimateDecrement >= 2 && gp.player.Character.equals("Rice")) {
            gp.player.ultimateProgress--; ultimateDecrement = 0;
            if(gp.player.ultimateProgress == 0) {gp.player.ultimateCounting = true; UltimateManager.playerInfo[1] = false;}
            if(keyH.spclPressed && !gp.player.alive) {gp.projectiles.attack("Rice", (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.player.direction, "player");}
        }
    }

    @Override
    public void updateP2() {
        ultimateDecrement2++;
        if(UltimateManager.player2Info[1] && ultimateDecrement2 >= 2 && gp.player2.Character.equals("Rice")) {
            gp.player2.ultimateProgress--; ultimateDecrement2 = 0;
            if(gp.player2.ultimateProgress == 0) {gp.player2.ultimateCounting = true; UltimateManager.player2Info[1] = false;}
            if(keyH.spclPressed2 && !gp.player2.alive) {gp.projectiles.attack("Rice", (int) gp.player2.x, (int) gp.player2.y, gp.player2.direction, "player2");}
        }
    }


    @Override
    public void ultimateAttack(String player) {
        if(player.equals("player")){
            UltimateManager.playerInfo[1] = true; gp.player.ultimateCounting = false;}
        if(player.equals("player2")){
            UltimateManager.player2Info[1] = true; gp.player2.ultimateCounting = false;}
    }

    @Override
    public void drawP1(Graphics2D g2) {
        if(UltimateManager.playerInfo[1] && gp.player.direction.equals("right")){g2.drawImage(ultimateRight, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y - 1), gp.TileSize, gp.TileSize, null);}
        if(UltimateManager.playerInfo[1] && gp.player.direction.equals("left")){g2.drawImage(ultimateLeft, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y - 1), gp.TileSize, gp.TileSize, null);}
    }

    @Override
    public void drawP2(Graphics2D g2) {
        if(UltimateManager.player2Info[1] && gp.player2.direction.equals("right")){g2.drawImage(ultimateRight, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y - 1), gp.TileSize, gp.TileSize, null);}
        if(UltimateManager.player2Info[1] && gp.player2.direction.equals("left")){g2.drawImage(ultimateLeft, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y - 1), gp.TileSize, gp.TileSize, null);}
    }
}