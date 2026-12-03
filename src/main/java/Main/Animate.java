package Main;

import javax.swing.*;
import java.awt.image.BufferedImage;
import java.text.MessageFormat;

import static Avatar.CharacterManager.getImage;

public class Animate extends GamePanel implements Runnable{
    Thread animationThread;
    BufferedImage image;

    @Override
    public void run() {
        double delta = 0;
        double drawInterval = (double) 1000000000 / FPS;

        double lastTime = System.nanoTime();
        long currentTime;
        while (animationThread != null) {
            currentTime = System.nanoTime();
            delta += (currentTime - lastTime) / drawInterval;
            lastTime = currentTime;

            if (delta >= 1) {
            draw("","");
            }
        }

    }

    public void draw(String condition, String direction) {
        image = getImage(MessageFormat.format("player/{0}/{1}", condition, direction));
        g2.drawImage(image, 0, 0, null);
    }
}
