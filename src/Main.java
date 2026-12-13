import javax.swing.*;

public class Main {
    public static final int boardWidth = 600;
    public static final int boardHeight = boardWidth;

    public static void main(String[] args) {
        JFrame frame = new JFrame("Snake");
        frame.setVisible(true);
        frame.setSize(boardWidth, boardHeight);
        frame.setLocationRelativeTo(null);
        frame.setResizable(false);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        GamePanel gp = new GamePanel(boardWidth, boardHeight);
        frame.add(gp);
        frame.pack();
        gp.requestFocusInWindow();
        gp.startGameLoop();
    }
}