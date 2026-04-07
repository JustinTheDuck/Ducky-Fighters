package Objects;

import Ultimate.Ultimate;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public abstract class Projectile {
    protected String name = "";
    protected BufferedImage image;
    protected int x = 0;
    protected int y = 0;
    protected int xSpeed = 0;
    protected double ySpeed = 0;
    protected double g = 0.0;
    protected int maxLife = 80;
    protected int life = maxLife;
    protected int damage = 0;
    protected int spriteNumber, spriteCounter, spriteFrequency;
    protected boolean hitOnce = false;
    protected boolean hit = false;
    protected String direction = "";
    protected String user = "";
    protected Rectangle hitbox = new Rectangle(0, 0, 48, 48);

    public abstract void update();
    public abstract void draw(Graphics2D g2);
    public BufferedImage getImage(String filePath) {
        try {
            image = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(filePath + ".png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }
    public boolean collided(int x, int y, Rectangle hitbox) {
        int xLeft = x + hitbox.x;
        int xRight = x + hitbox.x + hitbox.width;
        int yBottom = y + hitbox.y + hitbox.height;
        int yTop = y + hitbox.y;
        return Ultimate.playerHitbox[1] >= xLeft && Ultimate.playerHitbox[0] <= xRight && Ultimate.playerHitbox[3] >= yTop && Ultimate.playerHitbox[2] <= yBottom;
    }
}