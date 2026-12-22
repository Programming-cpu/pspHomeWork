import javafx.scene.Group;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.TowerFactory;
import org.example.towerLogic.TowerGreen;
import org.example.towerLogic.TowerRed;
import org.example.towerLogic.TowerType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TowerFactoryTest {
    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    @Test
    void createsRedTowerWithGridScaledDimensions() {
        TowerRed tower = (TowerRed) new TowerFactory().createTower(TowerType.RED,
                new double[]{10, 20}, 50, new Group(), null);

        assertEquals(10, tower.getX());
        assertEquals(20, tower.getY());
        assertEquals(45, tower.getWidth());
        assertEquals(45, tower.getHeight());
    }

    @Test
    void createsGreenTower() {
        TowerGreen tower = (TowerGreen) new TowerFactory().createTower(TowerType.GREEN,
                new double[]{10, 20}, 50, new Group(), null);

        assertEquals(10, tower.getX());
        assertEquals(20, tower.getY());
        assertEquals(45, tower.getWidth());
    }
}
