package model;

import java.util.ArrayList;
import java.util.List;

public class GameModel {
    private Paddle paddle;
    private Ball ball;
    private List<Brick> bricks;

    private int score;
    private int lives;
    private int highScore;
    private GameState currentState;
    private HighScoreStorage scoreStorage;

    private final double ballSpeed = 6.0;

    public GameModel(HighScoreStorage storage) {
        this.scoreStorage = storage;
        this.highScore = scoreStorage.loadHighScore();
        this.resetGame();
    }

    public void resetGame() {
        this.score = 0;
        this.lives = 3;
        this.currentState = GameState.READY;

        this.paddle = new Paddle();
        this.ball = new Ball();

        this.bricks = new ArrayList<>();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                double x = 39 + c * 91;
                double y = 60 + r * 31;
                bricks.add(new Brick(x, y));
            }
        }
    }

    public void update() {
        if (currentState == GameState.READY) {
            // ball stays on the paddle
            ball.setX(paddle.getX() + (paddle.getWidth() / 2));
            ball.setY(paddle.getY() - ball.getRadius());
            return;
        }

        if (currentState != GameState.RUNNING) return;

        ball.move();

        // collision with walls
        if (ball.getX() - ball.getRadius() <= 0 || ball.getX() + ball.getRadius() >= 800) {
            ball.reverseVX();
        }
        if (ball.getY() - ball.getRadius() <= 35) { // height is 35
            ball.reverseVY();
        }

        // If the ball falls down:
        if (ball.getY() - ball.getRadius() >= 600) {
            lives--;// one of the lives will be used
            if (lives <= 0) {
                currentState = GameState.GAME_OVER;// if there is no life left, game is over
            } else {
                currentState = GameState.READY;// if lives>0, we can keep on playing the game
            }
        }

        // collisions with the paddle

        // defining some variables just to make the code more readable
        double bLeft = ball.getX() - ball.getRadius();
        double bRight = ball.getX() + ball.getRadius();
        double bTop = ball.getY() - ball.getRadius();
        double bBottom = ball.getY() + ball.getRadius();

        // boundaries of the paddle
        double pLeft = paddle.getX();
        double pRight = paddle.getX() + paddle.getWidth();
        double pTop = paddle.getY();
        double pBottom = paddle.getY() + paddle.getHeight();
        // the condition to chack the collision:
        if (bBottom >= pTop && bTop <= pBottom && bRight >= pLeft && bLeft <= pRight) {

            // we can use the relation given in the pdf, in this way the further ball collides from the center of the paddle, the closer angle is to 60 degrees
            double paddleCenter = paddle.getX() + (paddle.getWidth() / 2);
            double offset = (ball.getX() - paddleCenter) / (paddle.getWidth() / 2);
            offset = Math.max(-1.0, Math.min(1.0, offset));

            double angle = offset * Math.toRadians(60); // the offset is between -1 and 1, so max angle is 60

            double speed = 6.0;
            double vx = speed * Math.sin(angle);
            double vy = -speed * Math.cos(angle);
            ball.setVelocity(vx, vy);

            // making sure the ball is on the paddle
            ball.setY(paddle.getY() - ball.getRadius());
        }

        // collision with bricks
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                if (ball.getX() + ball.getRadius() > brick.getX() &&
                        ball.getX() - ball.getRadius() < brick.getX() + brick.getWidth() &&
                        ball.getY() + ball.getRadius() > brick.getY() &&
                        ball.getY() - ball.getRadius() < brick.getY() + brick.getHeight()) {

                    brick.hit();
                    score += 100;
                    ball.reverseVY();
                    break; // in each frame, only collision with a single brick
                }
            }
        }

        // if we break all the 40 bricks, we can win
        boolean allDestroyed = true;
        for (Brick brick : bricks) {
            if (!brick.isDestroyed()) {
                allDestroyed = false;
                break;
            }
        }
        if (allDestroyed) {
            currentState = GameState.VICTORY;
        }
    }

    public void updateHighScore() {
        if (this.score > this.highScore) {
            this.highScore = this.score;
            this.scoreStorage.saveHighScore(this.highScore);
        }
    }

    // Getters
    public Paddle getPaddle() { return paddle; }
    public Ball getBall() { return ball; }
    public List<Brick> getBricks() { return bricks; }
    public int getScore() { return score; }
    public int getLives() { return lives; }
    public int getHighScore() { return highScore; }
    public GameState getState() { return currentState; }

    // Setters
    public void setState(GameState state) { this.currentState = state; }
}