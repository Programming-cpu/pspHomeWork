import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.canvas.Canvas;
import org.example.Arena;
import org.example.Main;
import org.example.Player;
import org.example.Window;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.TowerManager;
import org.example.towerLogic.TowerType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {
    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    @Test
    void createsButtonThatSelectsItsTowerType() throws IOException {
        Group root = new Group();
        Scene scene = new Scene(root);
        Canvas canvas = new Canvas(1440, 810);
        Window window = new Window(Main.GRID_SIZE, Main.HEIGHT, Main.WIDTH, root, scene,
                canvas, canvas.getGraphicsContext2D());
        Arena arena = new Arena(window, Main.GRID_SIZE, root);
        Player player = new Player(Main.PLAYER_HEALTH, root);
        EnemyManager enemyManager = new EnemyManager(arena.getStart(), arena.getPathTiles(),
                Main.GRID_SIZE, root, player);
        TowerManager towerManager = new TowerManager(root, Main.GRID_SIZE, arena,
                player, enemyManager);
        Main main = new Main();

        main.createButton(TowerType.GREEN, scene, root, towerManager, 400);
        Button button = root.getChildren().stream()
                .filter(Button.class::isInstance)
                .map(Button.class::cast)
                .findFirst()
                .orElseThrow();

        assertEquals("GREEN Tower", button.getText());
        assertEquals(400, button.getLayoutX());
        assertEquals(Main.BUTTON_TOP, button.getLayoutY());
        button.fire();
        assertEquals(TowerType.GREEN, towerManager.getHoverTower());
    }
}
