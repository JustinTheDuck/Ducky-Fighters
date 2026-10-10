package Entities.NPC;

import Avatar.CharacterManager;
import Entities.Entity;
import Entities.canAttract;
import Main.GamePanel;
import Objects.Projectiles.Fireball;
import Objects.Projectiles.ProjectileManager;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class Andy extends Entity {
    GamePanel gp;

    BufferedImage image;

    boolean moveLeft, moveRight;
    boolean fall, attack;
    
    BufferedImage[] walking = new BufferedImage[10];
    BufferedImage[] falling = new BufferedImage[10];
    BufferedImage[] attacking = new BufferedImage[10];

    public Andy(GamePanel gp) {
        super(gp);
        x = (double) gp.ScreenWidth / 2;
        y = 0;
        maxHealth = 67676767;
        playerNumber = -1;
        health = maxHealth;
        direction = "right";
        upDown = "null";
        solidArea = new Rectangle();
        solidArea.x = 8;
        solidArea.y = 0;
        solidArea.width = 28;
        solidArea.height = 80;
        maxSpeed = 1;
        this.gp = gp;

        canAttract.attractingEntities.add(this);

        for(int i = 0; i < walking.length / 2; i++) {
            walking[i] = getImage("npc/Andy/Andy_Vo_LeftWalk" + (i + 1));
            walking[i + walking.length / 2] = getImage("npc/Andy/Andy_Vo_RightWalk" + (i + 1));
            falling[i] = getImage("npc/Andy/Andy_Vo_LeftFalling" + (i + 1));
            falling[i + walking.length / 2] = getImage("npc/Andy/Andy_Vo_RightFall" + (i + 1));
            attacking[i] = getImage("npc/Andy/Andy_Vo_LeftAttacking" + (i + 1));
            attacking[i + walking.length / 2] = getImage("npc/Andy/Andy_Vo_RightAttacking" + (i + 1));
        }
    }

    @Override
    public void update() {
        if (!moveLeft && !moveRight && !fall && !attack && Math.random() > 0.99) {
            double action = Math.random();
            spriteNum = 1;

            if (action < 0.4) moveLeft = true;
            else if (action < 0.8) moveRight = true;
            else if (action < 0.9) fall = true;
            else attack = true;
        }
        gp.cChecker.checkTile(this);
        entityUtil.updatePhysics(this);
        if(moveLeft) {
            entityUtil.moveLeft(this);
            spriteCounter++;
            if(Math.random() > 0.99) {moveLeft = false;}
        } else if(moveRight) {
            entityUtil.moveRight(this);
            spriteCounter++;
            if(Math.random() > 0.99) {moveRight = false;}
        } else {
            entityUtil.noMove(this);
        }

        if(fall) {
            spriteCounter++;
            if(spriteNum == 6) {fall = false;}
        }

        if(attack) {
            spriteCounter++;
            if(spriteNum == 6) {
                ProjectileManager.attacks.add(new Fireball((int) Math.round(x), (int) Math.round(y + 10), direction, playerNumber, gp));
                attack = false;
            }
        }

        if(spriteCounter > 10) {
            spriteCounter = 0;
            if(spriteNum == 6) {spriteNum = 1;}
            spriteNum++;
        }
    }

    @Override
    public void draw(Graphics2D g2) {
        switch (direction) {
            case "right":
                if(moveRight) {
                    if(spriteNum == 1) {image = walking[5];}
                    if(spriteNum == 2) {image = walking[6];}
                    if(spriteNum == 3) {image = walking[7];}
                    if(spriteNum == 4) {image = walking[8];}
                    if(spriteNum == 5) {image = walking[9];}
                }
                if(attack) {
                    if(spriteNum == 1) {image = attacking[5];}
                    if(spriteNum == 2) {image = attacking[6];}
                    if(spriteNum == 3) {image = attacking[7];}
                    if(spriteNum == 4) {image = attacking[8];}
                    if(spriteNum == 5) {image = attacking[9];}
                }
                if(fall) {
                    if(spriteNum == 1) {image = falling[5];}
                    if(spriteNum == 2) {image = falling[6];}
                    if(spriteNum == 3) {image = falling[7];}
                    if(spriteNum == 4) {image = falling[8];}
                    if(spriteNum == 5) {image = falling[9];}
                }
                break;
            case "left":
                if(moveLeft) {
                    if(spriteNum == 1) {image = walking[0];}
                    if(spriteNum == 2) {image = walking[1];}
                    if(spriteNum == 3) {image = walking[2];}
                    if(spriteNum == 4) {image = walking[3];}
                    if(spriteNum == 5) {image = walking[4];}
                }
                if(attack) {
                    if(spriteNum == 1) {image = attacking[0];}
                    if(spriteNum == 2) {image = attacking[1];}
                    if(spriteNum == 3) {image = attacking[2];}
                    if(spriteNum == 4) {image = attacking[3];}
                    if(spriteNum == 5) {image = attacking[4];}
                }
                if(fall) {
                    if(spriteNum == 1) {image = falling[0];}
                    if(spriteNum == 2) {image = falling[1];}
                    if(spriteNum == 3) {image = falling[2];}
                    if(spriteNum == 4) {image = falling[3];}
                    if(spriteNum == 5) {image = falling[4];}
                }
                break;
        }
        g2.drawImage(image, (int) Math.round(x), (int) Math.round(y), 2 * gp.TileSize, 2 * gp.TileSize, null);
    }
    public BufferedImage getImage(String filePath) {
        try {image = ImageIO.read((CharacterManager.class.getClassLoader().getResourceAsStream(filePath + ".png")));}
        catch (Exception e) {
            try {image = ImageIO.read(Objects.requireNonNull(CharacterManager.class.getClassLoader().getResourceAsStream("menu/error/Missing_Tile.png"))); System.out.println("Error: " + filePath + " not found");} catch (
                    IOException ex) {throw new RuntimeException(ex);}}
        return image;
    }
}