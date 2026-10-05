package Controls;

import Entities.Player.Player;
import Main.GamePanel;
import Menu.CharacterSelection.CharacterSelection;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    Controls keyboardPlayerOne = new Controls();
    Controls keyboardPlayerTwo = new Controls();
    Controls controllerOne = new Controls();
    Controls controllerTwo = new Controls();
    Controls controllerThree = new Controls();
    Controls controllerFour = new Controls();
    Controls controllerFive = new Controls();
    Controls controllerSix = new Controls();

    GamePanel gp;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyTyped(KeyEvent e) {
    }

    @Override
    public void keyPressed(KeyEvent e) {
        int code = e.getKeyCode();
        //WASDEQ
        if (code == KeyEvent.VK_W) {keyboardPlayerOne.upPressed = true;}
        if (code == KeyEvent.VK_A) {keyboardPlayerOne.leftPressed = true;}
        if (code == KeyEvent.VK_R) {keyboardPlayerOne.ultimatePressed = true;}
        if (code == KeyEvent.VK_S) {keyboardPlayerOne.downPressed = true;}
        if (code == KeyEvent.VK_D) {keyboardPlayerOne.rightPressed = true;}
        if (code == KeyEvent.VK_E) {keyboardPlayerOne.basicPressed = true;}
        if (code == KeyEvent.VK_Q) {keyboardPlayerOne.attackPressed = true;}
         
        if (code == KeyEvent.VK_UP) {keyboardPlayerTwo.upPressed = true;}
        if (code == KeyEvent.VK_LEFT) {keyboardPlayerTwo.leftPressed = true;}
        if (code == KeyEvent.VK_B) {keyboardPlayerTwo.ultimatePressed = true;}
        if (code == KeyEvent.VK_DOWN) {keyboardPlayerTwo.downPressed = true;}
        if (code == KeyEvent.VK_RIGHT) {keyboardPlayerTwo.rightPressed = true;}
        if (code == KeyEvent.VK_N) {keyboardPlayerTwo.attackPressed = true;}
        if (code == KeyEvent.VK_M) {keyboardPlayerTwo.basicPressed = true;}
    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        
        if (code == KeyEvent.VK_W) {keyboardPlayerOne.upPressed = false;}
        if (code == KeyEvent.VK_A) {keyboardPlayerOne.leftPressed = false;}
        if (code == KeyEvent.VK_R) {keyboardPlayerOne.ultimatePressed = false;}
        if (code == KeyEvent.VK_S) {keyboardPlayerOne.downPressed = true;}
        if (code == KeyEvent.VK_D) {keyboardPlayerOne.rightPressed = false;}
        if (code == KeyEvent.VK_Q) {keyboardPlayerOne.attackPressed = false;}
        if (code == KeyEvent.VK_E) {keyboardPlayerOne.basicPressed = false;}
        
        if (code == KeyEvent.VK_UP) {keyboardPlayerTwo.upPressed = false;}
        if (code == KeyEvent.VK_LEFT) {keyboardPlayerTwo.leftPressed = false;}
        if (code == KeyEvent.VK_DOWN) {keyboardPlayerTwo.downPressed = true;}
        if (code == KeyEvent.VK_B) {keyboardPlayerTwo.ultimatePressed = false;}
        if (code == KeyEvent.VK_RIGHT) {keyboardPlayerTwo.rightPressed = false;}
        if (code == KeyEvent.VK_N) {keyboardPlayerTwo.attackPressed = false;}
        if (code == KeyEvent.VK_M) {keyboardPlayerTwo.basicPressed = false;}
    }

    public void updateKeys(Player player) {
        Controls controls = new Controls();
        int keyboardPriorityNumber = CharacterSelection.currentCharacterSelections[player.playerNumber - 1].keyboardPlayerNumber;
        if(keyboardPriorityNumber == 1) {controls = keyboardPlayerOne;}
        else if (keyboardPriorityNumber == 2) {controls = keyboardPlayerTwo;}

        if(keyboardPriorityNumber == 1 || keyboardPriorityNumber == 2) {
            controls.dashPressed = false;
            if(player.rightLetGo && controls.rightPressed) {player.directionCounterRight++; player.rightLetGo = false;}
            if(!controls.rightPressed) {player.rightLetGo = true;}

            if(player.leftLetGo && controls.leftPressed) {player.directionCounterLeft++; player.leftLetGo = false;}
            if(!controls.leftPressed) {player.leftLetGo = true;}

            if(player.directionCounterLeft >= 1 || player.directionCounterRight >= 1) {player.expirationCounter++;}
            if(player.expirationCounter > 20) {player.directionCounterRight = 0; player.directionCounterLeft = 0; player.expirationCounter = 0;}

            if(player.directionCounterRight > 1 || player.directionCounterLeft > 1) {controls.dashPressed = true; controls.leftPressed = false; controls.rightPressed = false; player.directionCounterRight = 0; player.directionCounterLeft = 0; player.expirationCounter = 0;}
        }

        var cs = CharacterSelection.currentCharacterSelections[player.playerNumber - 1];
        if(cs.controllerPlayer) {
            if(cs.controllerPlayerNumber == 0) {controls = controllerOne;}
            else if (cs.controllerPlayerNumber == 1) {controls = controllerTwo;}
            else if (cs.controllerPlayerNumber == 2) {controls = controllerThree;}
            else if (cs.controllerPlayerNumber == 3) {controls = controllerFour;}
            else if (cs.controllerPlayerNumber == 4) {controls = controllerFive;}
            else if (cs.controllerPlayerNumber == 5) {controls = controllerSix;}
        }

        assert controls != null;
        player.dashPressed = controls.dashPressed;
        player.upPressed = controls.upPressed;
        player.leftPressed = controls.leftPressed;
        player.rightPressed = controls.rightPressed;
        player.downPressed = controls.downPressed;
        player.basicPressed = controls.basicPressed;
        player.ultimatePressed = controls.ultimatePressed;
        if(controls.attackPressed) {
            if(player.leftPressed || player.rightPressed) {player.attackTwoPressed = true;}
            else if (player.downPressed) {player.attackThreePressed = true;}
            else {player.attackOnePressed = true;}
        } else {player.attackOnePressed = false; player.attackTwoPressed = false; player.attackThreePressed = false;}
    }
}
