package Main;

import com.studiohartman.jamepad.*;

public class ControllerHandler {

    GamePanel gp;
    KeyHandler keyH;

    ControllerManager controllers = new ControllerManager();
    ControllerIndex currController;
    ControllerIndex currController2;
    boolean controllerInitialized = false;

    final int cursorSpeed = 5;

    public int controllerX = 0;
    public int controllerY = 0;
    public int controllerX2 = 0, controllerY2 = 0;

    public ControllerHandler(GamePanel gp, KeyHandler keyH) {
        this.gp = gp;
        this.keyH = keyH;
    }

    public void update() {
        if(!controllerInitialized) {controllers.initSDLGamepad(); controllerInitialized = true;}
        currController = controllers.getControllerIndex(0);
        currController2 = controllers.getControllerIndex(1);
        controllers.update();

        keyH.controllerOneConnected = currController.isConnected();
        keyH.controllerTwoConnected = currController2.isConnected();
        if(currController.isConnected()) {
            try {
                keyH.upPressed = currController.isButtonPressed(ControllerButton.Y);
                keyH.spclPressed = currController.isButtonPressed(ControllerButton.B);
                keyH.basicPressed = currController.isButtonPressed(ControllerButton.A);
                keyH.ultimatePressed = currController.isButtonPressed(ControllerButton.X);
                keyH.leftPressed = currController.getAxisState(ControllerAxis.LEFTX) < -0.2;
                keyH.rightPressed = currController.getAxisState(ControllerAxis.LEFTX) > 0.2;
                keyH.scrollUp = currController.getAxisState(ControllerAxis.LEFTY) > 0.2;
                keyH.scrollDown = currController.getAxisState(ControllerAxis.LEFTY) < -0.2;
                if(keyH.scrollUp) {controllerY-= cursorSpeed;}
                if(keyH.scrollDown) {controllerY+= cursorSpeed;}
                if(keyH.leftPressed) {controllerX-= cursorSpeed;}
                if(keyH.rightPressed) {controllerX+= cursorSpeed;}
                controllerY = Math.max(Math.min(gp.maxScreenRow * gp.TileSize, controllerY), 0);
                controllerX = Math.max(Math.min(gp.maxScreenCol * gp.TileSize, controllerX), 0);
            } catch (ControllerUnpluggedException ignored) {}
        }
        if(currController2.isConnected()) {
            try {
                keyH.upPressed2 = currController2.isButtonPressed(ControllerButton.Y);
                keyH.spclPressed2 = currController2.isButtonPressed(ControllerButton.B);
                keyH.basicPressed2 = currController2.isButtonPressed(ControllerButton.A);
                keyH.ultimatePressed2 = currController2.isButtonPressed(ControllerButton.X);
                keyH.leftPressed2 = currController2.getAxisState(ControllerAxis.LEFTX) < -0.2;
                keyH.rightPressed2 = currController2.getAxisState(ControllerAxis.LEFTX) > 0.2;
                keyH.scrollUp2 = currController2.getAxisState(ControllerAxis.LEFTY) > 0.2;
                keyH.scrollDown2 = currController2.getAxisState(ControllerAxis.LEFTY) < -0.2;
                if(keyH.scrollUp2) {controllerY2-= cursorSpeed;}
                if(keyH.scrollDown2) {controllerY2+= cursorSpeed;}
                if(keyH.leftPressed2) {controllerX2-= cursorSpeed;}
                if(keyH.rightPressed2) {controllerX2+= cursorSpeed;}
                controllerY2 = Math.max(Math.min(gp.maxScreenRow * gp.TileSize, controllerY2), 0);
                controllerX2 = Math.max(Math.min(gp.maxScreenCol * gp.TileSize, controllerX2), 0);
            } catch (ControllerUnpluggedException ignored) {}
        }
    }
}
