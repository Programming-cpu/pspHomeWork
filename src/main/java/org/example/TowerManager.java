package org.example;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;

import java.util.ArrayList;
import java.util.List;

public class TowerManager {

    private Group root;
    private List<Tower> towers =  new ArrayList<>();
    private int gridSize;
    private Arena arena;
    private int[][] pathTiles;
    private String hoverTower=null;
    private Rectangle hoverRect;
    private Player player;
    private EnemyManager enemyManager;

    public TowerManager(Group root, int[][] pathTiles, int  gridSize, Arena arena, Player player, EnemyManager enemyManager) {
        this.root = root;
        this.pathTiles = pathTiles;
        this.gridSize = gridSize;
        this.arena = arena;
        this.player = player;
        this.enemyManager=enemyManager;
    }

    public Rectangle getHoverRect() {
        return hoverRect;
    }

    public String getHoverTower() {
        return hoverTower;
    }

    public void getTower(String type){
        double[] mouseXY = arena.mouseCoordinatesForHover();
        hoverTower = type;
        hoverRect = new Rectangle(mouseXY[0]-0.5*gridSize, mouseXY[1]-0.5*gridSize, gridSize, gridSize);
        hoverRect.setFill(Color.valueOf(type));
        hoverRect.setOpacity(0.5);
        hoverRect.setOnMouseClicked(e -> createTower(type));
        root.getChildren().add(hoverRect);
    }

    private void createTower(String type){
        double[] mouseXY = arena.mouseCoordinatesForTower();
        if (mouseXY!=null) {
            if(!player.buyTower(5)){
                return;
            }
            switch (type) {
                case "RED":
                    TowerRed newTower = new TowerRed( mouseXY[0], mouseXY[1], 0.9*gridSize, 0.9*gridSize, root, enemyManager, gridSize);
                    newTower.setFill(Color.RED);
                    towers.add(newTower);
                    root.getChildren().add(newTower);
                    break;
                case "GREEN":
                    break;
            }
        }
        else {
            hoverTower = null;
            root.getChildren().remove(hoverRect);
            hoverRect = null;
        }
    }
    public void clearTowers(){
        root.getChildren().removeAll(towers);
    }
    public void manageTowers(){
        for (Tower tower : towers) {
            tower.manageTower();
        }
    }
}
