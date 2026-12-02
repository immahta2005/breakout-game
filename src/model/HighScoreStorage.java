package model;

public interface HighScoreStorage {
    int loadHighScore();
    void saveHighScore(int score);
}
