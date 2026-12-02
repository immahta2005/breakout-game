package model;

public class Ball {

    private double x;
    private double y;
    private double vx;
    private double vy;
    private final double radius = 8;

    public Ball() {
        this.x = 396;
        this.y = 529;
        this.vx = 0;
        this.vy = 0;
    }

    public void setVelocity(double vx, double vy) {
        this.vx = vx;
        this.vy = vy;
    }

    public void move() {
        x += vx;
        y += vy;
    }

    public void setX(double x) { this.x = x; }
    public void setY(double y) { this.y = y; }

    public void reverseVX() { vx = -vx; }
    public void reverseVY() { vy = -vy; }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getVx() { return vx; }
    public double getVy() { return vy; }
    public double getRadius() { return radius; }
}
