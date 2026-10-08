package Menu.CharacterSelection;

import Avatar.Avatar;
import Avatar.CharacterManager;
import Controls.ControllerHandler;
import Entities.EntityManager;
import Entities.Player.Player;
import Main.GamePanel;
import Main.MouseHandler;

import java.awt.*;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Objects;

import static Avatar.CharacterManager.getImage;
import static Avatar.CharacterManager.getPlayerImages;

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

    int[] returnHitbox = new int[4];

    final BufferedImage returnHover = getImage("menu/return/Return_ArrowHover");
    final BufferedImage returnNormal = getImage("menu/return/Return_Arrow");

    int[] startHitbox = new int[4];

    int characterWidth;

    final int offset = 20;

    final int characterRows = 2;
    final int characterColumns = 8;
    final int characterOffset = 5;
    final int boxWidth;

    Color c;
    final Color skyBlue = new Color(179, 229, 252);

    //Player Selection Display
    final int selectionDisplayYLocation;
    final int selectionDisplayHeight;
    final int selectionRadius = 50;
    final int selectionDisplayWidth = 120;
    final int infoHeight = 20;

    //Number of Players
    final int playerNumberEditorRadius = 30;
    final int playerNumberEditorHeight = 25;
    int[] addPlayerHitbox = new int[4];
    int[] subtractPlayerHitbox = new int[4];
    BufferedImage addPlayer, subtractPlayer;
    static BufferedImage addPlayer_on, addPlayer_off, subtractPlayer_on, subtractPlayer_off;

    public static final int minPlayers = 2;
    public static final int maxPlayers = 6;

    public static CurrentSelection[] currentCharacterSelections = new CurrentSelection[maxPlayers];

    final int borderSize = 2;

    final int imageWidth = selectionDisplayWidth - 2 * borderSize;

    final Color[] playerColors = {new Color(255, 20, 20), new Color(20, 20, 255), new Color(255, 255, 20), new Color(20, 255, 20), new Color(255, 20, 255), new Color(20, 255, 255)};

    BufferedImage player1Image, player2Image;

    int currentPlayerSelection = 1;
    int delay = 0;
    boolean player1Selected = false, player2Selected = false;
    int xLocation1 = 0, yLocation1 = 0, xLocation2 = -67, yLocation2 = 67;

    int startDelay;
    int COUNTDOWN;
    public boolean starting = false;

    final BufferedImage controller = getImage("menu/controls/Controller");
    final BufferedImage keyboard = getImage("menu/controls/Keyboard");

    final BufferedImage playerOneCursor = getImage("menu/cursor/player_1_cursor");
    final BufferedImage playerTwoCursor = getImage("menu/cursor/player_2_cursor");

    final int cursorSize = 50;

    public CharacterSelection(GamePanel gp) {
        this.gp = gp;
        characterWidth = (gp.ScreenWidth - triangleWidth) / 2 - 3 * offset;
        selectionDisplayYLocation = 5 * gp.ui.y / 4;
        selectionDisplayHeight = gp.ScreenHeight - selectionDisplayYLocation  - 2 * offset - selectionRadius / 2;
        boxWidth = (gp.ScreenWidth - 2 * offset) / characterColumns - characterOffset;
        CharacterManager.init();
        addPlayer_off = getImage("menu/playerControl/Character_Selection_plus_off");
        addPlayer_on = getImage("menu/playerControl/Character_Selection_plus_on");
        subtractPlayer_off = getImage("menu/playerControl/Character_Selection_minus_off");
        subtractPlayer_on = getImage("menu/playerControl/Character_Selection_minus_on");
        for(int i = 0; i < currentCharacterSelections.length; i++) {
            currentCharacterSelections[i] = new CurrentSelection();
            currentCharacterSelections[i].playerNumber = i + 1;
        }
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
        if(gp.mouseH.x > returnHitbox[0] && gp.mouseH.x < returnHitbox[1] && gp.mouseH.y > returnHitbox[2] && gp.mouseH.y < returnHitbox[3]) {
            if(MouseHandler.clicked) {
                if(currentPlayerSelection > 0 && currentCharacterSelections[0].selected) {
                    for (int i = totalPlayerNumber - 1; i >= 0; i--) {
                        if (!currentCharacterSelections[i].controllerPlayer && currentCharacterSelections[i].selected) {
                            currentPlayerSelection = i;
                            currentCharacterSelections[i].selected = false;
                            currentCharacterSelections[i].characterImage = null;
                            break;
                        }
                    }
                    currentPlayerSelection = Math.max(currentPlayerSelection, 1);
                } else {gp.title.currentMenuState = gp.title.titleState; currentPlayerSelection = 1;}
                MouseHandler.clicked();
            }
            g2.drawImage(returnHover, 0, 0, gp.TileSize, gp.TileSize, null);
        } else {
            g2.drawImage(returnNormal, 0, 0, gp.TileSize, gp.TileSize, null);
        }

        g2.setColor(skyBlue);
        g2.fillRect(0, 5 * gp.ui.y / 4, gp.ScreenWidth, gp.ScreenHeight);

        g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 20F));
        int height = boxWidth / 2;
        delay++;
        for (int a = 0; a < characterRows; a++) {
            for (int b = 0; b < characterColumns; b++) {
                int index = a * characterColumns + b;
                c = new Color(179, 229, 252);
                g2.setColor(c);
                g2.fillRect(offset + (boxWidth + characterOffset) * b, gp.TileSize + offset + (boxWidth + characterOffset) * a, boxWidth, 2 * height);
                g2.setColor(Color.BLACK);
                if(CharacterManager.characters.size() > index) {
                    text = CharacterManager.characters.get(index).name;
                } else {
                    text = "No longer Andy's fault";
                }
                c = new Color(36, 52, 71);
                g2.setColor(c);
                textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight() + 6;
                g2.fillRect(offset + (boxWidth + characterOffset) * b, gp.TileSize + offset + boxWidth - textHeight + (boxWidth + characterOffset) * a, boxWidth, textHeight);
                g2.setColor(Color.WHITE);
                g2.drawString(text, offset + (boxWidth + characterOffset) * b + 5, gp.TileSize + offset + boxWidth + (boxWidth + characterOffset) * a - 7);
                if(CharacterManager.characters.size() > index) {
                    g2.drawImage(CharacterManager.characters.get(index).characterSelection, offset + (boxWidth + characterOffset) * b, gp.TileSize + offset + boxWidth - height - textHeight + (boxWidth + characterOffset) * a, boxWidth, height, null);
                }
                int[] hitbox = new int[4];
                hitbox[0] = (int) ((offset + (boxWidth + characterOffset) * b) * gp.ui.widthFactor);
                hitbox[1] = (int) (hitbox[0] + boxWidth * gp.ui.widthFactor);
                hitbox[2] = (int) ((gp.TileSize + offset + (boxWidth + characterOffset) * a) * gp.ui.heightFactor);
                hitbox[3] = (int) (hitbox[2] + 2 * height * gp.ui.heightFactor);
                if(gp.mouseH.x > hitbox[0] && gp.mouseH.x < hitbox[1] && gp.mouseH.y > hitbox[2] && gp.mouseH.y < hitbox[3] && MouseHandler.clicked) {
                    MouseHandler.clicked();
                    if(CharacterManager.characters.size() > index) {
                        pickedCharacter(index, currentPlayerSelection);
                        incrementPlayerSelection();
                    }
                }

                for(var cs : currentCharacterSelections) {
                    if(cs.controllerPlayer && !cs.selected) {
                        if(cs.x > hitbox[0] && cs.x < hitbox[1] && cs.y > hitbox[2] && cs.y < hitbox[3] && cs.clicked) {
                            cs.clicked = false;
                            pickedCharacter(index, cs.playerNumber);
                        }
                    }
                    if(cs.backPressed) {
                        cs.backPressed = false;
                        if(cs.selected) {
                            cs.characterImage = null;
                            cs.selected = false;
                        } else {gp.title.currentMenuState = gp.title.characterState;}
                    }
                }
            }

            int readyPlayers = 0;
            for(int i = 0; i < totalPlayerNumber; i++) {
                if(currentCharacterSelections[i].selected) {
                    readyPlayers++;
                }
            }
            if(readyPlayers == totalPlayerNumber) {drawStartButton(g2);}
        }

        int startXLocation = (gp.ScreenWidth - offset * (totalPlayerNumber - 1) - selectionDisplayWidth * totalPlayerNumber) / 2;
        for(int playerNumber = 1; playerNumber <= totalPlayerNumber; playerNumber++) {
            drawSelectionDisplay(startXLocation + (offset + selectionDisplayWidth) * (playerNumber - 1), selectionDisplayYLocation + offset, playerNumber, g2);
        }
        drawPlayerNumberEditor(gp.ScreenWidth - playerNumberEditorRadius, selectionDisplayYLocation + playerNumberEditorHeight + playerNumberEditorRadius / 2, g2);

        drawCursors(g2);
    }

    public void pickedCharacter(int index, int playerNumber) {
        if(playerNumber >= 1) {
            currentCharacterSelections[playerNumber - 1].characterImage = CharacterManager.characters.get(index).characterSelection;
            currentCharacterSelections[playerNumber - 1].selectedAvatar = CharacterManager.characters.get(index).name;
            currentCharacterSelections[playerNumber - 1].selected = true;
        }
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

    private void startGame() {
        //Deciding which player should have which controller/keyboard
        int keyboardPriority = 1;
        for(CurrentSelection cs : currentCharacterSelections) {
            if(!cs.controllerPlayer){
                cs.keyboardPlayerNumber = keyboardPriority;
                keyboardPriority++;
            }
        }
        for(int i = 0; i < totalPlayerNumber; i++) {
            EntityManager.Entities.add(new Player(gp, gp.keyH, Objects.requireNonNull(CharacterManager.getCharacter(currentCharacterSelections[i].selectedAvatar, gp)), i + 1, 200, 100));
        }
        gp.gameState = gp.playState;
        starting = true;
        COUNTDOWN = 3;
        for(int i = 0; i < selectedAvatars.size(); i++) {
            EntityManager.Entities.add(new Player(gp, gp.keyH, selectedAvatars.get(i), i + 1, 100 + 100 * i, 150));
        }
    }

    private void drawStartButton(Graphics2D g2) {
            g2.setFont(gp.ui.TimesNewRoman);
            g2.setFont(g2.getFont().deriveFont(Font.PLAIN, 60F));
            text = "R e a d y  to  F i g h t !";
            textHeight = (int) g2.getFontMetrics().getStringBounds(text, g2).getHeight();
            textLength = (int) g2.getFontMetrics().getStringBounds(text, g2).getWidth();
            GradientPaint gradient = new GradientPaint(0, gp.ui.y - (float) textHeight / 2 - borderSize, Color.WHITE, 0, gp.ui.y - (float) textHeight / 2 + borderSize, Color.GRAY);
            g2.setPaint(gradient);
            g2.fillRect(0, gp.ui.y - textHeight / 2 - borderSize, gp.ScreenWidth, textHeight + 3 * borderSize);
            gradient = new GradientPaint(0, 0, Color.RED, gp.ScreenWidth, 0 , Color.YELLOW);
            g2.setPaint(gradient);
            g2.fillRect(0, gp.ui.y - textHeight / 2, gp.ScreenWidth, textHeight + borderSize);
            g2.setColor(Color.BLACK);
            g2.fillRect(gp.ui.x - textLength / 2 - borderSize, gp.ui.y - textHeight / 2 - 3 * borderSize / 4, textLength + 2 * borderSize, textHeight);
            startHitbox[0] = (int) ((gp.ui.x - (double) textLength / 2 - borderSize) * gp.ui.widthFactor);
            startHitbox[1] = (int) (startHitbox[0] + (textLength + borderSize * 2) * gp.ui.widthFactor);
            startHitbox[2] = (int) ((gp.ui.y - (double) textHeight / 2 - (double) (3 * borderSize) / 4) * gp.ui.heightFactor);
            startHitbox[3] = (int) (startHitbox[2] + textHeight * gp.ui.heightFactor);
            gradient = new GradientPaint(gp.ui.x - (float) textLength / 2, gp.ui.y + (float) textHeight / 2 - 5, new Color(255, 85, 7), gp.ui.x + (float) textLength / 2, gp.ui.y + (float) textHeight / 2 - 5, new Color(254, 254, 77));
            g2.setPaint(gradient);
            g2.drawString(text, gp.ui.x - textLength / 2, gp.ui.y + textHeight / 2 - 13 - 3 * borderSize / 4);
            if(gp.mouseH.x > startHitbox[0] && gp.mouseH.x < startHitbox[1] && gp.mouseH.y > startHitbox[2] && gp.mouseH.y < startHitbox[3] && MouseHandler.clicked) {
                MouseHandler.clicked();
                startGame();
            }
            for(var cs : currentCharacterSelections) {
                if(cs.controllerPlayer) {
                    if(cs.x > startHitbox[0] && cs.x < startHitbox[1] && cs.y > startHitbox[2] && cs.y < startHitbox[3] && cs.clicked) {
                        cs.clicked = false;
                        startGame();
                    }
                }
            }
    }

    private void drawPlayerNumberEditor(int xLocation, int yLocation, Graphics2D g2) {
        g2.setColor(Color.black);
        g2.fillArc(xLocation, yLocation, playerNumberEditorRadius, playerNumberEditorRadius, 90, 90);
        g2.fillRect(xLocation + playerNumberEditorRadius / 2, yLocation, playerNumberEditorRadius / 2, borderSize);
        g2.fillRect(xLocation, yLocation + playerNumberEditorRadius / 2, borderSize, playerNumberEditorHeight * 2);
        g2.fillArc(xLocation, yLocation + playerNumberEditorHeight * 2, playerNumberEditorRadius, playerNumberEditorRadius, 180, 90);
        g2.fillRect(xLocation, yLocation + playerNumberEditorRadius / 2 + playerNumberEditorHeight - borderSize / 2, playerNumberEditorRadius, borderSize);
        g2.fillRect(xLocation + playerNumberEditorRadius / 2, yLocation + playerNumberEditorHeight * 2 + playerNumberEditorRadius, playerNumberEditorRadius / 2, borderSize);

        g2.setColor(skyBlue);
        g2.fillArc(xLocation + borderSize, yLocation + borderSize, playerNumberEditorRadius - borderSize, playerNumberEditorRadius - borderSize, 90, 90);
        g2.fillArc(xLocation + borderSize, yLocation + playerNumberEditorHeight * 2, playerNumberEditorRadius - borderSize, playerNumberEditorRadius - borderSize, 180, 90);

        if(totalPlayerNumber == maxPlayers) {addPlayer = addPlayer_off;}
        else {addPlayer = addPlayer_on;}
        if(totalPlayerNumber == minPlayers) {subtractPlayer = subtractPlayer_off;}
        else {subtractPlayer = subtractPlayer_on;}

        g2.drawImage(subtractPlayer, xLocation, yLocation + playerNumberEditorRadius / 2 + playerNumberEditorHeight - borderSize / 2 + (borderSize + playerNumberEditorHeight - playerNumberEditorRadius / 2) / 2, playerNumberEditorRadius, playerNumberEditorRadius, null);
        subtractPlayerHitbox[0] = (int) (xLocation * gp.ui.widthFactor);
        subtractPlayerHitbox[1] = (int) ((subtractPlayerHitbox[0] / gp.ui.widthFactor + playerNumberEditorRadius) * gp.ui.widthFactor);
        subtractPlayerHitbox[2] = (int) ((yLocation + (double) playerNumberEditorRadius / 2 + playerNumberEditorHeight - (double) borderSize / 2 + (double) (borderSize + playerNumberEditorHeight - playerNumberEditorRadius / 2) / 2) * gp.ui.heightFactor);
        subtractPlayerHitbox[3] = (int) ((subtractPlayerHitbox[2] / gp.ui.heightFactor + playerNumberEditorRadius) * gp.ui.heightFactor);
        if(subtractPlayer == subtractPlayer_on && gp.mouseH.x > subtractPlayerHitbox[0] && gp.mouseH.x < subtractPlayerHitbox[1] && gp.mouseH.y > subtractPlayerHitbox[2] && gp.mouseH.y < subtractPlayerHitbox[3] && MouseHandler.clicked) {
            totalPlayerNumber--;
            currentCharacterSelections[totalPlayerNumber].selectedAvatar = null;
            currentCharacterSelections[totalPlayerNumber].controllerPlayerNumber = 0;
            currentCharacterSelections[totalPlayerNumber].controllerPlayer = false;
            currentCharacterSelections[totalPlayerNumber].selected = false;
            currentCharacterSelections[totalPlayerNumber].characterImage = null;
            currentPlayerSelection = Math.min(currentPlayerSelection, totalPlayerNumber + 1);
            MouseHandler.clicked();
        }

        g2.drawImage(addPlayer, xLocation, yLocation + (borderSize + playerNumberEditorHeight - playerNumberEditorRadius / 2) / 2, playerNumberEditorRadius, playerNumberEditorRadius, null);
        addPlayerHitbox[0] = (int) (xLocation * gp.ui.widthFactor);
        addPlayerHitbox[1] = (int) ((addPlayerHitbox[0] / gp.ui.widthFactor + playerNumberEditorRadius) * gp.ui.widthFactor);
        addPlayerHitbox[2] = (int) ((yLocation + (double) (borderSize + playerNumberEditorHeight - playerNumberEditorRadius / 2) / 2) * gp.ui.heightFactor);
        addPlayerHitbox[3] = (int) ((addPlayerHitbox[2] / gp.ui.heightFactor + playerNumberEditorRadius) * gp.ui.heightFactor);
        if(addPlayer == addPlayer_on && gp.mouseH.x > addPlayerHitbox[0] && gp.mouseH.x < addPlayerHitbox[1] && gp.mouseH.y > addPlayerHitbox[2] && gp.mouseH.y < addPlayerHitbox[3] && MouseHandler.clicked) {MouseHandler.clicked(); totalPlayerNumber++;}
    }

    private void drawSelectionDisplay(int xLocation, int yLocation, int playerNumber, Graphics2D g2) {
        g2.setColor(Color.BLACK);
        g2.fillArc(xLocation, yLocation, selectionRadius, selectionRadius, 90, 90);
        g2.fillRect(xLocation, yLocation + selectionRadius / 2, borderSize, selectionDisplayHeight);
        g2.fillRect(xLocation + selectionRadius / 2, yLocation, selectionDisplayWidth - selectionRadius / 2, borderSize);
        g2.fillRect(xLocation + selectionDisplayWidth, yLocation, borderSize, selectionDisplayHeight + selectionRadius);

        g2.setColor(skyBlue);
        g2.fillArc(xLocation + borderSize, yLocation + borderSize, selectionRadius - borderSize, selectionRadius - borderSize, 90, 90);

        g2.drawImage(currentCharacterSelections[playerNumber - 1].characterImage, xLocation + borderSize,gp.ScreenHeight - infoHeight - imageWidth / 2, imageWidth, imageWidth / 2, null);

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

        BufferedImage image;
        if(currentCharacterSelections[playerNumber - 1].controllerPlayer) {image = controller;}
        else {image = keyboard;}
        g2.drawImage(image, xLocation + selectionDisplayWidth - infoHeight, gp.ScreenHeight - infoHeight, infoHeight, infoHeight, null);

        int[] hitbox = new int[4];
        hitbox[0] = (int) ((xLocation + selectionDisplayWidth - infoHeight) * gp.ui.widthFactor);
        hitbox[1] = (int) ((hitbox[0] / gp.ui.widthFactor + infoHeight) * gp.ui.widthFactor);
        hitbox[2] = (int) ((gp.ScreenHeight - infoHeight) * gp.ui.heightFactor);
        hitbox[3] = (int) ((hitbox[2] / gp.ui.heightFactor + infoHeight) * gp.ui.heightFactor);

        if(gp.mouseH.x > hitbox[0] && gp.mouseH.x < hitbox[1] && gp.mouseH.y > hitbox[2] && gp.mouseH.y < hitbox[3] && MouseHandler.clicked) {
            MouseHandler.clicked();
            currentCharacterSelections[playerNumber - 1].controllerPlayer = !currentCharacterSelections[playerNumber - 1].controllerPlayer;
            if(currentCharacterSelections[playerNumber - 1].controllerPlayer) {
                //Whether controller is already assigned to a player
                for(int i = 0; i < ControllerHandler.controllerNumber.length; i++) {
                    if(!ControllerHandler.controllerNumber[i]) {ControllerHandler.controllerNumber[i] = true; currentCharacterSelections[playerNumber - 1].controllerPlayerNumber = i; break;}
                }
            } else {
                ControllerHandler.controllerNumber[currentCharacterSelections[playerNumber - 1].controllerPlayerNumber] = false;
            }
        }
    }

    public void drawCursors(Graphics2D g2) {
        for(var cs : currentCharacterSelections) {
            if(cs.controllerPlayer) {
                BufferedImage image = null;
                if(cs.playerNumber == 1) {
                    image = playerOneCursor;
                } else if (cs.playerNumber == 2) {
                    image = playerTwoCursor;
                }
                g2.drawImage(image, cs.x, cs.y, cursorSize, cursorSize, null);
            }
        }
    }

    private void incrementPlayerSelection() {
        currentPlayerSelection++;
        for(;currentPlayerSelection < maxPlayers; currentPlayerSelection++) {
            if(!currentCharacterSelections[currentPlayerSelection - 1].controllerPlayer && !currentCharacterSelections[currentPlayerSelection - 1].selected) {break;}
        }
        currentPlayerSelection = Math.min(currentPlayerSelection, totalPlayerNumber + 1);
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