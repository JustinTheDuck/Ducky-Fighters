package Main;

import Entities.Entity;
import Entities.Player.Player;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    public boolean ultimatePressed, ultimatePressed2;
    public boolean upPressed;
    public boolean leftPressed;
    public boolean rightPressed;
    public boolean upPressed2;
    public boolean leftPressed2;
    public boolean rightPressed2;
    public boolean scrollUp, scrollDown;
    public boolean scrollUp2, scrollDown2;
    public boolean spclPressed, spclPressed2, basicPressed, basicPressed2;
    public boolean gameClosePressed;
    public boolean confirm;

    public boolean controllerOneConnected;
    public boolean controllerTwoConnected;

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
        if(!controllerOneConnected) {
            if (code == KeyEvent.VK_W) {upPressed = true;}
            if (code == KeyEvent.VK_A) {leftPressed = true;}
            if (code == KeyEvent.VK_S) {ultimatePressed = true;}
            if (code == KeyEvent.VK_D) {rightPressed = true;}
            if (code == KeyEvent.VK_E) {basicPressed = true;}
            if (code == KeyEvent.VK_Q) {spclPressed = true;}
        }
        if(!controllerTwoConnected) {
            if (code == KeyEvent.VK_UP) {upPressed2 = true;}
            if (code == KeyEvent.VK_LEFT) {leftPressed2 = true;}
            if (code == KeyEvent.VK_DOWN) {ultimatePressed2 = true;}
            if (code == KeyEvent.VK_RIGHT) {rightPressed2 = true;}
            if (code == KeyEvent.VK_N) {spclPressed2 = true;}
            if (code == KeyEvent.VK_M) {basicPressed2 = true;}
        }
        if (code == KeyEvent.VK_ESCAPE) {
            if(gp.gameState == gp.playState) {gp.gameState = gp.pauseState; gp.ui.currentPauseState = gp.ui.baseState;}
            else if(gp.gameState == gp.pauseState && gp.ui.currentPauseState == gp.ui.baseState) {gp.gameState = gp.playState;}
//            else if(gp.gameState == gp.pauseState && gp.ui.currentPauseState == gp.ui.controlState) {gp.ui.currentPauseState = gp.ui.baseState;}
            else if(gp.gameState == gp.pauseState && gp.ui.currentPauseState == gp.ui.settingsState) {gp.ui.currentPauseState = gp.ui.baseState;}
            else if(gp.gameState == gp.lossState) {
                gp.gameState = gp.titleState;
                gp.projectiles.reset();
                gp.matchTimer.reset();
                gp.title.characterSelection.reset();
            }
        }
        if(code == KeyEvent.VK_ENTER) {confirm = true;}

    }

    @Override
    public void keyReleased(KeyEvent e) {
        int code = e.getKeyCode();
        if (!controllerOneConnected) {
            if (code == KeyEvent.VK_W) {upPressed = false;}
            if (code == KeyEvent.VK_A) {leftPressed = false;}
            if (code == KeyEvent.VK_S) {ultimatePressed = false;}
            if (code == KeyEvent.VK_D) {rightPressed = false;}
            if (code == KeyEvent.VK_Q) {spclPressed = false;}
            if (code == KeyEvent.VK_E) {basicPressed = false;}
        }
        if(!controllerTwoConnected) {
            if (code == KeyEvent.VK_UP) {upPressed2 = false;}
            if (code == KeyEvent.VK_LEFT) {leftPressed2 = false;}
            if (code == KeyEvent.VK_DOWN) {ultimatePressed2 = false;}
            if (code == KeyEvent.VK_RIGHT) {rightPressed2 = false;}
            if (code == KeyEvent.VK_N) {spclPressed2 = false;}
            if (code == KeyEvent.VK_M) {basicPressed2 = false;}
            if (code == KeyEvent.VK_ESCAPE) {gameClosePressed = false;}
            if (code == KeyEvent.VK_ENTER) {confirm = false;}
        }
    }

    public void updateKeys(Player player) {
        if(player.playerNumber == 1) {
            player.basicPressed = basicPressed;
            player.upPressed = upPressed;
            player.specialPressed = spclPressed;
            player.leftPressed = leftPressed;
            player.rightPressed = rightPressed;
            player.ultimatePressed = ultimatePressed;
        } else if (player.playerNumber == 2) {
            player.basicPressed = basicPressed2;
            player.upPressed = upPressed2;
            player.specialPressed = spclPressed2;
            player.leftPressed = leftPressed2;
            player.rightPressed = rightPressed2;
            player.ultimatePressed = ultimatePressed2;
        }
    }
}
