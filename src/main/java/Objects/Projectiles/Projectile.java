package Objects.Projectiles;

import Entities.Entity;
import Main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public abstract class Projectile {
    protected GamePanel gp;
    protected String name = "";
    public static BufferedImage image;
    public int x = 0;
    public int y = 0;
    public boolean hitOnce = false;
    protected int xSpeed = 0;
    protected double ySpeed = 0;
    protected double g = 0.0;
    protected int maxLife = 80;
    protected int life = maxLife;
    protected int damage = 0;
    protected int spriteNumber, spriteCounter, spriteFrequency;
    protected int playerNumber;
    protected String direction = "";
    public String user = "";
    public Rectangle hitbox = new Rectangle(0, 0, 48, 48);

    public abstract void update();
    public abstract void draw(Graphics2D g2);
    public abstract void onHit(Entity entity);
    public BufferedImage getImage(String filePath) {
        try {
            image = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(filePath + ".png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }
}