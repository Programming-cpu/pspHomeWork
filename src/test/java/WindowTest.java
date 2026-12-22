import javafx.scene.Group;
import javafx.scene.canvas.Canvas;
import javafx.scene.text.Text;
import org.example.Window;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class WindowTest {
    @BeforeAll
    static void initializeJavaFx() {
        FxTestSupport.initialize();
    }

    @Test
    void addsGameObjectsToRoot() {
        Group root = new Group();
        Canvas canvas = new Canvas(400, 300);
        Window window = new Window(20, 300, 400, root, null, canvas,
                canvas.getGraphicsContext2D());
        Text gameObject = new Text("object");

        window.addObject(gameObject);

        assertTrue(root.getChildren().contains(gameObject));
    }

    @Test
    void createsCenteredGameOverTextAndCanDrawArena() {
        Group root = new Group();
        Canvas canvas = new Canvas(400, 300);
        Window window = new Window(20, 300, 400, root, null, canvas,
                canvas.getGraphicsContext2D());

        Text overText = window.setOver("You Won");
        assertEquals("You Won", overText.getText());
        assertEquals(150, overText.getX());
        assertEquals(150, overText.getY());

        assertDoesNotThrow(() -> window.drawGrid());
        assertDoesNotThrow(() -> window.drawTiles(new int[][]{{60, 60}, {80, 60}, {100, 60}}));
    }
}
