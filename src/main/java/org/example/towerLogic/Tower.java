package org.example.towerLogic;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.example.enemyLogic.Enemy;
import org.example.enemyLogic.EnemyManager;

import java.util.ArrayList;
import java.util.List;

public abstract class Tower extends Rectangle {
    public static final int BULLET_SIZE = 10;

    protected long lastShotTime=0;
    protected int damage = 15;
    protected int gridSize;
    protected double range = 2;
    protected double fireRate = 1.5;
    protected Group root;
    protected List<Bullet> bullets=new ArrayList<Bullet>();
    protected EnemyManager enemyManager;
    protected double bulletSpeed=10;
    protected int bulletSize=10;

    protected double centerX;
    protected double centerY;
    public Tower(double x, double y, double width, double height, Group root, EnemyManager enemyManager, int gridSize) {
        super(x, y, width, height);
        this.root = root;
        this.enemyManager=enemyManager;
        this.gridSize = gridSize;
        this.centerX = x+width/2;
        this.centerY = y+height/2;
        setFill(Color.RED);
    }
    public void shoot() {
        long now = System.nanoTime();
        if (now - lastShotTime >= 1_000_000_000 / fireRate) {
            fireBullet(now);
        }
    }

    protected abstract void fireBullet(long now);

    protected void manageBullets() {}

    protected void checkCollisions(Bullet bullet, List<Bullet> bulletsToRemove) {
        for (Enemy e: enemyManager.getEnemies()){
            if (bullet.getBoundsInParent().intersects(e.getBoundsInParent())){
                e.takeDamage(damage);
                bulletsToRemove.add(bullet);
                break;
            }
        }
    }

    protected double distanceTo(double x, double y) {
        return Math.hypot(x - centerX, y - centerY);
    }

    protected boolean isInRange(double x, double y) {
        return distanceTo(x, y) <= range * gridSize;
    }


    protected void manageTower(){
        shoot();
        manageBullets();
    }

    public List<Bullet> getBullets() {
        return bullets;
    }

}
