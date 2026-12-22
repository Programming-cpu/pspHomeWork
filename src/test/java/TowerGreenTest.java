import javafx.scene.Group;
import javafx.scene.paint.Color;
import org.example.enemyLogic.Enemy;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.TowerGreen;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TowerGreenTest {
    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    private EnemyManager enemyManager(List<Enemy> enemies) {
        return new EnemyManager(null, null, 40, new Group(), null) {
            @Override
            public List<Enemy> getEnemies() {
                return enemies;
            }
        };
    }

    @Test
    void damagesEveryEnemyInsideAoeAndCreatesRangeIndicator() {
        Group root = new Group();
        Enemy first = new Enemy(100, 100, 5, Color.RED, 1, 9, 10);
        Enemy second = new Enemy(120, 100, 5, Color.RED, 1, 9, 10);
        TowerGreen tower = new TowerGreen(80, 80, 40, 40, root,
                enemyManager(List.of(first, second)), 40);

        tower.shoot();

        assertTrue(first.isDead());
        assertTrue(second.isDead());
        assertEquals(1, root.getChildren().stream().filter(n -> n instanceof javafx.scene.shape.Circle).count());
    }

    @Test
    void doesNotDamageEnemyOutsideAoe() {
        Enemy enemy = new Enemy(1000, 1000, 5, Color.RED, 1, 9, 10);
        TowerGreen tower = new TowerGreen(80, 80, 40, 40, new Group(),
                enemyManager(List.of(enemy)), 40);

        tower.shoot();

        assertFalse(enemy.isDead());
    }

    @Test
    void doesNotAnimateOrDamageWhenThereAreNoEnemies() {
        Group root = new Group();
        TowerGreen tower = new TowerGreen(80, 80, 40, 40, root,
                enemyManager(new ArrayList<>()), 40);

        assertDoesNotThrow(tower::shoot);
        assertEquals(1, root.getChildren().size());
    }
}
