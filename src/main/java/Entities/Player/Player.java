package Entities.Player;

import java.awt.*;

import Entities.Entity;
import Main.GamePanel;
import Controls.KeyHandler;
import Avatar.Avatar;
import Avatar.CharacterManager;

public class Player extends Entity {
    KeyHandler keyH;
    public boolean upPressed, downPressed, leftPressed, rightPressed, basicPressed, attackTwoPressed, attackThreePressed, ultimatePressed, dashPressed;
    public boolean attackOnePressed;

    //Wave Dashing Logic
    final int dashCOOLDOWN = 120;
    int dashCounter = 0;

    public boolean rightLetGo, leftLetGo;
    public int directionCounterRight, directionCounterLeft;
    public int expirationCounter;

    final int dashSpeed = 20;

    public Player(GamePanel gp, KeyHandler keyH, Avatar avatar, int playerNumber, int x, int y) {
        super(gp);

        this.keyH = keyH;
        this.playerNumber = playerNumber;
        this.x = x;
        this.y = y;
        this.avatar = avatar;
        specialCOOLDOWN = avatar.specialCOOLDOWN;
        basicCOOLDOWN = avatar.basicCOOLDOWN;
        ultimateDELAY = avatar.ultimateDELAY;

        //Hitbox Data
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 0;
        solidArea.width = 32;
        solidArea.height = 32;

        ultimateProgress = 0;

        setDefaultValues();
        getPlayerImages();
    }

    public void setDefaultValues(){
        direction = "right";
        upDown = "null";
        inertia = avatar.inertia;
        maxHealth = avatar.maxHealth;
        health = maxHealth;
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
        characterImages = CharacterManager.getPlayerImages(avatar.name);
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
        if(health > maxHealth) {health = maxHealth;}
        dashCounter++;
        if(dashPressed && dashCounter > dashCOOLDOWN) {
            maxSpeed = dashSpeed;
            if(direction.equals("left")) {
                xSpeed = (double) -dashSpeed / avatar.inertia;
            } if(direction.equals("right")) {
                xSpeed = (double) dashSpeed / avatar.inertia;
            }
            dashCounter = 0;
            dashing = true;
        }

        if(dashing) {
            leftPressed = false;
            rightPressed = false;
            if (Math.abs(xSpeed) <= 5) {
                dashing = false;
                maxSpeed = avatar.maxSpeed;
            }
        }

        gp.cChecker.checkTile(this);
        entityUtil.updatePhysics(this);
        if(upPressed && ySpeed <= 0) {
            entityUtil.jump(this);
        }
        if(leftPressed) {
            entityUtil.moveLeft(this);
            spriteCounter++;
        } else if(rightPressed) {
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
        else {alive = false;}

        if(basicCOUNTER < basicCOOLDOWN) {basicCOUNTER++;}

        avatar.updateBasic(this);
        avatar.updateSpecial(this);
        avatar.updateUltimate(this);
        keyH.updateKeys(this);

        //Image Flashing
        if(lastHealth != health && !attackedRecently) {
            attackedCounter = 0;
            flashCounter = 0;
            attackedRecently = true;
        }
        lastHealth = health;
    }

   @Override
    public void draw(Graphics2D g2) {
        entityUtil.drawCharacter(this);
        gp.guiManager.drawGUI(this, g2);
        if(attackedRecently) {
            attackedCounter++;
            if(attackedCounter < 3) {g2.drawImage(image, (int) Math.round(x), (int) Math.round(y) + solidArea.y, solidArea.width + 2 * solidArea.x, solidArea.width + 2 * solidArea.x, null);}
            if(attackedCounter >= 6) {attackedCounter = 0; flashCounter++;}
            if(flashCounter > 3) {attackedRecently = false;}
        } else {g2.drawImage(image, (int) Math.round(x), (int) Math.round(y) + solidArea.y, solidArea.width + 2 * solidArea.x, solidArea.width + 2 * solidArea.x, null);}
        avatar.draw(this, g2);
    }
}