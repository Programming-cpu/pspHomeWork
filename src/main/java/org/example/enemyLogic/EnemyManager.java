package org.example.enemyLogic;

import javafx.animation.KeyFrame;
import javafx.animation.PauseTransition;
import javafx.animation.Timeline;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.util.Duration;
import org.example.Player;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class EnemyManager {
    public static final int WAVE_DELAY = 5;
    public static final int TOTAL_WAVES = 10;
    private final List<Enemy> enemies = new ArrayList<>();
    private final int[] start;
    private final int[][] pathTiles;
    private final int gridSize;
    private final Group root;
    private final Player player;
    private boolean wavesComplete = false;
    private final Random r = new Random();

    public EnemyManager(int[] start, int[][] pathTiles, int gridSize, Group root,  Player player) {
        this.start = start;
        this.pathTiles = pathTiles;
        this.gridSize = gridSize;
        this.root = root;
        this.player = player;
    }

    public boolean isWavesComplete() {
        return wavesComplete;
    }

    public List<Enemy> getEnemies() {
        return enemies;
    }

    public void moveEnemies() {
        List<Enemy> toRemove = new ArrayList<>();
        for (Enemy e: enemies) {
            double targetX=pathTiles[e.getPosition()][0]+0.5*gridSize;
            double targetY=pathTiles[e.getPosition()][1]+0.5*gridSize;

            double dx = targetX - e.getCenterX();
            double dy = targetY - e.getCenterY();
            double distance = Math.sqrt(dx*dx + dy*dy);

            if (distance < e.getSpeed()) {
                e.move();
                if (e.getPosition() > pathTiles.length - 1) {
                    toRemove.add(e);
                    player.takeDamage(e.getDamage());
                }
            }
            else if(e.isDead()){
                toRemove.add(e);
                player.addResources();
            }
            else {
                e.setCenterX(e.getCenterX() + dx / distance * e.getSpeed());
                e.setCenterY(e.getCenterY() + dy / distance * e.getSpeed());
            }
        }
        enemies.removeAll(toRemove);
        root.getChildren().removeAll(toRemove);
    }

    public void spawnEnemy(int waveId){
        int speed = 5 + (r.nextInt() * 11);
        Enemy enemy = new Enemy((start[0]+2.5)*gridSize, (start[1]+2.5)*gridSize, 45/(0.5*speed), Color.RED, (int)Math.sqrt(2.0*waveId), 10*Math.sqrt(2.0*waveId)/(0.05*speed), speed);
        enemies.add(enemy);
        root.getChildren().add(enemy);
    }

    public void spawnWave(int enemyCount, int startEnemyCount, int waveId) {
        Timeline wave = new Timeline();

        for (int i = 0; i < enemyCount; i++) {
            wave.getKeyFrames().add(new KeyFrame(
                    Duration.seconds(i),
                    e -> spawnEnemy(waveId)
            ));
        }

        wave.setOnFinished(e -> {
            if(waveId <=TOTAL_WAVES) {
                PauseTransition nextWaveDelay = new PauseTransition(Duration.seconds(WAVE_DELAY));
                nextWaveDelay.setOnFinished(ev -> spawnWave((startEnemyCount + waveId / 4), startEnemyCount, waveId + 1));
                nextWaveDelay.play();
            }
            else {
                wavesComplete = true;
            }
        });

        wave.play();
    }

}
