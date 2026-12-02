package view;

import acm.graphics.*;
import model.*;
import java.awt.Color;
import java.util.ArrayList;
import java.util.List;

public class BreakoutView {
    private GameModel model;
    private GCanvas canvas;

    // graphical objects of ACM
    private GRect paddleRect;
    private GOval ballOval;
    private List<GRect> brickRects;

    // writing words and sentences
    private GLabel scoreLabel;
    private GLabel livesLabel;
    private GLabel highScoreLabel;
    private GLabel messageLabel;

    public BreakoutView(GameModel model, GCanvas canvas) {
        this.model = model;
        this.canvas = canvas;
        initGraphics();
    }

    private void initGraphics() {
        // things written on the top of the canvas(score, high score and lives)
        scoreLabel = new GLabel("Score: 0", 20, 25);
        scoreLabel.setColor(Color.CYAN);
        canvas.add(scoreLabel);

        livesLabel = new GLabel("Lives: 3", 150, 25);
        livesLabel.setColor(Color.CYAN);
        canvas.add(livesLabel);

        highScoreLabel = new GLabel("High Score: " + model.getHighScore(), 280, 25);
        highScoreLabel.setColor(Color.CYAN);
        canvas.add(highScoreLabel);

        // making the paddle
        paddleRect = new GRect(model.getPaddle().getX(), model.getPaddle().getY(),
                model.getPaddle().getWidth(), model.getPaddle().getHeight());
        paddleRect.setFilled(true);
        paddleRect.setColor(Color.GREEN);
        canvas.add(paddleRect);

        // making the ball
        double d = model.getBall().getRadius() * 2;
        ballOval = new GOval(model.getBall().getX() - model.getBall().getRadius(),
                model.getBall().getY() - model.getBall().getRadius(), d, d);
        ballOval.setFilled(true);
        ballOval.setColor(Color.WHITE);
        canvas.add(ballOval);

        // bricks:
        brickRects = new ArrayList<>();
        for (Brick brick : model.getBricks()) {
            GRect rect = new GRect(brick.getX(), brick.getY(), brick.getWidth(), brick.getHeight());
            rect.setFilled(true);
            rect.setColor(Color.ORANGE);
            canvas.add(rect);
            brickRects.add(rect);
        }

        // massages
        messageLabel = new GLabel("", 300, 300);
        messageLabel.setColor(Color.WHITE);
        messageLabel.setFont("Arial-Bold-24");
        messageLabel.setVisible(false);
        canvas.add(messageLabel);
    }

    public void update() {
        // updating texts
        scoreLabel.setLabel("Score: " + model.getScore());
        livesLabel.setLabel("Lives: " + model.getLives());
        highScoreLabel.setLabel("High Score: " + model.getHighScore());

        // update position of the ball and paddle
        paddleRect.setLocation(model.getPaddle().getX(), model.getPaddle().getY());
        ballOval.setLocation(model.getBall().getX() - model.getBall().getRadius(),
                model.getBall().getY() - model.getBall().getRadius());

        // after collision with bricks, the bricks should be disappeared
        for (int i = 0; i < model.getBricks().size(); i++) {
            if (model.getBricks().get(i).isDestroyed()) {
                brickRects.get(i).setVisible(false);
            }
        }

        // base on the game state, different massages will be used:
        if (model.getState() == GameState.READY) {
            messageLabel.setLabel("Press SPACE to start");
            messageLabel.setLocation(280, 300);
            messageLabel.setVisible(true);
        } else if (model.getState() == GameState.PAUSED) {
            messageLabel.setLabel("PAUSED");
            messageLabel.setLocation(350, 300);
            messageLabel.setVisible(true);
        } else if (model.getState() == GameState.GAME_OVER) {
            messageLabel.setLabel("GAME OVER! Press R to restart");
            messageLabel.setLocation(220, 300);
            messageLabel.setVisible(true);
        } else if (model.getState() == GameState.VICTORY) {
            messageLabel.setLabel("VICTORY! Press R to restart");
            messageLabel.setLocation(240, 300);
            messageLabel.setVisible(true);
        } else {
            messageLabel.setVisible(false);
        }
    }
}
