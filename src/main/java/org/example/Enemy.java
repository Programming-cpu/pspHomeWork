package org.example;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

public class Enemy extends Circle {
    private int damage;
    private double health;
    private double speed;
    private int[][] path;
    private int gridSize;
    private double cellProgress=0;
    private int position = 0;
    private boolean dead = false;

    public Enemy(double centerX, double centerY, double radius, Paint fill, int damage, double health, double speed,  int[][] path,  int gridSize) {
        super(centerX, centerY, radius, fill);
        this.damage = damage;
        this.health = health;
        this.speed = speed/10;
        this.path=path;
        this.gridSize = gridSize;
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
