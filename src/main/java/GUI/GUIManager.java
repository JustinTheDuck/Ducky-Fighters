package GUI;

import Avatar.Avatar;
import Avatar.CharacterManager;
import Entities.Player.Player;
import Main.GamePanel;
import Menu.CharacterSelection.CharacterSelection;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Objects;

import javax.imageio.ImageIO;

import static GUI.GUIConstants.*;

public class GUIManager {
    BufferedImage healthBarRight, healthEmpty, healthFull, healthIndicatorRight;
    BufferedImage spclBarRight_0, spclBarRight_1, spclBarRight_2, spclBarRight_3, spclBarRight_4;
    BufferedImage ultBarRight, ultEmpty, ultFull, ultIndicatorRight;

    GamePanel gp;

    int yPosition;

    public GUIManager(GamePanel gp) {
        this.gp = gp;
        images();
        yPosition = gp.ScreenHeight - 2 * ySize;
    }

    public void images() {
        healthBarRight = getImage("UI/HealthBar/HealthBarRight");
        healthEmpty = getImage("UI/HealthBar/HealthEmpty");
        healthFull = getImage("UI/HealthBar/HealthFull");
        healthIndicatorRight = getImage("UI/HealthBar/HealthIndicatorRight");
        spclBarRight_0 = getImage("UI/SpclBar/SpclBarRight_0");
        spclBarRight_1 = getImage("UI/SpclBar/SpclBarRight_1");
        spclBarRight_2 = getImage("UI/SpclBar/SpclBarRight_2");
        spclBarRight_3 = getImage("UI/SpclBar/SpclBarRight_3");
        spclBarRight_4 = getImage("UI/SpclBar/SpclBarRight_4");
        ultBarRight = getImage("UI/UltBar/UltBarRight");
        ultEmpty = getImage("UI/UltBar/UltEmpty");
        ultFull = getImage("UI/UltBar/UltFull");
        ultIndicatorRight = getImage("UI/UltBar/UltIndicatorRight");
    }

    public void drawGUI(Player player, Graphics2D g2) {
        int xPos = 0;
        if(CharacterSelection.totalPlayerNumber % 2 == 0) {
            xPos = (gp.ScreenWidth - GUIxOffset * (player.playerNumber - CharacterSelection.totalPlayerNumber) - xSize * (player.playerNumber - CharacterSelection.totalPlayerNumber)) / 2;
        } else {
            xPos = (gp.ScreenWidth - xSize - GUIxOffset * (player.playerNumber - CharacterSelection.totalPlayerNumber) - xSize * (player.playerNumber - CharacterSelection.totalPlayerNumber)) / 2;
        }
        for (Avatar avatar : CharacterManager.characters) {
            if(avatar.name.equals(player.avatar.name)) {g2.drawImage(avatar.characterSelection, xPos, yPosition + characterSize / 2, characterSize / 2, characterSize / 2, null); break;}
        }
        drawHealthBar(xPos, yPosition, player, g2);
        drawSpecialBar(xPos, yPosition, player, g2);
        drawUltimateBar(xPos, yPosition, player, g2);
    }

    public void drawHealthBar(int xPosition, int yPosition, Player player, Graphics2D g2) {
        //Health Indicator Layer first
        g2.drawImage(healthIndicatorRight, xPosition + xOffset / 2, yPosition + yOffset / 2, healthSize, 7, null);
        //Covers or adds to health size
        if(player.health > player.maxHealth/2) {g2.drawImage(healthFull, xPosition + xOffset / 2 + (healthSize * player.health/player.maxHealth) - healthSize / 2, yPosition + yOffset / 2, healthSize / 2, 7, null);}
        if(player.health <= player.maxHealth/2 && player.health >= 0) {g2.drawImage(healthEmpty, xPosition + xOffset / 2 + (healthSize * player.health/player.maxHealth), yPosition + yOffset / 2, healthSize / 2, 7, null);}
        if(player.health < 0) {g2.drawImage(healthEmpty, xPosition + xOffset / 2, yPosition + yOffset, healthSize / 2, 7, null);}
        //Health bar overlay
        g2.drawImage(healthBarRight, xPosition, yPosition, xSize / 2, ySize / 2, null);
    }
    
    public void drawSpecialBar(int xPosition, int yPosition, Player player, Graphics2D g2) {
        final int yLocal = yPosition + 3 * ySize / 2;
        double percent = (double) player.specialCOUNTER / player.specialCOOLDOWN * 100;
        if(percent == 100) {g2.drawImage(spclBarRight_4, xPosition, yLocal, xSize / 2, ySize / 2, null);}
        else if(percent >= 75) {g2.drawImage(spclBarRight_3, xPosition, yLocal, xSize / 2, ySize / 2, null);}
        else if(percent >= 50) {g2.drawImage(spclBarRight_2, xPosition, yLocal, xSize / 2, ySize / 2, null);}
        else if(percent >= 25) {g2.drawImage(spclBarRight_1, xPosition, yLocal, xSize / 2, ySize / 2, null);}
        else {g2.drawImage(spclBarRight_0, xPosition, yLocal, xSize / 2, ySize / 2, null);}

    }
    
    public void drawUltimateBar(int xPosition, int yPosition, Player player, Graphics2D g2) {
        final int yLocal = yPosition + ySize;
        g2.drawImage(ultIndicatorRight, xPosition + xOffset/2, yLocal + yOffset/2, healthSize, 7, null);
        //Covers or adds to Ult size
        if(player.ultimateProgress > 50) {g2.drawImage(ultFull, xPosition + xOffset/2 + (healthSize * player.ultimateProgress/100) - healthSize/2, yLocal + yOffset/2, 50, 7, null);}
        else {g2.drawImage(ultEmpty, xPosition + xOffset/2 + (healthSize * player.ultimateProgress/100), yLocal + yOffset/2, healthSize / 2, 7, null);}
        //Ult bar overlay
        g2.drawImage(ultBarRight, xPosition, yLocal, xSize/2, ySize/2, null);
    }

    public BufferedImage getImage(String filePath) {
        BufferedImage image = null;
        try {
            image = ImageIO.read(Objects.requireNonNull(getClass().getClassLoader().getResourceAsStream(filePath + ".png")));
        } catch (IOException e) {}
        return image;
    }
}
