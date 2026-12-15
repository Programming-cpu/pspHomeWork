package org.example.enemyLogic;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

public class Enemy extends Circle{
    private final int damage;
    private double health;
    private final double speed;
    private final double damageReduction = 1;

    private int position = 0;
    private boolean dead = false;

    public Enemy(double centerX, double centerY, double radius, Paint fill, int damage, double health, double speed) {
        super(centerX, centerY, radius, fill);
        this.damage = damage;
        this.health = health;
        this.speed = speed/10;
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
        health -= damage*damageReduction;
        if(health<=0) dead = true;
    }

}
