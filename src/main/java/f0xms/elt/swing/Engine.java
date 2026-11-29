package f0xms.elt.swing;

import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.function.BiConsumer;
import java.util.function.Supplier;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.JLabel;
import javax.swing.JPanel;

final class Engine {
    private static final Map<Prototype, Supplier<JComponent>> COMPONENTS = new HashMap<>();

    static {
        COMPONENTS.put(Factory.PANEL, JPanel::new);
        COMPONENTS.put(Factory.LABEL, JLabel::new);
        COMPONENTS.put(Factory.BUTTON, JButton::new);
        COMPONENTS.put(Factory.INPUT, Input.PlaceholderField::new);
    }

    private Engine() {
    }

    static JComponent make(Element element) {
        if (element == null) throw new IllegalArgumentException("Cannot render a null element.");

        Prototype prototype = element.getPrototype();
        Supplier<JComponent> supplier = COMPONENTS.get(prototype);
        if (supplier == null) {
            throw new IllegalArgumentException("No Swing renderer registered for prototype: "
                    + prototype.getClass().getSimpleName());
        }

        JComponent component = supplier.get();
        if (component instanceof JPanel) configurePanel((JPanel) component, element);

        List<Element> children = element._get("children");
        if (children != null) {
            for (Element child : children) component.add(make(child));
        }

        applyHandlers(component, element, prototype);
        return component;
    }

    private static void configurePanel(JPanel panel, Element element) {
        Object columns = element.get(Layout.GRID_COLUMNS);
        Object gap = element.get(Layout.GAP);
        Object spacing = element.get(Layout.SPACING);

        if (columns != null) {
            int count = Integer.parseInt(columns.toString());
            if (count < 1) throw new IllegalArgumentException("Grid columns must be positive.");
            int g = gap == null ? 0 : Integer.parseInt(gap.toString());
            if (g < 0) throw new IllegalArgumentException("Layout gap cannot be negative.");
            panel.setLayout(new GridLayout(0, count, g, g));
        } else {
            int s = spacing == null ? 5 : Integer.parseInt(spacing.toString());
            int g = gap == null ? s : Integer.parseInt(gap.toString());
            if (s < 0 || g < 0) throw new IllegalArgumentException("Layout spacing cannot be negative.");
            panel.setLayout(new FlowLayout(FlowLayout.LEADING, g, s));
        }
    }

    private static void applyHandlers(JComponent component, Element element, Prototype prototype) {
        for (Map.Entry<Object, BiConsumer<Object, Object>> entry : prototype.getHandlers().entrySet()) {
            Object value = element.get(entry.getKey());
            if (value != null) entry.getValue().accept(component, value);
        }
    }
}
