package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;

import Main.GamePanel;
import Main.KeyHandler;

public class Player extends Entity{
    KeyHandler keyH;

    public Player(GamePanel gp, KeyHandler keyH) {
        //Calling superclass of constructor
        super(gp);

        this.keyH = keyH;
        //Hitbox Data
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 0;
        solidArea.width = 32;
        solidArea.height = 32;

        ultimateProgress = 0;

        setDefaultValues();
        CharacterLoader.init();
    }

    public void setDefaultValues(){
        //Get default starting values for character
        user = "player";
        x = 150;
        y = 100;
        direction = "right";
        upDown = "null";
        touchingX = false;
        touchingY = false;
        ultimateCounting = true;
        alive = false;
        ultimateProgress = 0;
        spriteNum = 1;
    }

    public void startGame() {
        Character character = CharacterLoader.getCharacter(Character);
        xSpeed = character.xSpeed;
        maxHealth = character.maxHealth;
        ultimateDELAY = character.ultimateDELAY;
        basicCOOLDOWN = character.basicCOOLDOWN;
        inertia = character.inertia;
        specialCOOLDOWN = character.specialCOOLDOWN;
        xAccelerationDecay = xAccelerationDecay / inertia;
        xAccelerationIncrease = xAccelerationIncrease / inertia;
        health = maxHealth;
        getPlayerImages();
    }

    public void getPlayerImages() {
        characterImages = CharacterLoader.getPlayerImages(Character);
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
        gp.playerUtil.updateSpecial(this);
        basicCOUNTER++;

        //increment ultimate meter based on DELAY and completion time
        if(ultimateCounting) {
            ultimateNum++;
            if(ultimateNum >= ultimateDELAY){
                if(ultimateProgress < 100) {ultimateProgress++;}
                ultimateNum = 0;
            }
        }

        //When to fire projectile
        if (keyH.spclPressed && !alive) {
            gp.projectiles.attack(Character, x, y, direction, "player");
        }
   }

   //For some knockback lol
   public void addXVelocity(double xVelocity) {
        xSpeed += xVelocity;
   }

   //drawTitleScreen player
    public void draw(Graphics2D g2) {
        entityUtil.drawCharacter(this);
        if(!gp.healthBar.hit) {
            g2.drawImage(image, x, y, gp.TileSize, gp.TileSize, null);
        } else {
            attacked++;
            if(attacked % 12 >= 6) {g2.drawImage(image, x, y, gp.TileSize, gp.TileSize, null);}
        }
    }
}