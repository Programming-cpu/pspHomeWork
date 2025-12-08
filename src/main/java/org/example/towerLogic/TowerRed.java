package org.example.towerLogic;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import org.example.Bullet;
import org.example.Enemy;
import org.example.EnemyManager;

import java.util.ArrayList;
import java.util.List;

public class TowerRed extends Tower{

    public TowerRed(double x, double y, double width, double height, Group root, EnemyManager enemyManager, int gridSize) {
        super(x, y, width, height, root, enemyManager, gridSize);
    }
    @Override
    public void fireBullet(long now) {
        for(Enemy e: enemyManager.getEnemies()){
            double bulletX = centerX - (double) bulletSize /2;
            double bulletY = centerY - (double) bulletSize /2;
            double dx = e.getCenterX() - bulletX;
            double dy = e.getCenterY() - bulletY;
            double dist = Math.sqrt(dx*dx + dy*dy);
            if(dist <= range*gridSize){
                dx = dx / dist * bulletSpeed;
                dy = dy / dist * bulletSpeed;
                Bullet bullet = new Bullet(bulletX, bulletY, BULLET_SIZE, BULLET_SIZE, dx, dy);
                bullet.setFill(Color.ORANGE);
                root.getChildren().add(bullet);
                bullets.add(bullet);
                lastShotTime = now;
                break;
            }
        }
    }
    @Override
    public void manageBullets() {
        if (bullets.isEmpty()) return;
        List<Bullet> bulletsToRemove=new ArrayList<>();
        for (Bullet bullet : bullets) {
            bullet.move();
            double dist = getDistance(bullet);
            if (dist > range*gridSize) {
                bulletsToRemove.add(bullet);
                continue;
            }
            checkCollisions(bullet, bulletsToRemove);
        }
        bullets.removeAll(bulletsToRemove);
        root.getChildren().removeAll(bulletsToRemove);
    }
}
