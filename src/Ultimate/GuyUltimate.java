package Ultimate;

import Constants.Damage;
import Entities.CharacterManager;
import Main.GamePanel;
import Main.KeyHandler;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class GuyUltimate {
    GamePanel gp;
    KeyHandler keyH;

    public BufferedImage image, meth;

    //Ultimate data
    int ultimateDecrement, ultimateDecrement2;
    final int ultimateDecrementCondition = 2;
    int meatball, meatball2;
    final int meatballSpawnCondition = 5;

    //Meth data
    public int currentTime, currentTime2;
    public final int COOLDOWN = 180;
    public boolean special, special2;
    static int maxLife = 120;
    static int specialCounter, specialCounter2;
    int x, y, x2, y2;
    int[] methHitbox = new int[4];
    int[] methHitbox2 = new int[4];
    public int methDAMAGE = Damage.spikeDamage;
    Rectangle MethHitbox = new Rectangle(0, 0, 48, 48);
    
    //Basic Data

    public GuyUltimate(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        getImages();
    }

    public void getImages() {
        meth = getImage("basic_attack/Guy_Meth");
    }


    public void ultimateAttack(String player) {
        if (player.equals("player") && gp.player.Character.equals("Guy")) {Ultimate.playerInfo[1] = true; ultimateDecrement = 0; gp.player.ultimateCounting = false;}
        if (player.equals("player2") && gp.player2.Character.equals("Guy")) {Ultimate.player2Info[1] = true; ultimateDecrement2 = 0; gp.player2.ultimateCounting = false;}
    }

    public void updateP1() {
        if (Ultimate.playerInfo[1]) {
            ultimateDecrement++;
            if (ultimateDecrement >= ultimateDecrementCondition) {
                meatball++; ultimateDecrement = 0; gp.player.ultimateProgress--;
                if (meatball >= meatballSpawnCondition) {gp.projectiles.attack("Guy", gp.player.x, gp.player.y, "right", "playerUlt"); meatball = 0;}
                if (gp.player.ultimateProgress <= 0) {gp.player.ultimateCounting = true; Ultimate.playerInfo[1] = false;}}}
    }

    public void updateP2() {
        if (Ultimate.player2Info[1]) {
            ultimateDecrement2++;
            if (ultimateDecrement2 >= ultimateDecrementCondition) {
                meatball2++; ultimateDecrement2 = 0; gp.player2.ultimateProgress--;
                if (meatball2 >= meatballSpawnCondition) {gp.projectiles.attack("Guy", gp.player2.x, gp.player2.y, "right", "player2Ult"); meatball2 = 0;}
                if (gp.player2.ultimateProgress <= 0) {gp.player2.ultimateCounting = true; Ultimate.player2Info[1] = false;}
            }
        }
    }

    public void drawP1(Graphics2D g2) {
        if(special) {g2.drawImage(meth, x, y, gp.TileSize, gp.TileSize, null);}
    }

    public void drawP2(Graphics2D g2) {
        if(special2) {g2.drawImage(meth, x2, y2, gp.TileSize, gp.TileSize, null);}
    }

    public BufferedImage getImage(String filePath) {
        try {image = ImageIO.read((CharacterManager.class.getClassLoader().getResourceAsStream("player/Guy/" + filePath + ".png")));}
        catch (Exception e) {
            try {image = ImageIO.read(Objects.requireNonNull(CharacterManager.class.getClassLoader().getResourceAsStream("menu/error/Missing_Tile.png"))); System.out.println("Error: " + filePath + " not found");} catch (
                    IOException ex) {throw new RuntimeException(ex);}}
        return image;
    }
}

