package org.example.towerLogic;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import org.example.enemyLogic.Enemy;
import org.example.enemyLogic.EnemyManager;

import java.util.ArrayList;
import java.util.List;

public class TowerRed extends Tower{

    public TowerRed(double x, double y, double width, double height, Group root, EnemyManager enemyManager, int gridSize) {
        super(x, y, width, height, root, enemyManager, gridSize);
    }
    @Override
    public void fireBullet(long now) {
        for (Enemy enemy : enemyManager.getEnemies()) {
            if (isInRange(enemy.getCenterX(), enemy.getCenterY())) {
                launchBullet(enemy);
                lastShotTime = now;
                return;
            }
        }
    }

    private void launchBullet(Enemy target) {
        double startX = centerX - BULLET_SIZE / 2.0;
        double startY = centerY - BULLET_SIZE / 2.0;
        double dx = target.getCenterX() - startX;
        double dy = target.getCenterY() - startY;
        double distance = Math.hypot(dx, dy);
        Bullet bullet = new Bullet(startX, startY, BULLET_SIZE, BULLET_SIZE,
                dx / distance * bulletSpeed, dy / distance * bulletSpeed);
        bullet.setFill(Color.ORANGE);
        root.getChildren().add(bullet);
        bullets.add(bullet);
    }

    @Override
    public void manageBullets() {
        List<Bullet> bulletsToRemove = new ArrayList<>();
        for (Bullet bullet : bullets) {
            updateBullet(bullet, bulletsToRemove);
        }
        bullets.removeAll(bulletsToRemove);
        root.getChildren().removeAll(bulletsToRemove);
    }

    private void updateBullet(Bullet bullet, List<Bullet> bulletsToRemove) {
        bullet.move();
        if (!isInRange(bullet.getX(), bullet.getY())) {
            bulletsToRemove.add(bullet);
            return;
        }
        checkCollisions(bullet, bulletsToRemove);
    }
}
