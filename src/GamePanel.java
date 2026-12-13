import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;
import java.util.Random;

public class GamePanel extends JPanel implements Runnable {

    private class Tile {
        int x;
        int y;

        Tile(int x, int y) {
            this.x = x;
            this.y = y;
        }
    }

    int boardWidth;
    int boardHeight;
    int tileSize = 25;

    //Snake
    Tile snakeHead;
    ArrayList<Tile> snakeBody;

    //Food
    Tile food;
    Random rand;

    //game logic
    KeyHandler keyH;
    Thread gameThread;
    volatile boolean running = false;
    double moveInterval = 0.1; // seconds per move;
    public int velocityX;
    public int velocityY;
    public boolean gameOver = false;

    public GamePanel(int boardWidth, int boardHeight) {
        this.boardWidth = boardWidth;
        this.boardHeight = boardHeight;
        setPreferredSize(new Dimension(this.boardWidth, this.boardHeight));
        setBackground(Color.BLACK);

        snakeHead = new Tile(5, 5);

        food = new Tile(8, 12);
        rand = new Random();

        velocityX = 0;
        velocityY = 0;

        setFocusable(true);
        keyH = new KeyHandler(this);
        addKeyListener(keyH);

        snakeBody = new ArrayList<>();
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        draw(g);
    }

    public void draw(Graphics g) {
        //Grid lines were only used in the development process and has been removed from the game. It can be toggled by uncommenting the following code
//        for (int i = 0; i < boardWidth / tileSize; i++) {
//            g.drawLine(i * tileSize, 0, i * tileSize, boardHeight);
//            g.drawLine(0, i * tileSize, boardWidth, i * tileSize);
//        }

        //Food
        g.setColor(Color.red);
        g.fillRect(food.x * tileSize, food.y * tileSize, tileSize, tileSize);

        //Snake head
        g.setColor(Color.green);
        g.fillRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize);
        g.fill3DRect(snakeHead.x * tileSize, snakeHead.y * tileSize, tileSize, tileSize, true);

        //Snake body
        for (Tile snakePart : snakeBody) {
            g.fillRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize);
            g.fill3DRect(snakePart.x * tileSize, snakePart.y * tileSize, tileSize, tileSize, true);
        }

        //Score display and game over text with score
        g.setFont(new Font("Arial", Font.BOLD, 16));
        if (gameOver) {
            g.setColor(Color.red);
            g.drawString("Game Over: " + snakeBody.size(), tileSize-16, tileSize);
            g.drawString("Press 'r' to try again or 'esc' to quit", tileSize-16, tileSize + 20);
        } else {
            g.drawString("Score: " + snakeBody.size(), tileSize-16, tileSize);
        }
    }

    public void startGameLoop() {
        running = true;
        gameThread = new Thread(this);
        gameThread.start();
    }

    public void restart() {
        snakeHead = new Tile(5, 5);

        food = new Tile(8, 12);
        rand = new Random();

        velocityX = 0;
        velocityY = 0;

        snakeBody = new ArrayList<>();
        gameOver = false;
        if (!running) {
            startGameLoop();
        }
    }

    public void placeFood() {
        food.x = rand.nextInt(boardWidth/tileSize);
        food.y = rand.nextInt(boardHeight/tileSize);
    }

    public boolean collision(Tile tile1, Tile tile2) {
        return tile1.x == tile2.x && tile1.y == tile2.y;
    }

    public void move() {
        //Eat food
        if (collision(snakeHead, food)) {
            snakeBody.add(new Tile(food.x, food.y));
            placeFood();
        }

        //Snake Body
        for (int i = snakeBody.size() - 1; i >= 0; i--) {
            Tile snakePart = snakeBody.get(i);
            if (i == 0) {
                snakePart.x = snakeHead.x;
                snakePart.y = snakeHead.y;
            } else {
                Tile prevSnakePart = snakeBody.get(i-1);
                snakePart.x = prevSnakePart.x;
                snakePart.y = prevSnakePart.y;
            }
        }

        //Movement for snake head
        snakeHead.x += velocityX;
        snakeHead.y += velocityY;

        //Game over conditions
        for (Tile snakePart : snakeBody)
            if (collision(snakeHead, snakePart))
                gameOver = true;

        if (snakeHead.x * tileSize < 0 || snakeHead.x * tileSize > boardWidth
        || snakeHead.y * tileSize < 0 || snakeHead.y * tileSize > boardHeight)
            gameOver = true;
    }


    /*
    * Notes for the delta game loop:
    * The delta loop works by telling the system "if 0.05 seconds have passed, take half a step.
    * If 0.1 seconds have passed, take a step" (The game updates every 0.1 seconds by the way). The accumulator carries this
    * system. It works like a piggy bank. Every time the method loops, it adds the amount of nanoseconds that have passed to
    * a "piggy bank". Once 0.1 seconds are saved up, it moves 1 step.
    * */
    @Override
    public void run() {
        long last = System.nanoTime();
        double accumulator = 0;

        while (running) {
            long now = System.nanoTime();
            double dt = (now - last) / 1_000_000_000.0;
            last = now;

            accumulator += dt;

            while (accumulator >= moveInterval) { // enough time has passed, so move one tile
                move();
                accumulator -= moveInterval;
            }

            repaint();
            if (gameOver) {
                running = false;
                System.out.println("Game loop terminated.\n*---------------------------GAME OVER---------------------------*");
            }

            try {
                Thread.sleep(2); // small sleep so the CPU isn't maxed out
            } catch (InterruptedException e) {
                running = false;
            }
        }
    }
}
