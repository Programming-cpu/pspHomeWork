package org.example;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.paint.Paint;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class TowerRed extends Tower {

    private long lastShotTime=0;
    private int damage;
    private int gridSize;
    private int range;
    private double fireRate;
    private Group root;
    private List<Bullet> bullets=new ArrayList<Bullet>();
    private EnemyManager enemyManager;
    private double bulletSpeed=10;
    private int bulletSize=10;
    public TowerRed(double x, double y, double width, double height, Group root, EnemyManager enemyManager, int gridSize) {
        super(x, y, width, height);
        this.damage = 20;
        this.range = 2;
        this.fireRate = 1;
        this.root = root;
        this.enemyManager=enemyManager;
        this.gridSize = gridSize;
    }

    public void shoot() {
        long now = System.nanoTime();
        if (now - lastShotTime >= 1_000_000_000 / fireRate) {

            for(Enemy e: enemyManager.getEnemies()){
                double centerX = getX()+ (double) gridSize /2 - (double) bulletSize /2;
                double centerY = getY()+ (double) gridSize /2 - (double) bulletSize /2;
                double dx = e.getCenterX() - centerX;
                double dy = e.getCenterY() - centerY;
                double dist = Math.sqrt(dx*dx + dy*dy);
                if(dist <= range*gridSize){
                    dx = dx / dist * bulletSpeed;
                    dy = dy / dist * bulletSpeed;
                    Bullet bullet = new Bullet(centerX, centerY, 10, 10, dx, dy);
                    bullet.setFill(Color.ORANGE);
                    root.getChildren().add(bullet);
                    bullets.add(bullet);
                    lastShotTime = now;
                    break;
                }
            }

        }
    }
    public void manageBullets() {
        if (bullets.isEmpty()) return;
        List<Bullet> bulletsToRemove=new ArrayList<>();
        for (Bullet bullet : bullets) {
            bullet.move();
            double centerX = getX()+ (double) gridSize /2 - (double) bulletSize /2;
            double centerY = getY()+ (double) gridSize /2 - (double) bulletSize /2;
            double dx = bullet.getX() - centerX;
            double dy = bullet.getY() - centerY;
            double dist = Math.sqrt(dx*dx + dy*dy);
            if (dist > range*gridSize) {
                bulletsToRemove.add(bullet);
                continue;
            }
            for (Enemy e: enemyManager.getEnemies()){
                if (bullet.getBoundsInParent().intersects(e.getBoundsInParent())){
                    e.takeDamage(damage);
                    bulletsToRemove.add(bullet);
                    break;
                }
            }
        }
        bullets.removeAll(bulletsToRemove);
        root.getChildren().removeAll(bulletsToRemove);
    }

    @Override
    public void manageTower(){
        shoot();
        manageBullets();
    }
}
