package Entities.Player;

import java.awt.*;

import Entities.Entity;
import Main.GamePanel;
import Main.KeyHandler;
import Avatar.Avatar;
import Avatar.CharacterManager;

public class Player extends Entity {
    KeyHandler keyH;
    public Avatar avatar;
    public boolean upPressed, leftPressed, rightPressed, basicPressed, specialPressed, ultimatePressed;

    public Player(GamePanel gp, KeyHandler keyH, Avatar avatar, int playerNumber, int x, int y) {
        super(gp);

        this.keyH = keyH;
        this.playerNumber = playerNumber;
        this.x = x;
        this.y = y;
        this.avatar = avatar;

        //Hitbox Data
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 0;
        solidArea.width = 32;
        solidArea.height = 32;

        ultimateProgress = 0;

        setDefaultValues();
    }

    public void setDefaultValues(){
        //Get default starting values for character
        direction = "right";
        upDown = "null";
        touchingX = false;
        touchingY = false;
        ultimateCounting = true;
        alive = false;
        ultimateProgress = 0;
        spriteNum = 1;
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 0;
        solidArea.width = 32;
        solidArea.height = 32;
    }

    public void getPlayerImages() {
        characterImages = CharacterManager.getPlayerImages(Character);
        right1 = characterImages[0];
        right2 = characterImages[1];
        right3 = characterImages[2];
        right4 = characterImages[3];
        left1 = characterImages[4];
        left2 = characterImages[5];
        left3 = characterImages[6];
        left4 = characterImages[7];
        upRight = characterImages[8];
        upLeft = characterImages[9];
        downRight = characterImages[10];
        downLeft = characterImages[11];
    }

    @Override
    public void update(){
        gp.cChecker.checkTile(this);
        entityUtil.updatePhysics(this);
        if(keyH.upPressed && ySpeed <= 0) {
            entityUtil.jump(this);
        }
        if(keyH.leftPressed) {
            entityUtil.moveLeft(this);
            spriteCounter++;
        } else if(keyH.rightPressed) {
            entityUtil.moveRight(this);
            spriteCounter++;
        } else {entityUtil.noMove(this);}

        //increment ultimate meter based on DELAY and completion time
        if(ultimateCounting) {
            ultimateNum++;
            if(ultimateNum >= ultimateDELAY){
                if(ultimateProgress < 100) {ultimateProgress++;}
                ultimateNum = 0;
            }
        }
        if(specialCOUNTER < specialCOOLDOWN) {specialCOUNTER++;}
        else if(specialCOUNTER == specialCOOLDOWN) {alive = false;}

        avatar.updateBasic(this);
        avatar.updateSpecial(this);
        avatar.updateUltimate(this);
        keyH.updateKeys(this);
    }

   @Override
    public void draw(Graphics2D g2) {
        entityUtil.drawCharacter(this);
        if(!gp.healthBar.hit) {
            g2.drawImage(image, (int) Math.round(x), (int) Math.round(y) + solidArea.y, solidArea.width + 2 * solidArea.x, solidArea.width + 2 * solidArea.x, null);
        } else {
            attacked++;
            if(attacked % 12 >= 6) {g2.drawImage(image, (int) Math.round(x), (int) Math.round(y) + solidArea.y, solidArea.width + 2 * solidArea.x, solidArea.width + 2 * solidArea.x, null);}
        }
        avatar.draw(this, g2);
    }
}