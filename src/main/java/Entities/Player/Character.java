package Entities.Player;

import java.awt.image.BufferedImage;

public class Character {
    public String name;
    public int xSpeed = 10;
    public int maxHealth = 10000;
    public int ultimateDELAY = 50;
    public int basicCOOLDOWN = -1;
    public int specialCOOLDOWN = -1;
    public int inertia = 1;
    BufferedImage[] characterImages = new BufferedImage[12];
    public BufferedImage characterSelection;
}
