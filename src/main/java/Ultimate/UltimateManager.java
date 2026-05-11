package Ultimate;

import java.awt.*;

import Entities.Player.PlayerUtil;
import Main.GamePanel;
import Main.KeyHandler;

public class UltimateManager {
    GamePanel gp;
    KeyHandler keyH;

    public DuckUltimate duckUltimate;
    public RiceUltimate riceUltimate;
    public ZombieUltimate zombieUltimate;
    public GuyUltimate guyUltimate;
    public JaydownUltimate jaydownUltimate;

    public static boolean[] playerInfo = new boolean[2];
    public static boolean[] player2Info = new boolean[2];

    public static int SpriteNum;
    public static int SpriteCounter;

    public UltimateManager(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        duckUltimate = new DuckUltimate(gp, keyH);
        riceUltimate = new RiceUltimate(gp, keyH);
        zombieUltimate = new ZombieUltimate(gp, keyH);
        guyUltimate = new GuyUltimate(gp, keyH);
        jaydownUltimate = new JaydownUltimate(gp, keyH);
        defaultValues();
    }

    public void reset() {
        defaultValues();
        zombieUltimate.reset();
    }

    public void updateHitbox() {
        PlayerUtil.playerHitbox[0] = (int) (gp.player.x + gp.player.solidArea.x);
        PlayerUtil.playerHitbox[1] = (int) (gp.player.x + gp.player.solidArea.x + gp.player.solidArea.width);
        PlayerUtil.playerHitbox[2] = (int) (gp.player.y + gp.player.solidArea.y);
        PlayerUtil.playerHitbox[3] = (int) (gp.player.y + gp.player.solidArea.y + gp.player.solidArea.height);
        PlayerUtil.player2Hitbox[0] = (int) (gp.player2.x + gp.player2.solidArea.x);
        PlayerUtil.player2Hitbox[1] = (int) (gp.player2.x + gp.player2.solidArea.x + gp.player2.solidArea.width);
        PlayerUtil.player2Hitbox[2] = (int) (gp.player2.y + gp.player2.solidArea.y);
        PlayerUtil.player2Hitbox[3] = (int) (gp.player2.y + gp.player2.solidArea.y + gp.player2.solidArea.height);
    }

    public void defaultValues() {
        playerInfo[0] = false;
        playerInfo[1] = false;
        player2Info[0] = false;
        player2Info[1] = false;
    }

    public void update() {
        SpriteCounter++;
        if (SpriteCounter >= 15) {
            SpriteNum++;
        }
        updateHitbox();
        switch (gp.player.Character) {
            case "Duck":
                if (!playerInfo[0] && gp.player.basicCOOLDOWN <= gp.player.basicCOUNTER && keyH.basicPressed) {duckUltimate.basicAttack("player");}
                if (!playerInfo[1] && gp.player.ultimateProgress == 100 && keyH.ultimatePressed) {duckUltimate.ultimateAttack("player");}
                duckUltimate.updateP1();
                break;
            case "Rice":
                if (!playerInfo[1] && gp.player.ultimateProgress == 100 && keyH.ultimatePressed) {riceUltimate.ultimateAttack("player");}
                riceUltimate.updateP1();
                break;
            case "Zombie":
                if (!playerInfo[0] && gp.player.basicCOOLDOWN <= gp.player.basicCOUNTER && keyH.basicPressed) {zombieUltimate.basicAttack("player");}
                if (!playerInfo[1] && gp.player.ultimateProgress == 100 && keyH.ultimatePressed) {zombieUltimate.ultimateAttack("player");}
                zombieUltimate.updateP1();
                break;
            case "Guy":
                if (!playerInfo[1] && gp.player.ultimateProgress == 100 && keyH.ultimatePressed) {guyUltimate.ultimateAttack("player");}
                guyUltimate.updateP1();
                break;
            case "Jaydown":
                jaydownUltimate.updateP1();
                break;
        }
        switch (gp.player2.Character) {
            case "Duck":
                if (!player2Info[0] && gp.player2.basicCOOLDOWN <= gp.player2.basicCOUNTER && keyH.basicPressed2) {duckUltimate.basicAttack("player2");}
                if (!player2Info[1] && gp.player2.ultimateProgress == 100 && keyH.ultimatePressed2) {duckUltimate.ultimateAttack("player2");}
                duckUltimate.updateP2();
                break;
            case "Rice":
                if (!player2Info[1] && gp.player2.ultimateProgress == 100 && keyH.ultimatePressed2) {riceUltimate.ultimateAttack("player2");}
                riceUltimate.updateP2();
                break;
            case "Zombie":
                if (!player2Info[0] && gp.player2.basicCOOLDOWN <= gp.player2.basicCOUNTER && keyH.basicPressed2) {zombieUltimate.basicAttack("player2");}
                if (!player2Info[1] && gp.player2.ultimateProgress == 100 && keyH.ultimatePressed2) {zombieUltimate.ultimateAttack("player2");}
                zombieUltimate.updateP2();
                break;
            case "Guy":
                if (!player2Info[1] && gp.player2.ultimateProgress == 100 && keyH.ultimatePressed2) {guyUltimate.ultimateAttack("player2");}
                guyUltimate.updateP2();
                break;
            case "Jaydown":
                jaydownUltimate.updateP2();
                break;
        }
    }

    public void drawP1(Graphics2D g2) {
        if (gp.player.Character.equals("Duck")) {duckUltimate.drawP1(g2);}
        if (gp.player.Character.equals("Rice")) {riceUltimate.drawP1(g2);}
        if (gp.player.Character.equals("Zombie")) {zombieUltimate.drawP1(g2);}
        if (gp.player.Character.equals("Guy")) {guyUltimate.drawP1(g2);}
    }

    public void drawP2(Graphics2D g2) {
        if (gp.player2.Character.equals("Duck")) {duckUltimate.drawP2(g2);}
        if (gp.player2.Character.equals("Rice")) {riceUltimate.drawP2(g2);}
        if (gp.player2.Character.equals("Zombie")) {zombieUltimate.drawP2(g2);}
        if (gp.player2.Character.equals("Guy")) {guyUltimate.drawP2(g2);}
    }
}