package Ultimate;

import Constants.Damage;
import Entities.Player.PlayerUtil;
import Main.GamePanel;
import Main.KeyHandler;

import java.awt.*;
import java.awt.image.BufferedImage;

import static java.lang.Math.pow;
import static java.lang.Math.sqrt;

public class ZombieUltimate extends Ultimate {
    GamePanel gp;
    KeyHandler keyH;

    public BufferedImage basicLeft, basicRight, basicLeftJump, basicLeftDown, basicRightJump, basicRightDown;
    public BufferedImage ultimate;

    //Basic
    boolean basicHit = false;
    boolean basicHit2 = false;
    int basicCounter, basicCounter2;
    final int life = 30;
    Rectangle BasicHitbox = new Rectangle(16, 16, 16, 16);
    int[] basicHitbox = new int[4];
    int[] basicHitbox2 = new int[4];

    //Ultimate
    int bottomRow, leftColumn, rightColumn;
    int bottomRow2, leftColumn2, rightColumn2;
    Rectangle AppleHitbox = new Rectangle(0, 0, 48, 48);
    //X and Y Locations of the apple
    int ultX, ultY;
    int ultX2, ultY2;
    //YSpeed (not gravity affected because I'm lazy)
    int ySpeed = 6;
    //Tiles the apple is colliding with
    int tileNum1, tileNum2;
    //How much poison affects the player
    int PoisonDAMAGE = 0, PoisonDAMAGE2 = 0;

    public ZombieUltimate(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
        //Basic && Ultimate Images
        getImages();
    }

    public void reset() {
        PoisonDAMAGE = 0;
        PoisonDAMAGE2 = 0;
    }

    public void updateHitbox() {
        //Basic Hitbox of Player 1
        basicHitbox[0] = (int) Math.round(gp.player.x) + BasicHitbox.x;
        basicHitbox[1] = (int) Math.round(gp.player.x) + BasicHitbox.x + BasicHitbox.width;
        basicHitbox[2] = (int) Math.round(gp.player.y) + BasicHitbox.y;
        basicHitbox[3] = (int) Math.round(gp.player.y) + BasicHitbox.y + BasicHitbox.height;
        //Basic Hitbox of Player 2
        basicHitbox2[0] = (int) Math.round(gp.player2.x) + BasicHitbox.x;
        basicHitbox2[1] = (int) Math.round(gp.player2.x) + BasicHitbox.x + BasicHitbox.width;
        basicHitbox2[2] = (int) Math.round(gp.player2.y) + BasicHitbox.y;
        basicHitbox2[3] = (int) Math.round(gp.player2.y) + BasicHitbox.y + BasicHitbox.height;
        //Tile locations of the apple for player 1
        leftColumn = ultX/gp.TileSize;
        rightColumn = (ultX + AppleHitbox.width)/gp.TileSize;
        bottomRow = (ultY + ySpeed)/gp.TileSize;
        //Tile locations of the apple for player 2
        leftColumn2 = ultX2/gp.TileSize;
        rightColumn2 = (ultX2 + AppleHitbox.width)/gp.TileSize;
        bottomRow2 = (ultY2 + ySpeed)/gp.TileSize;
    }

    @Override
    public void updateP2() {
        updateHitbox();
        //Player 2 Punch
        if(UltimateManager.player2Info[0] && gp.player2.Character.equals("Zombie")) {
            basicCounter2++;
            if(!basicHit2 && PlayerUtil.collided(gp.player.x, gp.player.y, BasicHitbox, "player")) {gp.player.health -= Damage.zombiePunchDamage; basicHit2 = true; gp.player2.basicCOUNTER = 0;}
            //When to kill Punch
            if (life <= basicCounter2) {gp.player2.basicCOUNTER = 0; UltimateManager.player2Info[0] = false; basicCounter2 = 0; basicHit2 = false;}
        }
        //Apple data/When to calculate damage
        if(UltimateManager.player2Info[1] && gp.player2.Character.equals("Zombie")) {
            ultY2 += ySpeed;
            tileNum1 = gp.tileM.mapTileNum[leftColumn2][bottomRow2]; tileNum2 = gp.tileM.mapTileNum[rightColumn2][bottomRow2];
            if(gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                UltimateManager.player2Info[1] = false; calculateDamage("player2"); PoisonDAMAGE2+= Damage.poisonDamage;}
        }
        gp.player2.health -= PoisonDAMAGE;
    }

    @Override
    public void updateP1() {
        updateHitbox();
        //Player 1 Punch
        if(UltimateManager.playerInfo[0]) {
            basicCounter++;
            if(!basicHit && PlayerUtil.collided(gp.player2.x, gp.player2.y, BasicHitbox, "player2")) {gp.player2.health -= Damage.zombiePunchDamage; basicHit = true; gp.player.basicCOUNTER = 0;}
            //When to kill Punch
            if (life <= basicCounter) {gp.player.basicCOUNTER = 0; UltimateManager.playerInfo[0] = false; basicCounter = 0; basicHit = false;}
        }
        if(UltimateManager.playerInfo[1]) {
            ultY += ySpeed;
            tileNum1 = gp.tileM.mapTileNum[leftColumn][bottomRow]; tileNum2 = gp.tileM.mapTileNum[rightColumn][bottomRow];
            if(gp.tileM.tile[tileNum1].collision || gp.tileM.tile[tileNum2].collision) {
                UltimateManager.playerInfo[1] = false; calculateDamage("player"); PoisonDAMAGE += Damage.poisonDamage;}
        }
        gp.player.health -= PoisonDAMAGE2;
    }

    public void getImages() {
        basicLeft = getImage("Zombie/basic_attack/Zombie_PunchLeft");
        basicLeftDown = getImage("Zombie/basic_attack/Zombie_PunchLeftDown");
        basicLeftJump = getImage("Zombie/basic_attack/Zombie_PunchLeftJump");
        basicRight = getImage("Zombie/basic_attack/Zombie_PunchRight");
        basicRightDown = getImage("Zombie/basic_attack/Zombie_PunchRightDown");
        basicRightJump = getImage("Zombie/basic_attack/Zombie_PunchRightJump");
        ultimate = getImage("Zombie/ultimate/Apple");
    }

    public void calculateDamage(String player) {
        int distance = (int) sqrt(pow(ultX - gp.player2.x, 2) + pow(ultY - gp.player2.y, 2));
        int distance2 = (int) sqrt(pow(ultX2 - gp.player.x, 2) + pow(ultY2 - gp.player.y, 2));
        int damage = 100 - distance;
        int damage2 = 100 - distance2;
        if(damage > 0 && player.equals("player")) {gp.player2.health -= damage;}
        if(damage2 > 0 && player.equals("player2")) {gp.player.health -= damage2;}
    }

    public void basicAttack(String player) {
        if(player.equals("player")) {
            UltimateManager.playerInfo[0] = true; basicHit = false;}
        if(player.equals("player2")) {
            UltimateManager.player2Info[0] = true; basicHit2 = false;}
    }

    @Override
    public void ultimateAttack(String player) {
        if(player.equals("player")) {UltimateManager.playerInfo[1] = true; ultX = (int) gp.player.x; ultY = 0; gp.player.ultimateProgress = 0;}
        if(player.equals("player2")) {UltimateManager.player2Info[1] = true; ultX2 = (int) gp.player2.x; ultY2 = 0; gp.player2.ultimateProgress = 0;}
    }

    @Override
    public void drawP1(Graphics2D g2) {
        if(UltimateManager.playerInfo[0]) {
            if(gp.player.direction.equals("left") && gp.player.upDown.equals("up")) {g2.drawImage(basicLeftJump, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player.direction.equals("left") && gp.player.upDown.equals("null")) {g2.drawImage(basicLeft, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player.direction.equals("left") && gp.player.upDown.equals("down")) {g2.drawImage(basicLeftDown, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player.direction.equals("right") && gp.player.upDown.equals("up")) {g2.drawImage(basicRightJump, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player.direction.equals("right") && gp.player.upDown.equals("null")) {g2.drawImage(basicRight, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player.direction.equals("right") && gp.player.upDown.equals("down")) {g2.drawImage(basicRightDown, (int) Math.round(gp.player.x), (int) Math.round(gp.player.y), gp.TileSize, gp.TileSize, null);}
        }
        if(UltimateManager.playerInfo[1]) {g2.drawImage(ultimate, ultX, ultY, gp.TileSize, gp.TileSize, null);}
    }

    @Override
    public void drawP2(Graphics2D g2) {
        if(UltimateManager.player2Info[0]) {
            if(gp.player2.direction.equals("left") && gp.player2.upDown.equals("up")) {g2.drawImage(basicLeftJump, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player2.direction.equals("left") && gp.player2.upDown.equals("null")) {g2.drawImage(basicLeft, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player2.direction.equals("left") && gp.player2.upDown.equals("down")) {g2.drawImage(basicLeftDown, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player2.direction.equals("right") && gp.player2.upDown.equals("up")) {g2.drawImage(basicRightJump, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player2.direction.equals("right") && gp.player2.upDown.equals("null")) {g2.drawImage(basicRight, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), gp.TileSize, gp.TileSize, null);}
            if(gp.player2.direction.equals("right") && gp.player2.upDown.equals("down")) {g2.drawImage(basicRightDown, (int) Math.round(gp.player2.x), (int) Math.round(gp.player2.y), gp.TileSize, gp.TileSize, null);}
        }
        if(UltimateManager.player2Info[1]) {g2.drawImage(ultimate, ultX2, ultY2, gp.TileSize, gp.TileSize, null);}
    }
}