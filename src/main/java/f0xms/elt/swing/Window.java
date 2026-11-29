package f0xms.elt.swing;

import static f0xms.elt.swing.Factory.Frame;

import java.util.function.Supplier;

public class Window {
    private final Element frame;
    private String title = "";
    private boolean visible;

    public Window(Element frame) {
        if (frame == null) throw new IllegalArgumentException("Frame element cannot be null.");
        this.frame = frame;
    }

    public static Window to(Supplier<Application> supplier) {
        if (supplier == null) throw new IllegalArgumentException("Application supplier cannot be null.");
        Window window = new Window(Frame());
        Application app = supplier.get();
        if (app == null) throw new IllegalStateException("Application supplier returned null.");
        app.start(window.getFrame());
        return window;
    }

    public Window title(String value) {
        setTitle(value);
        return this;
    }

    public Window show(boolean value) {
        setVisible(value);
        return this;
    }

    public Window show() {
        return show(true);
    }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title == null ? "" : title; }
    public boolean isVisible() { return visible; }
    public void setVisible(boolean show) { this.visible = show; }
    public Element getFrame() { return frame; }
}
