package org.example;

import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;

import java.io.IOException;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;


public class Arena {
    private final Window window;
    private int gridSize;
    private int[] start;
    private String path;
    private int[][] pathTiles;
    private ArrayList<int[]> towerTiles = new ArrayList<>();
    private final Group root;
    private final Player player;
    private TowerManager towerManager;
    private EnemyManager enemyManager;
    private double mouseX, mouseY;

    public Arena(Window window, int gridSize, Group root, Player player) throws IOException {
        List<String> arena = Utils.readArena("/arena1.txt");
        this.window = window;
        this.gridSize = gridSize;
        this.root = root;
        this.player = player;
        String[] parts = arena.getFirst().split(" ");
        this.start = new int[]{
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        };
        this.path = arena.getLast();
        this.pathTiles = new int[this.path.length()+1][2];
        int x = (start[0]+2)*gridSize;
        int y = (start[1]+2)*gridSize;
        this.pathTiles[0][0] = x;
        this.pathTiles[0][1] = y;
        for(int i=1; i<this.path.length()+1; i++){
            switch (this.path.charAt(i-1)){
                case 'l':
                    x-=gridSize;
                    break;
                case 'r':
                    x+=gridSize;
                    break;
                case 'u':
                    y-=gridSize;
                    break;
                case 'd':
                    y+=gridSize;
                    break;
            }
            this.pathTiles[i][0] = x;
            this.pathTiles[i][1] = y;
        }
    }
    public void drawArena(){
        window.drawGrid();
        window.drawTiles(pathTiles);
    }

    public void manageMouse(MouseEvent e){
        mouseX = e.getX();
        mouseY = e.getY();
    }
    public void manageTowers(){
        if(towerManager.getHoverTower()!=null){
            Rectangle hover = towerManager.getHoverRect();
            hover.setX(mouseX-0.5*gridSize);
            hover.setY(mouseY-0.5*gridSize);
        }
        towerManager.manageTowers();
    }

    public double[] mouseCoordinatesForTower(){
        if (mouseX > gridSize*3 && mouseX < 25*gridSize &&  mouseY > gridSize*3 && mouseY < gridSize*13) {
            for (int[] kords : pathTiles) {
                if (mouseX > kords[0] && mouseX < kords[0]+gridSize && mouseY > kords[1] && mouseY < kords[1]+gridSize) {
                    return null;
                }
            }
            for (int[] kords : towerTiles) {
                if (mouseX > kords[0] && mouseX < kords[0]+gridSize && mouseY > kords[1] && mouseY < kords[1]+gridSize) {
                    return null;
                }
            }
            int x = (int)mouseX/gridSize;
            int y = (int)mouseY/gridSize;
            towerTiles.add(new int[]{x*gridSize,y*gridSize});
            return new double[]{(x+0.05)*gridSize, (y+0.05)*gridSize};
        }
        return null;
    }
    public double[] mouseCoordinatesForHover(){
        return new double[]{mouseX, mouseY};
    }

    public EnemyManager enemyManagerFactory(){
        enemyManager = new EnemyManager(start, pathTiles, gridSize, root, player);
        return enemyManager;
    }
    public TowerManager towerManagerFactory(){
        towerManager = new TowerManager(root, pathTiles, gridSize, this, player, enemyManager);
        return towerManager;
    }

    public void victory(){
        Text victoryText = window.setOver("You Won");
        towerManager.clearTowers();
        victoryText.setFill(Color.WHITE);
        victoryText.setStyle("-fx-font-size: 48px;");
        root.getChildren().add(victoryText);
    }
    public void gameOver(){
        Text loseText = window.setOver("You Lost");
        towerManager.clearTowers();
        loseText.setFill(Color.WHITE);
        loseText.setStyle("-fx-font-size: 48px;");
        root.getChildren().add(loseText);
    }
}
