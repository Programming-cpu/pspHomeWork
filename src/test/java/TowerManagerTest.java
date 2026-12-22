import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.event.EventType;
import javafx.scene.input.MouseButton;
import javafx.scene.input.MouseEvent;
import org.example.Arena;
import org.example.Player;
import org.example.Window;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.Tower;
import org.example.towerLogic.TowerManager;
import org.example.towerLogic.TowerType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.*;

class TowerManagerTest {
    private static final int GRID_SIZE = 50;

    private record Setup(Arena arena, TowerManager manager) {
    }

    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    private MouseEvent mouseEvent(EventType<MouseEvent> type, double x, double y) {
        return new MouseEvent(type, x, y, x, y, MouseButton.NONE, 0,
                false, false, false, false, false, false, false, false, false, false, null);
    }

    private Setup createManager(Group root, Player player) throws IOException {
        Canvas canvas = new Canvas(1440, 810);
        Window window = new Window(GRID_SIZE, 810, 1440, root, null, canvas,
                canvas.getGraphicsContext2D());
        Arena arena = new Arena(window, GRID_SIZE, root);
        arena.manageMouse(mouseEvent(MouseEvent.MOUSE_MOVED, 225, 225));
        EnemyManager enemyManager = new EnemyManager(arena.getStart(), arena.getPathTiles(),
                GRID_SIZE, root, player);
        return new Setup(arena, new TowerManager(root, GRID_SIZE, arena, player, enemyManager));
    }

    private void clickHover(Setup setup) {
        setup.manager().getHoverRect().getOnMouseClicked().handle(
                mouseEvent(MouseEvent.MOUSE_CLICKED, 225, 225));
    }

    @Test
    void createsAndTracksTowerPreview() throws IOException {
        Group root = new Group();
        TowerManager manager = createManager(root, new Player(20, root)).manager();

        manager.getTower(TowerType.RED);

        assertEquals(TowerType.RED, manager.getHoverTower());
        assertNotNull(manager.getHoverRect());
        assertTrue(root.getChildren().contains(manager.getHoverRect()));
        assertEquals(200, manager.getHoverRect().getX());
        assertEquals(200, manager.getHoverRect().getY());
    }

    @Test
    void placesTowerAndChargesResourcesOnValidTile() throws IOException {
        Group root = new Group();
        Player player = new Player(20, root);
        Setup setup = createManager(root, player);
        TowerManager manager = setup.manager();
        manager.getTower(TowerType.RED);

        clickHover(setup);
        player.managePlayer();

        assertEquals(1, root.getChildren().stream().filter(Tower.class::isInstance).count());
        assertEquals("Resources: 5", player.getResourcesText().getText());

        setup.arena().manageMouse(mouseEvent(MouseEvent.MOUSE_MOVED, 500, 300));
        manager.manageTowers();
        assertEquals(475, manager.getHoverRect().getX());
        assertEquals(275, manager.getHoverRect().getY());
    }

    @Test
    void removesPreviewWhenTileIsNotBuildable() throws IOException {
        Group root = new Group();
        Player player = new Player(20, root);
        Setup setup = createManager(root, player);
        TowerManager manager = setup.manager();
        manager.getTower(TowerType.GREEN);
        setup.arena().manageMouse(mouseEvent(MouseEvent.MOUSE_MOVED, 1225, 375));
        manager.getHoverRect().getOnMouseClicked().handle(
                mouseEvent(MouseEvent.MOUSE_CLICKED, 1225, 375));

        assertNull(manager.getHoverTower());
        assertNull(manager.getHoverRect());
        assertEquals(0, root.getChildren().stream().filter(Tower.class::isInstance).count());
    }

    @Test
    void doesNotPlaceTowerWhenPlayerCannotAffordIt() throws IOException {
        Group root = new Group();
        Player player = new Player(20, root);
        assertTrue(player.buyTower(10));
        Setup setup = createManager(root, player);
        TowerManager manager = setup.manager();
        manager.getTower(TowerType.RED);

        clickHover(setup);

        assertEquals(0, root.getChildren().stream().filter(Tower.class::isInstance).count());
        assertNotNull(manager.getHoverRect());
    }

    @Test
    void clearTowersRemovesPlacedTowerFromScene() throws IOException {
        Group root = new Group();
        Setup setup = createManager(root, new Player(20, root));
        TowerManager manager = setup.manager();
        manager.getTower(TowerType.RED);
        clickHover(setup);

        manager.clearTowers();

        assertEquals(0, root.getChildren().stream().filter(Tower.class::isInstance).count());
    }
}
