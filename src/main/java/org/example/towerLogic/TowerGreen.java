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
        for(Enemy e: enemyManager.getEnemies()){
            double dx = e.getCenterX() - centerX;
            double dy = e.getCenterY() - centerY;
            double dist = Math.sqrt(dx*dx + dy*dy);
            if(dist <= range*gridSize){
                if(!aoeAnimating){
                    playAoeWave(towerRange, range * gridSize);
                    lastShotTime = now;
                }
                e.takeDamage(damage);
            }
        }
    }

    private void playAoeWave(Circle circle, double maxRadius) {
        circle.setRadius(0);
        circle.setOpacity(1.0);
        Timeline tl = new Timeline(
                new KeyFrame(Duration.ZERO,
                        new KeyValue(circle.radiusProperty(), 0),
                        new KeyValue(circle.opacityProperty(), 1)
                ),
                new KeyFrame(Duration.seconds(0.5),
                        new KeyValue(circle.radiusProperty(), maxRadius),
                        new KeyValue(circle.opacityProperty(), 0)
                )
        );
        tl.setOnFinished(e -> {
            aoeAnimating = false;
        });
        tl.setCycleCount(1);
        tl.play();
    }

}
