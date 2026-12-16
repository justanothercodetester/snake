import javax.swing.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    GamePanel gp;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if ((e.getKeyCode() == KeyEvent.VK_UP || e.getKeyCode() == KeyEvent.VK_W) && gp.velocityY != 1) {
            gp.velocityY = -1;
            gp.velocityX = 0;
        } else if ((e.getKeyCode() == KeyEvent.VK_DOWN || e.getKeyCode() == KeyEvent.VK_S) && gp.velocityY != -1) {
            gp.velocityY = 1;
            gp.velocityX = 0;
        } else if ((e.getKeyCode() == KeyEvent.VK_LEFT || e.getKeyCode() == KeyEvent.VK_A) && gp.velocityX != 1) {
            gp.velocityY = 0;
            gp.velocityX = -1;
        } else if ((e.getKeyCode() == KeyEvent.VK_RIGHT || e.getKeyCode() == KeyEvent.VK_D) && gp.velocityX != -1) {
            gp.velocityY = 0;
            gp.velocityX = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_R) {
            gp.restart();
        } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE && !gp.gamePaused) {
            if (!gp.gameOver) {
                gp.gamePaused = true;
                gp.running = false;
                gp.repaint();
            }
        } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE && gp.gamePaused) {
            gp.gamePaused = false;
            gp.startGameLoop();
        } else if (e.getKeyCode() == KeyEvent.VK_Q) {
            gp.running = false;
            if (JOptionPane.showConfirmDialog(gp, "Are you sure you wish to exit this program", "Confirm exit", JOptionPane.YES_NO_OPTION) == 0){
                System.exit(0);
            } else {
                if (!gp.gamePaused) {
                    gp.startGameLoop();
                }
            }
        }
    }

    //Not Needed
    @Override
    public void keyReleased(KeyEvent e) {}

    //Not Needed
    @Override
    public void keyTyped(KeyEvent e) {}

}
