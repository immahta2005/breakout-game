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

        //generating the bricks(40 bricks in 5 rows and 8 columns)
        this.bricks = new ArrayList<>();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 8; c++) {
                double x = 39 + c * 91;
                double y = 60 + r * 31;
                bricks.add(new Brick(x, y));
            }
        }
    }

    //will be used in controller(not completed yet)
    public void update() {
        if (currentState == GameState.RUNNING) {
            ball.move();
        } else if (currentState == GameState.READY) {
            ball.setVelocity(0, 0);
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
    public void addScore(int points) { this.score += points; }
    public void loseLife() { this.lives--; }
}
