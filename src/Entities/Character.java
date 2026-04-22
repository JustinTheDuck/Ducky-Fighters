package Entities;

import java.awt.image.BufferedImage;

public class Character {
    public String name;
    int xSpeed = 10;
    int maxHealth = 10000;
    int ultimateDELAY = 50;
    int basicCOOLDOWN = -1;
    int specialCOOLDOWN = -1;
    int inertia = 1;
    BufferedImage[] characterImages = new BufferedImage[12];
    public BufferedImage characterSelection;
}
