package org.example;

import javafx.scene.Group;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.paint.Color;
import javafx.scene.text.Text;
import javafx.stage.Stage;

public class Window {
    private final int gridSize;
    private final int height;
    private final int width;
    private final Group root;
    private final Scene scene;
    private final Canvas canvas;
    private final GraphicsContext graphicsContext;

    public Window(int gridSize, int height, int width, Group root, Scene scene, Canvas canvas, GraphicsContext graphicsContext) {
        this.gridSize = gridSize;
        this.height = height;
        this.width = width;
        this.root = root;
        this.scene = scene;
        this.canvas = canvas;
        this.graphicsContext = graphicsContext;
    }

    public void initialize(Stage stage) {
        stage.setScene(scene);
        stage.setTitle("psp Game");
        stage.show();
        root.getChildren().add(canvas);
    }

    public void addObject(Node gameObject) {
        root.getChildren().add(gameObject);
    }

    public void drawGrid(){
        int h = height / gridSize;
        int w = width / gridSize;
        graphicsContext.setStroke(Color.LIGHTGRAY);
        for (int x = 3*gridSize; x <= (w-3)*gridSize; x += gridSize) {
            graphicsContext.strokeLine(x, 3*gridSize, x, (h-3)*gridSize);
        }
        for (int y = 3*gridSize; y <= (h-3)*gridSize; y += gridSize) {
            graphicsContext.strokeLine(3*gridSize, y, (w-3)*gridSize, y);
        }
    }

    public void drawTiles(int[][] pathTiles){
        graphicsContext.setFill(Color.RED);
        graphicsContext.fillRect(pathTiles[0][0], pathTiles[0][1], gridSize, gridSize);
        for (int i = 1; i < pathTiles.length-1; i++) {
            graphicsContext.setFill(Color.WHEAT);
            graphicsContext.fillRect(pathTiles[i][0], pathTiles[i][1], gridSize, gridSize);
        }
        graphicsContext.setFill(Color.GREEN);
        graphicsContext.fillRect(pathTiles[pathTiles.length-1][0], pathTiles[pathTiles.length-1][1], gridSize, gridSize);
    }

    public Text setOver(String text){
        graphicsContext.clearRect(0, 0, width, height);
        return new Text((double) width /2-50, (double) height /2, text);
    }

}
