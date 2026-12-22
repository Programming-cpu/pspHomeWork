package org.example.towerLogic;

import javafx.scene.Group;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import org.example.Arena;
import org.example.enemyLogic.EnemyManager;
import org.example.Player;

import java.util.ArrayList;
import java.util.List;

public class TowerManager {

    public static final int DEFAULT_TOWER_COST=5;
    private final Group root;
    private final List<Tower> towers =  new ArrayList<>();
    private final int gridSize;
    private final Arena arena;
    private TowerType hoverTower=null;
    private Rectangle hoverRect;
    private final Player player;
    private final EnemyManager enemyManager;
    private final TowerFactory towerFactory = new TowerFactory();

    public TowerManager(Group root, int  gridSize, Arena arena, Player player, EnemyManager enemyManager) {
        this.root = root;
        this.gridSize = gridSize;
        this.arena = arena;
        this.player = player;
        this.enemyManager=enemyManager;
    }

    public Rectangle getHoverRect() {
        return hoverRect;
    }

    public TowerType getHoverTower() {
        return hoverTower;
    }

    public void getTower(TowerType type){
        double[] mouseXY = arena.mouseCoordinatesForHover();
        hoverTower = type;
        hoverRect = new Rectangle(mouseXY[0]-0.5*gridSize, mouseXY[1]-0.5*gridSize, gridSize, gridSize);
        hoverRect.setFill(Color.valueOf(String.valueOf(type)));
        hoverRect.setOpacity(0.5);
        hoverRect.setOnMouseClicked(e -> createTower(type));
        root.getChildren().add(hoverRect);
    }

    private void createTower(TowerType type){
        double[] mouseXY = arena.mouseCoordinatesForTower();
        if (mouseXY.length > 0) {
            if(!player.buyTower(DEFAULT_TOWER_COST)){
                return;
            }
            Tower newTower = towerFactory.createTower(type, mouseXY, gridSize, root, enemyManager);
            towers.add(newTower);
            root.getChildren().add(newTower);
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
        if(hoverTower!=null){
            Rectangle hover = hoverRect;
            hover.setX(arena.getMouseX()-0.5*gridSize);
            hover.setY(arena.getMouseY()-0.5*gridSize);
        }
        for (Tower tower : towers) {
            tower.manageTower();
        }
    }

}
