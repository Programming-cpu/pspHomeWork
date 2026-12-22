package org.example;

import javafx.scene.Group;
import javafx.scene.input.MouseEvent;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import org.example.towerLogic.TowerManager;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;


public class Arena {
    private final Window window;
    private final int gridSize;
    private final int[] start;
    private final int[][] pathTiles;
    private final ArrayList<int[]> towerTiles = new ArrayList<>();
    private final Group root;
    private double mouseX;
    private double mouseY;

    public Arena(Window window, int gridSize, Group root) throws IOException {
        List<String> arena = Utils.readArena("/arena1.txt");
        this.window = window;
        this.gridSize = gridSize;
        this.root = root;
        String[] parts = arena.getFirst().split(" ");
        this.start = new int[]{
                Integer.parseInt(parts[0]),
                Integer.parseInt(parts[1])
        };
        this.pathTiles = new PathBuilder(gridSize).build(start, arena.getLast());
    }


    public void drawArena(){
        window.drawGrid();
        window.drawTiles(pathTiles);
    }

    public void manageMouse(MouseEvent e){
        mouseX = e.getX();
        mouseY = e.getY();
    }

    public double[] mouseCoordinatesForTower(){
        if (isMouseInsideArena()) {
            for (int[] pathTilesKords : pathTiles) {
                if (isMouseOnTopOf(pathTilesKords)) {
                    return new double[0];
                }
            }
            for (int[] towerTilesKords : towerTiles) {
                if (isMouseOnTopOf(towerTilesKords)) {
                    return new double[0];
                }
            }
            int x = (int)mouseX/gridSize;
            int y = (int)mouseY/gridSize;
            towerTiles.add(new int[]{x*gridSize,y*gridSize});
            return new double[]{(x+0.05)*gridSize, (y+0.05)*gridSize};
        }
        return new double[0];
    }

    private boolean isMouseOnTopOf(int[] kords) {
        return mouseX > kords[0] && mouseX < kords[0] + gridSize && mouseY > kords[1] && mouseY < kords[1] + gridSize;
    }

    private boolean isMouseInsideArena() {
        return mouseX > gridSize * 3 && mouseX < 25 * gridSize && mouseY > gridSize * 3 && mouseY < gridSize * 13;
    }

    public double[] mouseCoordinatesForHover(){
        return new double[]{mouseX, mouseY};
    }

    public int[][] getPathTiles() {
        return pathTiles;
    }

    public int[] getStart() {
        return start;
    }

    public double getMouseX() {
        return mouseX;
    }

    public double getMouseY() {
        return mouseY;
    }

    public void victory(TowerManager towerManager){
        Text victoryText = window.setOver("You Won");
        setGameEndStyle(victoryText, towerManager);
    }
    public void gameOver(TowerManager towerManager){
        Text loseText = window.setOver("You Lost");
        setGameEndStyle(loseText, towerManager);
    }

    private void setGameEndStyle(Text text, TowerManager towerManager){
        towerManager.clearTowers();
        text.setFill(Color.WHITE);
        text.setStyle("-fx-font-size: 48px;");
        root.getChildren().add(text);
    }
}
