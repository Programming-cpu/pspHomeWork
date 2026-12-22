import javafx.embed.swing.JFXPanel;
import javafx.scene.Group;
import javafx.scene.paint.Color;
import org.example.towerLogic.Bullet;
import org.example.enemyLogic.Enemy;
import org.example.enemyLogic.EnemyManager;
import org.example.towerLogic.TowerRed;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class TowerRedTest {

    @BeforeAll
    static void initJfx() {
        new JFXPanel();
    }

    static class MockEnemyManager extends EnemyManager {
        private final List<Enemy> enemies;
        public MockEnemyManager(List<Enemy> enemies) {
            super(null, null, 40, new Group(), null);
            this.enemies = enemies;
        }

        @Override
        public List<Enemy> getEnemies() {
            return enemies;
        }
    }

    @Test
    void testFireBullet_createsBulletWhenEnemyInRange() {
        Group root = new Group();
        Enemy enemy = new Enemy(100, 100, 10, Color.RED, 5, 100, 1);
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        MockEnemyManager em = new MockEnemyManager(enemies);
        TowerRed tower = new TowerRed(80, 80, 40, 40, root, em, 40);
        tower.fireBullet(System.nanoTime());
        assertEquals(1, root.getChildren().stream().filter(n -> n instanceof Bullet).count(), "Turėtų būti sukurta 1 kulka");
    }


    @Test
    void testFireBullet_noBulletIfEnemyTooFar() {
        Group root = new Group();
        Enemy enemy = new Enemy(1000, 1000, 10, Color.RED, 5, 100, 1);
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        MockEnemyManager em = new MockEnemyManager(enemies);
        TowerRed tower = new TowerRed(80, 80, 40, 40, root, em, 40);
        tower.fireBullet(System.nanoTime());
        assertEquals(0, root.getChildren().stream().filter(Bullet.class::isInstance).count(), "Neturėtų būti sukurtų kulkų");
    }

    @Test
    void shootRespectsFireRate() {
        Group root = new Group();
        Enemy enemy = new Enemy(100, 100, 10, Color.RED, 5, 100, 1);
        MockEnemyManager em = new MockEnemyManager(List.of(enemy));
        TowerRed tower = new TowerRed(80, 80, 40, 40, root, em, 40);

        tower.shoot();
        tower.shoot();

        assertEquals(1, tower.getBullets().size());
    }


    @Test
    void testManageBullets_removesBulletIfExitsRange() {
        Group root = new Group();
        Enemy enemy = new Enemy(100, 100, 10, Color.RED, 5, 100, 1);
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        MockEnemyManager em = new MockEnemyManager(enemies);
        TowerRed tower = new TowerRed(80, 80, 40, 40, root, em, 40);
        tower.fireBullet(System.nanoTime());
        assertEquals(1, root.getChildren().stream().filter(Bullet.class::isInstance).count());
        Bullet bullet = tower.getBullets().getFirst();
        bullet.setX(1000);
        bullet.setY(1000);
        tower.manageBullets();
        assertEquals(0, tower.getBullets().size(), "Kulka turėjo būti pašalinta už range");
    }


    @Test
    void testCollision_reducesEnemyHealth() {
        Group root = new Group();
        Enemy enemy = new Enemy(100, 100, 10, Color.RED, 5, 15, 1);
        List<Enemy> enemies = new ArrayList<>();
        enemies.add(enemy);
        MockEnemyManager em = new MockEnemyManager(enemies);
        TowerRed tower = new TowerRed(80, 80, 40, 40, root, em, 40);
        tower.fireBullet(System.nanoTime());
        Bullet bullet = tower.getBullets().getFirst();
        bullet.setX(enemy.getCenterX());
        bullet.setY(enemy.getCenterY());
        tower.manageBullets();
        assertTrue(enemy.isDead(), "A bullet collision should apply tower damage");
        assertTrue(tower.getBullets().isEmpty());
    }
}
