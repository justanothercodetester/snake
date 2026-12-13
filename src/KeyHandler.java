import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

public class KeyHandler implements KeyListener {
    GamePanel gp;

    public KeyHandler(GamePanel gp) {
        this.gp = gp;
    }

    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_UP && gp.velocityY != 1) {
            gp.velocityY = -1;
            gp.velocityX = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN && gp.velocityY != -1) {
            gp.velocityY = 1;
            gp.velocityX = 0;
        } else if (e.getKeyCode() == KeyEvent.VK_LEFT && gp.velocityX != 1) {
            gp.velocityY = 0;
            gp.velocityX = -1;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT && gp.velocityX != -1) {
            gp.velocityY = 0;
            gp.velocityX = 1;
        } else if (e.getKeyCode() == KeyEvent.VK_R) {
            gp.restart();
        } else if (e.getKeyCode() == KeyEvent.VK_ESCAPE) {
            System.exit(0);
        }
    }

    //Not Needed
    @Override
    public void keyReleased(KeyEvent e) {}

    //Not Needed
    @Override
    public void keyTyped(KeyEvent e) {}

}
