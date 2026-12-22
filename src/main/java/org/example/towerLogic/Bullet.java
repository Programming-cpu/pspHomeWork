package org.example.towerLogic;

import javafx.scene.shape.Rectangle;

public class Bullet extends Rectangle {
    private final double dx;
    private final double dy;

    public Bullet(double x, double y, double width, double height, double dx, double dy) {
        super(x, y, width, height);
        this.dx = dx;
        this.dy = dy;
    }

    public void move() {
        setX(getX() + dx);
        setY(getY() + dy);
    }
}
