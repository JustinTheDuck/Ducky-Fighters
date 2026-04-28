package Main;

import com.studiohartman.jamepad.*;

public class ControllerHandler {

    GamePanel gp;
    KeyHandler keyH;

    ControllerManager controllers = new ControllerManager();
    ControllerIndex currController;
    boolean controllerInitialized = false;

    public ControllerHandler(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
    }

    public void update() {
        if(!controllerInitialized) {controllers.initSDLGamepad(); controllerInitialized = true;}
        currController = controllers.getControllerIndex(0);
        controllers.update();

        keyH.controllerOneConnected = currController.isConnected();
        if(currController.isConnected()) {
            try {
                keyH.upPressed = currController.isButtonPressed(ControllerButton.Y);
                keyH.spclPressed = currController.isButtonPressed(ControllerButton.B);
                keyH.basicPressed = currController.isButtonPressed(ControllerButton.A);
                keyH.leftPressed = currController.getAxisState(ControllerAxis.LEFTX) < -0.2;
                keyH.rightPressed = currController.getAxisState(ControllerAxis.LEFTX) > 0.2;
            } catch (ControllerUnpluggedException ignored) {}
        }
    }
}
