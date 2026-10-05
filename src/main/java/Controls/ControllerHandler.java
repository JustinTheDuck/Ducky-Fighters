package Controls;

import Main.GamePanel;
import Menu.CharacterSelection.CharacterSelection;
import com.studiohartman.jamepad.*;

public class ControllerHandler {

    GamePanel gp;
    KeyHandler keyH;

    ControllerManager controllers = new ControllerManager();
    ControllerIndex[] currController = new ControllerIndex[6];
    boolean controllerInitialized = false;

    boolean controllerPlayerFound = false;

    final int cursorSpeed = 5;

    public static boolean[] controllerNumber = new boolean[6];
    public static int[] playerNumber = new int[6];

    public int controllerX = 0;
    public int controllerY = 0;
    public int controllerX2 = 0, controllerY2 = 0;

    public ControllerHandler(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
    }

    public void update() {
        if (!controllerInitialized) {
            controllers.initSDLGamepad();
            controllerInitialized = true;
        }

        controllerPlayerFound = false;
        for (int i = 0; i < CharacterSelection.totalPlayerNumber; i++) {
            if (CharacterSelection.currentCharacterSelections[i].controllerPlayer) {
                controllerPlayerFound = true;
                currController[CharacterSelection.currentCharacterSelections[i].controllerPlayerNumber] = controllers.getControllerIndex(CharacterSelection.currentCharacterSelections[i].controllerPlayerNumber);
                playerNumber[CharacterSelection.currentCharacterSelections[i].controllerPlayerNumber] = i;
            }
        }

        controllers.update();
            for (ControllerIndex controllerIndex : currController) {
                if (controllerIndex != null) {
                    Controls controls = new Controls();
                    if (controllerIndex.isConnected()) {
                        try {
                            //Update Controller inputs
                            controls.upPressed = controllerIndex.isButtonPressed(ControllerButton.Y);
                            controls.attackPressed = controllerIndex.isButtonPressed(ControllerButton.B);
                            controls.basicPressed = controllerIndex.isButtonPressed(ControllerButton.A);
                            controls.ultimatePressed = controllerIndex.isButtonPressed(ControllerButton.X);
                            controls.leftPressed = controllerIndex.getAxisState(ControllerAxis.LEFTX) < -0.2;
                            controls.rightPressed = controllerIndex.getAxisState(ControllerAxis.LEFTX) > 0.2;
                            controls.scrollUp = controllerIndex.getAxisState(ControllerAxis.LEFTY) > 0.2;
                            controls.scrollDown = controllerIndex.getAxisState(ControllerAxis.LEFTY) < -0.2;
                            controls.downPressed = controls.scrollDown;
                            controls.dashPressed = controllerIndex.isButtonPressed(ControllerButton.RIGHTBUMPER);

                            var cs = CharacterSelection.currentCharacterSelections[playerNumber[controllerIndex.getIndex()]];
                            cs.clicked = false;
                            if (controls.basicPressed && cs.letGo) {
                                cs.clicked = true;
                                cs.letGo = false;
                            }
                            if (!controls.basicPressed) {
                                cs.letGo = true;
                            }
                            cs.backPressed = false;
                            if(controls.attackPressed && cs.backLetGo) {
                                cs.backPressed = true;
                                cs.backLetGo = false;
                            }
                            if(!controls.attackPressed) {
                                cs.backLetGo = true;
                            }
                            if (controls.scrollUp) {cs.y -= cursorSpeed;}
                            if (controls.scrollDown) {cs.y += cursorSpeed;}
                            if (controls.leftPressed) {cs.x -= cursorSpeed;}
                            if (controls.rightPressed) {cs.x += cursorSpeed;}
                            controls.y = Math.max(Math.min(gp.maxScreenRow * gp.TileSize, controllerY), 0);
                            controls.x = Math.max(Math.min(gp.maxScreenCol * gp.TileSize, controllerX), 0);
                        } catch (ControllerUnpluggedException ignored) {
                        }
                    }
                    //Java Conventions
                    if (controllerIndex.getIndex() == 0) {keyH.controllerOne = controls;}
                    if (controllerIndex.getIndex() == 1) {keyH.controllerTwo = controls;}
                    if (controllerIndex.getIndex() == 2) {keyH.controllerThree = controls;}
                    if (controllerIndex.getIndex() == 3) {keyH.controllerFour = controls;}
                    if (controllerIndex.getIndex() == 4) {keyH.controllerFive = controls;}
                    if (controllerIndex.getIndex() == 5) {keyH.controllerSix = controls;}
                }
            }
    }
}
