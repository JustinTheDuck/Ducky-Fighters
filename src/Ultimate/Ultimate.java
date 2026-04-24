package Ultimate;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

public abstract class Ultimate {
    BufferedImage image;

    public abstract void ultimateAttack(String player);
    public abstract void updateP1();
    public abstract void updateP2();
    public abstract void drawP1(Graphics2D g2);
    public abstract void drawP2(Graphics2D g2);

    public BufferedImage getImage(String filePath) {
        try {
            image = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream("player/" + filePath + ".png")));
        } catch (IOException e) {
            e.printStackTrace();
        }
        return image;
    }
}