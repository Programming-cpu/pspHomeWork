package org.example.enemyLogic;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

public class Enemy extends Circle{
    private final int damage;
    private double health;
    private final double speed;
    private int position = 0;
    private boolean dead = false;

    public Enemy(double centerX, double centerY, double radius, Paint fill, int damage, double health, double speed) {
        super(centerX, centerY, radius, fill);
        this.damage = damage;
        this.health = health;
        this.speed = speed/10;
    }

    public void stepTowards(double targetX, double targetY) {
        double dx = targetX - getCenterX();
        double dy = targetY - getCenterY();
        double distance = Math.hypot(dx, dy);
        if (distance < speed) {
            move();
            return;
        }
        setCenterX(getCenterX() + dx / distance * speed);
        setCenterY(getCenterY() + dy / distance * speed);
    }

    public int getDamage() {
        return damage;
    }

    public double getSpeed() {
        return speed;
    }

    public int getPosition() {
        return position;
    }

    public void move() {
        position++;
    }

    public boolean isDead() {
        return dead;
    }

    public void takeDamage(int damage) {
        health -= damage;
        if(health<=0) dead = true;
    }

}
