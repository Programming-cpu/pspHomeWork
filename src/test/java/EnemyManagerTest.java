import javafx.scene.Group;
import javafx.scene.paint.Color;
import org.example.Player;
import org.example.enemyLogic.Enemy;
import org.example.enemyLogic.EnemyManager;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemyManagerTest {
    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    @Test
    void spawnsEnemyAtConfiguredStartAndAddsItToScene() {
        Group root = new Group();
        EnemyManager manager = new EnemyManager(new int[]{1, 2}, new int[][]{{0, 0}}, 10, root, null);

        manager.spawnEnemy(4);

        Enemy enemy = manager.getEnemies().getFirst();
        assertEquals(35, enemy.getCenterX());
        assertEquals(45, enemy.getCenterY());
        assertEquals(2, enemy.getDamage());
        assertTrue(enemy.getSpeed() > 0);
        assertTrue(root.getChildren().contains(enemy));
    }

    @Test
    void movesEnemyTowardsNextPathTarget() {
        Group root = new Group();
        EnemyManager manager = new EnemyManager(new int[]{0, 0},
                new int[][]{{0, 0}, {10, 0}}, 10, root, null);
        Enemy enemy = new Enemy(0, 0, 2, Color.RED, 1, 10, 20);
        manager.getEnemies().add(enemy);

        manager.moveEnemies();

        assertTrue(enemy.getCenterX() > 0);
        assertTrue(enemy.getCenterY() > 0);
        assertEquals(0, enemy.getPosition());
    }

    @Test
    void advancesEnemyPositionWhenItReachesAnIntermediatePathTile() {
        Group root = new Group();
        EnemyManager manager = new EnemyManager(new int[]{0, 0},
                new int[][]{{0, 0}, {10, 0}}, 10, root, null);
        Enemy enemy = new Enemy(5, 5, 2, Color.RED, 1, 10, 20);
        manager.getEnemies().add(enemy);

        manager.moveEnemies();

        assertEquals(1, enemy.getPosition());
        assertTrue(manager.getEnemies().contains(enemy));
    }

    @Test
    void removesEnemyAtEndOfPathAndDamagesPlayer() {
        Group root = new Group();
        Player player = new Player(10, root);
        EnemyManager manager = new EnemyManager(new int[]{0, 0}, new int[][]{{0, 0}},
                10, root, player);
        Enemy enemy = new Enemy(5, 5, 2, Color.RED, 3, 10, 20);
        manager.getEnemies().add(enemy);
        root.getChildren().add(enemy);

        manager.moveEnemies();

        assertTrue(manager.getEnemies().isEmpty());
        assertFalse(root.getChildren().contains(enemy));
        player.managePlayer();
        assertEquals("Health: 7", player.getHpText().getText());
    }

    @Test
    void removesDeadEnemyAndRewardsPlayer() {
        Group root = new Group();
        Player player = new Player(10, root);
        EnemyManager manager = new EnemyManager(new int[]{0, 0}, new int[][]{{0, 0}},
                10, root, player);
        Enemy enemy = new Enemy(50, 50, 2, Color.RED, 3, 1, 10);
        enemy.takeDamage(1);
        manager.getEnemies().add(enemy);
        root.getChildren().add(enemy);

        manager.moveEnemies();

        assertTrue(manager.getEnemies().isEmpty());
        assertFalse(root.getChildren().contains(enemy));
        player.managePlayer();
        assertEquals("Resources: 11", player.getResourcesText().getText());
    }
}
