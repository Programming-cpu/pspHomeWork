import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import javafx.scene.text.Text;
import org.example.Arena;
import org.example.Utils;
import org.example.Window;
import org.example.Player;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.TowerManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class ArenaTest {
    private static final int GRID_SIZE = 50;

    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    private Arena createArena() throws IOException {
        Group root = new Group();
        Canvas canvas = new Canvas(1440, 810);
        Window window = new Window(GRID_SIZE, 810, 1440, root, null, canvas,
                canvas.getGraphicsContext2D());
        return new Arena(window, GRID_SIZE, root);
    }

    private MouseEvent mouseMoved(double x, double y) {
        return new MouseEvent(MouseEvent.MOUSE_MOVED, x, y, x, y, MouseButton.NONE, 0,
                false, false, false, false, false, false, false, false, false, false, null);
    }

    @Test
    void loadsStartAndPathCoordinatesFromResource() throws IOException {
        Arena arena = createArena();

        assertArrayEquals(new int[]{22, 5}, arena.getStart());
        assertArrayEquals(new int[]{1200, 350}, arena.getPathTiles()[0]);
        assertEquals(Utils.readArena("/arena1.txt").getLast().length() + 1,
                arena.getPathTiles().length);
    }

    @Test
    void tracksMouseCoordinatesForHover() throws IOException {
        Arena arena = createArena();

        arena.manageMouse(mouseMoved(301.5, 422.25));

        assertArrayEquals(new double[]{301.5, 422.25}, arena.mouseCoordinatesForHover());
        assertEquals(301.5, arena.getMouseX());
        assertEquals(422.25, arena.getMouseY());
    }

    @Test
    void returnsSnappedCoordinatesForAnEmptyArenaTile() throws IOException {
        Arena arena = createArena();
        arena.manageMouse(mouseMoved(225, 225));

        assertArrayEquals(new double[]{202.5, 202.5}, arena.mouseCoordinatesForTower());
    }

    @Test
    void rejectsClicksOutsideOnPathAndOnAnAlreadySelectedTile() throws IOException {
        Arena arena = createArena();

        arena.manageMouse(mouseMoved(150, 200));
        assertEquals(0, arena.mouseCoordinatesForTower().length);

        arena.manageMouse(mouseMoved(1250, 200));
        assertEquals(0, arena.mouseCoordinatesForTower().length);

        arena.manageMouse(mouseMoved(200, 650));
        assertEquals(0, arena.mouseCoordinatesForTower().length);

        arena.manageMouse(mouseMoved(1225, 375));
        assertEquals(0, arena.mouseCoordinatesForTower().length);

        arena.manageMouse(mouseMoved(225, 225));
        assertEquals(2, arena.mouseCoordinatesForTower().length);
        arena.manageMouse(mouseMoved(249, 249));
        assertEquals(0, arena.mouseCoordinatesForTower().length);
    }

    @Test
    void showsVictoryAndGameOverMessages() throws IOException {
        Group root = new Group();
        Canvas canvas = new Canvas(1440, 810);
        Window window = new Window(GRID_SIZE, 810, 1440, root, null, canvas,
                canvas.getGraphicsContext2D());
        Arena arena = new Arena(window, GRID_SIZE, root);
        Player player = new Player(20, root);
        EnemyManager enemyManager = new EnemyManager(arena.getStart(), arena.getPathTiles(),
                GRID_SIZE, root, player);
        TowerManager towerManager = new TowerManager(root, GRID_SIZE, arena, player, enemyManager);

        arena.victory(towerManager);
        Text victoryText = root.getChildren().stream()
                .filter(Text.class::isInstance)
                .map(Text.class::cast)
                .filter(text -> "You Won".equals(text.getText()))
                .findFirst()
                .orElseThrow();
        assertEquals("-fx-font-size: 48px;", victoryText.getStyle());

        arena.gameOver(towerManager);
        assertTrue(root.getChildren().stream().filter(Text.class::isInstance)
                .map(Text.class::cast).anyMatch(text -> "You Lost".equals(text.getText())));
    }
}
