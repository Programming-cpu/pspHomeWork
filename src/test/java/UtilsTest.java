import org.example.Utils;
import org.junit.jupiter.api.Test;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class UtilsTest {
    @Test
    void readsArenaLinesFromClasspathResource() throws IOException {
        List<String> lines = Utils.readArena("/arena1.txt");

        assertEquals("22 5", lines.getFirst());
        assertEquals("lluulldddddllululululuullllddddlllllllf", lines.getLast());
    }

    @Test
    void throwsWhenResourceDoesNotExist() {
        assertThrows(FileNotFoundException.class, () -> Utils.readArena("/missing-arena.txt"));
    }
}
