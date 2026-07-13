package Menu;

import Avatar.Avatar;
import Avatar.CharacterManager;
import Entities.EntityManager;
import Entities.Player.Player;
import Main.GamePanel;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;

public class CharacterSelection {
    GamePanel gp;

    String text;
    int textHeight, textLength;

    int[] triangleXPoints = new int[3];
    int[] triangleYPoints = new int[3];
    public static int totalPlayerNumber = 2;
    ArrayList<Avatar> selectedAvatars = new ArrayList<>();
    final int triangleWidth = 48;
    final int nPoints = 3;
    final int offset = 20;

    int[] returnHitbox = new int[4];
    int[] startHitbox = new int[4];

    int characterWidth;

    final int characterRows = 2;
    final int characterColumns = 8;
    final int characterOffset = 5;

    Color c;
    final Color skyBlue = new Color(179, 229, 252);

    int selectionDisplayYLocation;
    int selectionDisplayHeight;

    final int radius = 50;
    final int borderSize = 2;
    final int selectionDisplayWidth = 150;

    final int infoHeight = 20;

    final Color[] playerColors = {new Color(20, 20, 255),};

    BufferedImage player1Image, player2Image;

    int currentPlayerSelection = 1;
    int delay = 0;
    boolean player1Selected = false, player2Selected = false;
    int xLocation1 = 0, yLocation1 = 0, xLocation2 = -67, yLocation2 = 67;
    final int imageSize = 192;

    int startDelay;
    int COUNTDOWN;
    public boolean starting = false;

    public CharacterSelection(GamePanel gp) {
        this.gp = gp;
        characterWidth = (gp.ScreenWidth - triangleWidth) / 2 - 3 * offset;
        selectionDisplayYLocation = 5 * gp.ui.y / 4;
        selectionDisplayHeight = gp.ScreenHeight - selectionDisplayYLocation  - offset - radius / 2;
        CharacterManager.init();
    }

    public void reset() {
        currentPlayerSelection = 1;
        player1Selected = false;
        player2Selected = false;
        //67 for no particular reason (Andy Vo)
        xLocation1 = 0;
        xLocation2 = -67;
        yLocation1 = 0;
        yLocation2 = -67;
        player1Image = null;
        player2Image = null;
    }

    public void drawCharacterSelection(Graphics2D g2) {
        returnHitbox[0] = 0;
        returnHitbox[1] = (int) (gp.TileSize * gp.ui.widthFactor);
        returnHitbox[2] = 0;
        returnHitbox[3] = (int) (gp.TileSize * gp.ui.heightFactor);

        g2.setColor(skyBlue);
        g2.fillRect(0, 5 * gp.ui.y / 4, gp.ScreenWidth, gp.ScreenHeight);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 20F));
        int width = (gp.ScreenWidth - 2 * offset) / characterColumns - characterOffset;
        int height = width / 2;
        delay++;
        for (int a = 0; a < characterRows; a++) {
            for (int b = 0; b < characterColumns; b++) {
                int index = a * characterColumns + b;
                c = new Color(179, 229, 252);
                g2.setColor(c);
                g2.fillRect(offset + (width + characterOffset) * b, gp.TileSize + offset + (width + characterOffset) * a, width, 2 * height);
                g2.setColor(Color.BLACK);
                if(CharacterManager.characters.size() > index) {
                    text = CharacterManager.characters.get(index).name;
                } else {
                    text = "Andy's fault";
                }
                c = new Color(36, 52, 71);
                g2.setColor(c);
                textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight() + 6;
                g2.fillRect(offset + (width + characterOffset) * b, gp.TileSize + offset + width - textHeight + (width + characterOffset) * a, width, textHeight);
                g2.setColor(Color.WHITE);
                g2.drawString(text, offset + (width + characterOffset) * b + 5, gp.TileSize + offset + width + (width + characterOffset) * a - 7);
                if(CharacterManager.characters.size() > index) {
                    g2.drawImage(CharacterManager.characters.get(index).characterSelection, offset + (width + characterOffset) * b, gp.TileSize + offset + width - height - textHeight + (width + characterOffset) * a, width, height, null);
                }
                int[] hitbox = new int[4];
                hitbox[0] = (int) ((offset + (width + characterOffset) * b) * gp.ui.widthFactor);
                hitbox[1] = (int) (hitbox[0] + width * gp.ui.widthFactor);
                hitbox[2] = (int) ((gp.TileSize + offset + (width + characterOffset) * a) * gp.ui.heightFactor);
                hitbox[3] = (int) (hitbox[2] + 2 * height * gp.ui.heightFactor);
            }
        }
        drawSelectionDisplay(60, selectionDisplayYLocation + offset, 1, g2);
    }

    private void drawRightTriangle(int x, int y, int width, int height, boolean flip, Graphics2D g2) {
        if(flip) {width = -width;}
        triangleXPoints[0] = x;
        triangleXPoints[1] = x + width;
        triangleXPoints[2] = triangleXPoints[1];
        triangleYPoints[0] = y + height;
        triangleYPoints[1] = triangleYPoints[0] - height;
        triangleYPoints[2] = triangleYPoints[0];
        g2.fillPolygon(triangleXPoints, triangleYPoints, nPoints);
    }

    private void drawSelection(int x, int y, int size, String Player, Graphics2D g2) {
        Color a = Color.WHITE, b = Color.WHITE;
        final int borderSize = 10;
        if(Player.equals("player")) {
            a = new Color(170, 20, 20);
            b = new Color(255, 20, 20);
            text = "P1";
        } else if(Player.equals("player2")){
            a = new Color(20, 20, 170);
            b = new Color(20, 20, 255);
            text = "P2";
        }
        if(Player.equals("player") || Player.equals("player2")) {
            g2.setColor(a);
            g2.fillOval(x, y, size, size);
            g2.setColor(b);
            g2.fillOval(x + borderSize / 2, y + borderSize / 2, size - borderSize, size - borderSize);
            g2.setColor(Color.WHITE);
            textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight();
            textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            g2.drawString(text, x + size / 2 - textLength / 2, y + size / 2 + textHeight / 2);
        } else if(Player.equals("shared")) {
            g2.setColor(new Color(170, 20, 20));
            g2.fillArc(x, y, size, size, 90, 180);
            g2.setColor(new Color(255, 20, 20));
            g2.fillArc(x + borderSize / 2, y + borderSize / 2, size - borderSize, size - borderSize, 90, 180);
            g2.setColor(new Color(20, 20, 170));
            g2.fillArc(x, y, size, size, 270, 180);
            g2.setColor(new Color(20, 20, 255));
            g2.fillArc(x + borderSize / 2, y + borderSize / 2, size - borderSize, size - borderSize, 270, 180);
            g2.setColor(Color.WHITE);
            text = "P1/2";
            textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight();
            textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            g2.drawString(text, x + size / 2 - textLength / 2, y + size / 2 + textHeight / 2);
        }
    }

    private void startGame() {
        starting = true;
        COUNTDOWN = 3;
        for(int i = 0; i < selectedAvatars.size(); i++) {
            EntityManager.Entities.add(new Player(gp, gp.keyH, selectedAvatars.get(i), i + 1, 100 + 100 * i, 150));
        }
    }

    public void drawSelectionDisplay(int xLocation, int yLocation, int playerNumber, Graphics2D g2) {
        g2.setColor(Color.BLACK);
        g2.fillArc(xLocation, yLocation, radius, radius, 90, 90);
        g2.fillRect(xLocation, yLocation + radius / 2, borderSize, selectionDisplayHeight);
        g2.fillRect(xLocation + radius / 2, yLocation, selectionDisplayWidth - radius / 2, borderSize);
        g2.fillRect(xLocation + selectionDisplayWidth, yLocation, borderSize, selectionDisplayHeight + radius);

        g2.setColor(playerColors[playerNumber - 1]);
        g2.fillRect(xLocation, gp.ScreenHeight - infoHeight, selectionDisplayWidth + borderSize, infoHeight);
        g2.fillRect(xLocation, gp.ScreenHeight -  3 * infoHeight / 2, selectionDisplayWidth / 2, infoHeight / 2);
        g2.fillArc(xLocation, gp.ScreenHeight - 2 * infoHeight, infoHeight, infoHeight, 90, 90);
        g2.fillRect(xLocation + infoHeight / 2, gp.ScreenHeight - 2 * infoHeight, selectionDisplayWidth / 2 - infoHeight, infoHeight / 2);
        drawRightTriangle(xLocation + selectionDisplayWidth / 2, gp.ScreenHeight - 2 * infoHeight, infoHeight / 2, infoHeight / 2, true, g2);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 18F));
        g2.setColor(Color.WHITE);
        text = "P" + playerNumber;
        textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight();
        textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        g2.drawString(text, xLocation + (selectionDisplayWidth / 2 - textLength) / 2, gp.ScreenHeight - infoHeight - (textHeight - infoHeight) / 2);

        g2.setColor(skyBlue);
        g2.fillArc(xLocation + borderSize, yLocation + borderSize, radius - borderSize, radius - borderSize, 90, 90);
    }

    public void draw(Graphics2D g2) {
        g2.setFont(gp.ui.TimesNewRoman);
        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 60F));
        g2.setColor(Color.WHITE);
        startDelay++;
        text = Integer.toString(COUNTDOWN);
        textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight();
        textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
        g2.drawString(text, gp.ui.x - textLength / 2, gp.ui.y + textHeight / 2 - 13);
        if(startDelay >= 60) {
            COUNTDOWN--;
            startDelay = 0;
        }
        if(COUNTDOWN <= 0) {starting = false;}
    }
}