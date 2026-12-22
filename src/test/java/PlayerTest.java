import javafx.embed.swing.JFXPanel;
import javafx.scene.Group;
import org.example.Player;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PlayerTest {

    @BeforeAll
    static void setupJavaFX() {
        new JFXPanel();
    }

    @Test
    void testInitialValues() {
        Group root = new Group();
        Player player = new Player(20, root);
        assertFalse(player.isGameOver());
        assertTrue(root.getChildren().size() >= 2, "Tekstai turėtų būti pridėti prie root");
    }

    @Test
    void testTakeDamageReducesHp() {
        Group root = new Group();
        Player player = new Player(20, root);
        player.takeDamage(5);
        player.managePlayer();
        assertEquals("Health: 15", player.getHpText().getText());
        assertFalse(player.isGameOver());
    }

    @Test
    void testTakeDamageDeath() {
        Group root = new Group();
        Player player = new Player(10, root);
        player.takeDamage(10);
        player.managePlayer();
        assertEquals("Health: 0", player.getHpText().getText());
        assertTrue(player.isGameOver());
    }

    @Test
    void testAddResources() {
        Group root = new Group();
        Player player = new Player(20, root);
        player.addResources();
        player.managePlayer();
        assertEquals("Resources: 11", player.getResourcesText().getText());
    }

    @Test
    void testBuyTowerSuccess() {
        Group root = new Group();
        Player player = new Player(20, root);
        boolean bought = player.buyTower(5);
        player.managePlayer();
        assertTrue(bought);
        assertEquals("Resources: 5", player.getResourcesText().getText());
    }

    @Test
    void testBuyTowerFail() {
        Group root = new Group();
        Player player = new Player(20, root);
        boolean bought = player.buyTower(50);
        player.managePlayer();
        assertFalse(bought);
        assertEquals("Resources: 10", player.getResourcesText().getText());
    }
}
