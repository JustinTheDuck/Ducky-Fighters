package Avatar;

import Main.GamePanel;
import Main.KeyHandler;

import java.awt.*;
import java.awt.image.BufferedImage;

public class MathUltimate extends Ultimate{
    GamePanel gp;
    KeyHandler keyH;

    int[] lastPlayerData = new int[4];
    int ultimateDecrement = 0;
    int ultimateDecrement2 = 0;

    public BufferedImage domain;
    public MathUltimate(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        domain = getImage("Math/ultimate/DomainExpansion");
    }

    @Override
    public void ultimateAttack(String player) {
        if(player.equals("player")){
            UltimateManager.playerInfo[1] = true; gp.player.ultimateCounting = false;
            lastPlayerData[0] = (int) gp.player2.x;
            lastPlayerData[1] = (int) gp.player2.y;
            lastPlayerData[2] = gp.player2.specialCOUNTER;
            lastPlayerData[3] = gp.player2.ultimateProgress;
        }
        if(player.equals("player2")){
            UltimateManager.player2Info[1] = true; gp.player2.ultimateCounting = false;
            lastPlayerData[0] = (int) gp.player.x;
            lastPlayerData[1] = (int) gp.player.y;
            lastPlayerData[2] = gp.player.specialCOUNTER;
            lastPlayerData[3] = gp.player.ultimateProgress;
        }
    }

    @Override
    public void updateP1() {
        ultimateDecrement++;
        if(UltimateManager.playerInfo[1]) {
            if(ultimateDecrement >= 5) {
                gp.player.ultimateProgress--;
                ultimateDecrement = 0;
            }
            gp.tileM.domainExpansion = true;
            gp.player2.x = lastPlayerData[0];
            gp.player2.y = lastPlayerData[1];
            gp.player2.xSpeed = 0;
            gp.player2.ySpeed = 0;
            gp.player2.specialCOUNTER = lastPlayerData[2];
            gp.player2.ultimateProgress = lastPlayerData[3] - 1;
            if(gp.player.ultimateProgress == 0) {gp.player.ultimateCounting = true; UltimateManager.playerInfo[1] = false; gp.tileM.domainExpansion = false;}
        }
    }

    @Override
    public void updateP2() {
        ultimateDecrement2++;
        if(UltimateManager.player2Info[1]) {
            if(ultimateDecrement2 >= 5) {
                System.out.println("true");
                gp.player2.ultimateProgress--;
                ultimateDecrement2 = 0;
            }
            gp.tileM.domainExpansion = true;
            gp.player.x = lastPlayerData[0];
            gp.player.y = lastPlayerData[1];
            gp.player.xSpeed = 0;
            gp.player.ySpeed = 0;
            gp.player.specialCOUNTER = lastPlayerData[2];
            gp.player.ultimateProgress = lastPlayerData[3] - 1;
            if(gp.player2.ultimateProgress == 0) {gp.player2.ultimateCounting = true; UltimateManager.player2Info[1] = false; gp.tileM.domainExpansion = false;}
        }
    }

    private int getUltimateDecrement2() {
        return ultimateDecrement2;
    }

    @Override
    public void drawP1(Graphics2D g2) {

    }

    @Override
    public void drawP2(Graphics2D g2) {

    }
}
