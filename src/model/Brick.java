package model;

public class Brick {
    private double x;
    private double y;
    private final double width = 85;
    private final double height = 25;
    private boolean isDestroyed;

    public Brick(double x, double y) {
        this.x = x;
        this.y = y;
        this.isDestroyed = false;
    }

    public void hit() {
        this.isDestroyed = true;
    }

    public boolean isDestroyed() {
        return isDestroyed;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getWidth() { return width; }
    public double getHeight() { return height; }
}
