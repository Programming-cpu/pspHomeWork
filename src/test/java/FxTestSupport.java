import javafx.embed.swing.JFXPanel;

class FxTestSupport {
    private static JFXPanel panel;

    private FxTestSupport() {
    }

    static synchronized void initialize() {
        if (panel == null) {
            panel = new JFXPanel();
        }
    }
}
