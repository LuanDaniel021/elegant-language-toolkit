package f0xms.elt.swing;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.WindowConstants;

public interface Application {
    void start(Element frame);

    static void invoke(Window window) {
        if (window == null) {
            throw new IllegalArgumentException("Window cannot be null.");
        }

        EventQueue.invokeLater(() -> {
            JFrame frame = new JFrame(window.getTitle());
            frame.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);

            Element root = window.getFrame()._get("root");
            if (root != null) {
                frame.setContentPane(Engine.make(root));
            }

            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(window.isVisible());
        });
    }
}
