package org.example.towerLogic;

import javafx.animation.KeyFrame;
import javafx.animation.KeyValue;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.util.Duration;
import org.example.enemyLogic.Enemy;
import org.example.enemyLogic.EnemyManager;

public class TowerGreen extends Tower {
    private Circle towerRange = null;
    boolean aoeAnimating = false;

    public TowerGreen(double x, double y, double width, double height, Group root, EnemyManager enemyManager, int gridSize) {
        super(x, y, width, height, root, enemyManager, gridSize);
        this.fireRate = 1;
        this.damage = 9;
        this.range = 1.5;
        setFill(Color.GREEN);
        this.towerRange = new Circle(centerX, centerY, 0, new Color(1,0,0,1));
        root.getChildren().add(towerRange);
    }

    @Override
    protected void fireBullet(long now) {
        boolean hit = false;
        for (Enemy enemy : enemyManager.getEnemies()) {
            if (isInRange(enemy.getCenterX(), enemy.getCenterY())) {
                enemy.takeDamage(damage);
                hit = true;
            }
        }
        if (hit) {
            startAoeWave();
            lastShotTime = now;
        }
    }

    private void startAoeWave() {
        Timeline wave = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(towerRange.radiusProperty(), 0),
                        new KeyValue(towerRange.opacityProperty(), 1)),
                new KeyFrame(Duration.seconds(0.5),
                        new KeyValue(towerRange.radiusProperty(), range * gridSize),
                        new KeyValue(towerRange.opacityProperty(), 0)));
        wave.play();
    }

}
