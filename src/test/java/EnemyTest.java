import javafx.scene.paint.Color;
import org.example.enemyLogic.Enemy;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnemyTest {
    @Test
    void initializesEnemyAttributesAndScaledSpeed() {
        Enemy enemy = new Enemy(10, 20, 5, Color.RED, 3, 12, 20);

        assertEquals(10, enemy.getCenterX());
        assertEquals(20, enemy.getCenterY());
        assertEquals(3, enemy.getDamage());
        assertEquals(2, enemy.getSpeed());
        assertEquals(0, enemy.getPosition());
        assertFalse(enemy.isDead());
    }

    @Test
    void advancesPositionWhenMoved() {
        Enemy enemy = new Enemy(0, 0, 5, Color.RED, 1, 10, 10);

        enemy.move();
        enemy.move();

        assertEquals(2, enemy.getPosition());
    }

    @Test
    void remainsAliveWhileHealthIsPositive() {
        Enemy enemy = new Enemy(0, 0, 5, Color.RED, 1, 10, 10);

        enemy.takeDamage(9);

        assertFalse(enemy.isDead());
    }

    @Test
    void becomesDeadWhenDamageReducesHealthToZeroOrBelow() {
        Enemy enemy = new Enemy(0, 0, 5, Color.RED, 1, 10, 10);

        enemy.takeDamage(10);

        assertTrue(enemy.isDead());
    }
}
