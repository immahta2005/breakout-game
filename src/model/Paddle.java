package model;

public class Paddle {
    private double x;
    private double y;
    private final double width = 100;
    private final double height = 15;
    private final double speed = 8;

    public Paddle() {
        this.x = 350;
        this.y = 545;
    }

    public void moveLeft() {
        if (x - speed >= 0) x -= speed;
    }

    public void moveRight() {
        if (x + width + speed <= 800) x += speed;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}
