package org.example;

import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.TowerManager;
import org.example.towerLogic.TowerType;

import java.io.IOException;
import java.util.Objects;

public class Main extends Application {
    public static final int GRID_SIZE = 50;
    public static final int HEIGHT = 810;
    public static final int WIDTH = 1440;
    public static final int PLAYER_HEALTH = 20;
    public static final int DIFF_SCALING_POINT = 4;
    public static final int DIFF_START_ENEMY_COUNT = 5;
    public static final int BUTTON_TOP = 50;
    public static final int BUTTON_LEFT = 300;
    public static final int BUTTON_SPACE = 200;


    @Override
    public void start(Stage stage) throws IOException {
        Group root = new Group();
        Scene scene = new Scene(root, WIDTH, HEIGHT, Color.BLACK);
        Canvas gridCanvas = new Canvas(WIDTH, HEIGHT);
        GraphicsContext gc = gridCanvas.getGraphicsContext2D();
        Window window = new Window(GRID_SIZE, HEIGHT, WIDTH, root, scene, gridCanvas, gc);
        window.initialize(stage);
        Player player =  new Player(PLAYER_HEALTH, root);
        Arena arena = new Arena(window, GRID_SIZE, root, player);
        arena.drawArena();
        EnemyManager enemyManager = new EnemyManager(arena.getStart(), arena.getPathTiles(), GRID_SIZE, root, player);
        enemyManager.spawnWave(DIFF_START_ENEMY_COUNT, DIFF_START_ENEMY_COUNT, DIFF_SCALING_POINT);
        TowerManager towerManager = new TowerManager(root, GRID_SIZE, arena, player, enemyManager);
        createButtons(scene, root, towerManager);
        scene.setOnMouseMoved(arena::manageMouse);
        AnimationTimer timer = getAnimationTimer(towerManager, arena, enemyManager, player);
        timer.start();
    }

    private static AnimationTimer getAnimationTimer(TowerManager towerManager, Arena arena, EnemyManager enemyManager, Player player) {

        // Game loop
        return new AnimationTimer() {
            @Override
            public void handle(long now) {
                if(enemyManager.isWavesComplete() && enemyManager.getEnemies().isEmpty()){
                    arena.victory(towerManager);
                }
                else if (player.isGameOver()){
                    arena.gameOver(towerManager);
                }
                else {
                    enemyManager.moveEnemies();
                    player.managePlayer();
                    towerManager.manageTowers();
                }
            }
        };
    }

    private void createButtons(Scene scene, Group root, TowerManager towerManager) {
        int i = 0;
        for (TowerType type : TowerType.values()) {
            createButton(type, scene, root, towerManager, BUTTON_LEFT + BUTTON_SPACE*i);
            i++;
        }
    }

    public void createButton(TowerType type, Scene scene, Group root, TowerManager towerManager, int posx) {
        Button btn = new Button(type + " Tower");
        btn.setLayoutY(BUTTON_TOP);

        btn.setLayoutX(posx);

        btn.setStyle("-fx-background-color: " + String.valueOf(type).toLowerCase() + ";");
        btn.setOnAction(e -> towerManager.getTower(type));
        btn.getStyleClass().add("my-button");
        scene.getStylesheets().add(Objects.requireNonNull(getClass().getResource("/buttonStyle.css")).toExternalForm());
        root.getChildren().add(btn);
    }

    public static void main(String[] args) {
        launch();
    }
}
