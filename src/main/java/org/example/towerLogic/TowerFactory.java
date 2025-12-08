package org.example.towerLogic;

import javafx.scene.Group;
import org.example.enemyLogic.EnemyManager;

public class TowerFactory {
    public Tower createTower(TowerType type, double[] mouseXY, int gridSize, Group root, EnemyManager enemyManager) {

        switch (type) {
            case RED:
                return new TowerRed(mouseXY[0], mouseXY[1], 0.9*gridSize, 0.9*gridSize, root, enemyManager, gridSize);
            case GREEN:
                return new TowerGreen(mouseXY[0], mouseXY[1], 0.9*gridSize, 0.9*gridSize, root, enemyManager, gridSize);
            default:
                throw new IllegalArgumentException("Unknown tower type: " + type);
        }
    }
}
