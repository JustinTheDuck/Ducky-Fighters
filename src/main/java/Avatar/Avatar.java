package Avatar;

import Entities.Entity;
import Entities.Player.Player;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public class Avatar {
    public String name;
    public int xSpeed = 10;
    public int maxHealth = 10000;
    public int ultimateDELAY = 50;
    public int basicCOOLDOWN = -1;
    public int specialCOOLDOWN = -1;
    public int inertia = 1;
    public int maxSpeed = 5;
    public BufferedImage[] characterImages = new BufferedImage[12];
    public BufferedImage characterSelection;

    public void updateBasic(Player player) {}
    public void updateSpecial(Player player) {}
    public void updateSpecialTwo(Player player) {}
    public void updateUltimate(Player player) {}
    public void draw(Player player, Graphics2D g2) {}

    public static BufferedImage getImage(String filePath) {
        BufferedImage image = null;
        try {
            image = ImageIO.read((Objects.requireNonNull(CharacterManager.class.getClassLoader().getResourceAsStream("player/" + filePath + ".png"))));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }
}
