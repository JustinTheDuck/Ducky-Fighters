package Objects.Projectiles;

import Entities.Entity;
import Main.GamePanel;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public abstract class Projectile extends Entity {
    public static BufferedImage image;
    public boolean hitOnce = false;
    protected double g = 0.0;
    protected int maxLife = 80;
    protected int life = maxLife;
    protected int damage = 0;
    protected int spriteNumber, spriteCounter, spriteFrequency;
    protected int playerNumber;
    public Rectangle hitbox = new Rectangle(0, 0, 48, 48);

    public Projectile(GamePanel gp) {super(gp);}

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