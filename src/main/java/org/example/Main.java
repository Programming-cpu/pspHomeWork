package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class Main extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        int gridSize = 50;
        int height = 810;
        int width = 1440;
        Group root = new Group();
        Scene scene = new Scene(root, width, height, Color.BLACK);

        Canvas gridCanvas = new Canvas(width, height);
        GraphicsContext gc = gridCanvas.getGraphicsContext2D();

        Window window = new Window(gridSize, height, width, root, scene, gridCanvas, gc);
        window.initialize(stage);
        Player player =  new Player(20, root);
        Arena arena = new Arena(window, gridSize, root, player);
        arena.drawArena();

        EnemyManager enemyManager = arena.enemyManagerFactory();
        enemyManager.spawnWave(5, 5, 1);

        TowerManager towerManager = arena.towerManagerFactory();

        Button btnRed = createButton("RED", scene, root, towerManager);
        //Button btnGreen = createButton("GREEN", scene, root, towerManager);

        scene.setOnMouseMoved(arena::manageMouse);

        AnimationTimer timer = getAnimationTimer(gc, arena, enemyManager, player);
        timer.start();
    }


    private static AnimationTimer getAnimationTimer(GraphicsContext gc, Arena arena, EnemyManager enemyManager, Player player) throws IOException {
        double[] dx = {2};

        // Game loop
        return new AnimationTimer() {
            @Override
            public void handle(long now) {
                if(enemyManager.isWavesComplete() && enemyManager.getEnemies().isEmpty()){
                    arena.victory();
                }
                else if (player.isGameOver()){
                    arena.gameOver();
                }
                else {
                    enemyManager.moveEnemies();
                    player.managePlayer();
                    arena.manageTowers();
                }
            }
        };
    }

    public Button createButton(String type, Scene scene, Group root, TowerManager towerManager) {
        Button btn = new Button(type + " Tower");
        btn.setLayoutY(50);

        if(Objects.equals(type, "RED")){
            btn.setLayoutX(400);
        } else if(Objects.equals(type, "GREEN")){
            btn.setLayoutX(900);
        }

        btn.setStyle("-fx-background-color: " + type.toLowerCase() + ";");
        btn.setOnAction(e -> towerManager.getTower(type));
        btn.getStyleClass().add("my-button");
        scene.getStylesheets().add(getClass().getResource("/buttonStyle.css").toExternalForm());
        root.getChildren().add(btn);
        return btn;
    }

    public static void main(String[] args) {
        launch();
    }
}
