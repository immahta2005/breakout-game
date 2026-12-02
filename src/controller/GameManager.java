package controller;

import acm.program.GraphicsProgram;
import model.*;
import view.BreakoutView;
import java.awt.event.KeyEvent;

public class GameManager extends GraphicsProgram {
    private GameModel model;
    private BreakoutView view;

    private boolean leftPressed = false;
    private boolean rightPressed = false;

    /**
     * This method runs automatically once when the program starts.
     * It initializes the MVC components.
     */
    @Override
    public void init() {
        // Initialize the model and the score storage
        HighScoreStorage storage = new InMemoryScoreStorage();
        model = new GameModel(storage);

        // Initialize the view, passing the canvas from ACM
        view = new BreakoutView(model, getGCanvas());

        // Enable keyboard listening
        addKeyListeners();
    }

    /**
     * This method contains the main game loop.
     * It runs continuously as long as the program is active.
     */
    @Override
    public void run() {
        // The game loop runs while the window is open
        while (this.isStarted()) {
            // Handle paddle movement if the game is active
            if (model.getState() == GameState.READY || model.getState() == GameState.RUNNING) {
                if (leftPressed) model.getPaddle().moveLeft();
                if (rightPressed) model.getPaddle().moveRight();
            }

            // Update game logic (physics and collisions)
            if (model.getState() == GameState.RUNNING || model.getState() == GameState.READY) {
                model.update();
            }

            // Save high score if the game is over or won
            if (model.getState() == GameState.GAME_OVER || model.getState() == GameState.VICTORY) {
                model.updateHighScore();
            }

            // Update the graphical view to match the new state
            view.update();

            // Pause to maintain roughly 60 frames per second (60 Hz)
            pause(1000.0 / 60);
        }
    }

    /**
     * Handles key press events.
     */
    @Override
    public void keyPressed(KeyEvent e) {
        int key = e.getKeyCode();

        // move paddle left or right
        if (key == KeyEvent.VK_LEFT) leftPressed = true;
        if (key == KeyEvent.VK_RIGHT) rightPressed = true;

        //serve the ball with space
        if (key == KeyEvent.VK_SPACE && model.getState() == GameState.READY) {
            model.setState(GameState.RUNNING);
            model.getBall().setVelocity(4, -6); // Initial ball velocity
        }

        // Pause or Resume the game with P
        if (key == KeyEvent.VK_P) {
            if (model.getState() == GameState.RUNNING) {
                model.setState(GameState.PAUSED);
            } else if (model.getState() == GameState.PAUSED) {
                model.setState(GameState.RUNNING);
            }
        }

        // Reset the game with R
        if (key == KeyEvent.VK_R) {
            model.resetGame();
        }
    }

    /**
     * Handles key release events to stop paddle movement.
     */
    @Override
    public void keyReleased(KeyEvent e) {
        int key = e.getKeyCode();
        if (key == KeyEvent.VK_LEFT) leftPressed = false;
        if (key == KeyEvent.VK_RIGHT) rightPressed = false;
    }
}