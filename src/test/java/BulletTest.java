import org.example.towerLogic.Bullet;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class BulletTest {
    @Test
    void movesByItsVelocityOnEachAxis() {
        Bullet bullet = new Bullet(3, 7, 10, 10, 2.5, -4);

        bullet.move();
        bullet.move();

        assertEquals(8, bullet.getX());
        assertEquals(-1, bullet.getY());
    }
}
