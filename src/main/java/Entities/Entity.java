package Entities;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;
import javax.imageio.ImageIO;

import Avatar.Avatar;
import Constants.CharacterAttributes;
import Main.GamePanel;

public class Entity {
    public GamePanel gp;
    public EntityUtil entityUtil = new EntityUtil();
    //Entity Data
    public Avatar avatar;
    public double x, y;
    public int jumpSpeed = 10;
    public double ySpeed;
    public BufferedImage right1, right2, right3, right4, left1, left2, left3, left4, upRight, upLeft, downRight, downLeft, image;
    public String direction;
    public String upDown;
    public boolean touchingX;
    public boolean touchingY;
    public int jump;
    public int fall;
    public Rectangle solidArea = new Rectangle(0, 0, 48, 48);
    public int health, maxHealth;
    public String Character;
    public int inertia;
    public String user;
    public boolean dashing;
    protected BufferedImage[] characterImages = new BufferedImage[12];

    //Ultimate data
    public int ultimateProgress;
    public int ultimateDELAY;
    public int ultimateNum = 0;
    public boolean ultimateCounting;

    //Basic Attack data
    public int playerNumber;
    public int basicCOOLDOWN;
    public int basicCOUNTER;

    public int specialCOOLDOWN;
    public int specialCOUNTER;

    public double gravity = 0.5;

    //animations
    public int spriteCounter = 0;
    public int spriteNum = 1;

    //Projectile data
    public String name;
    public int life, maxLife;
    public int damage;
    public boolean alive;

    //Image Flashing when hit
    public int attackedCounter = 0;
    public int flashCounter;
    public boolean attackedRecently;
    public int lastHealth;

    //Momentum for Andy Vo
    public double xSpeed;
    public double xAcceleration;
    public double maxSpeed = 5.0;
    public double xAccelerationDecay = -0.25;
    public double xAccelerationIncrease = 0.25;
    public double baseAcceleration = CharacterAttributes.baseAcceleration;

    public void update() {}
    public void draw(Graphics2D g2) {}
    public Entity(GamePanel gp) {
        this.gp = gp;
    }
}